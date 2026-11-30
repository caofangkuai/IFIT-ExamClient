var QTIEngine = (function($) {

    function QTIEngine() {
        //试卷树
        this.paperTree = null;
        //action队列
        this.actionQueue = null;
        this.currentActionId = null;
        this.allTestpartSegments = [];
        this.allSectionSegments = [];
        this.allItemRefSegments = [];
        this.allPageSegments = [];
        this.currentItemRef = null;
        this.stepMode = this.STEP_MODE.auto;
        this.hideInteraction = false; //默认不对交互进行隐藏
        this.randomInfo = new Hashtable();
    }

    //跳题模式
    QTIEngine.prototype.STEP_MODE = { auto: 0, item: 1, page: 2 };

    /** 
     * 解析引擎初始化
     */
    QTIEngine.prototype.initialize = function(randomInfo, callback) {
        //初始化操作
        this.__initPaperTree(randomInfo, function() {
            this.__initActionQueue();
            if (callback) {
                callback.apply(this, [true]);
            }
        });
    };

    /** 
     * 初始化试卷结构
     */
    QTIEngine.prototype.__initPaperTree = function(randomInfo, callback) {
        var that = this;
        QTIResource.load(QTIResource.getResourcePath("assessmentTest.xml"), function(paperxml) {
            try {
                var parser = new DOMParser();
                paperxml = paperxml.replace('<?xml version=\"1.0\" encoding=\"utf-8\"?>', '').replace('<?xml version=\"1.0\" encoding=\"UTF-8\"?>', '');
                var jqPaperXmlDoc = $(parser.parseFromString(paperxml, "text/xml"));
                var test = new AssessmentTest();
                test.initialize(null, randomInfo, jqPaperXmlDoc.find('assessmentTest'), function() {
                    that.paperTree = test;
                    var allSegments = that.getAllHostSegment();
                    that.allTestpartSegments = allSegments[0];
                    that.allSectionSegments = allSegments[1];
                    that.allItemRefSegments = allSegments[2];

                    if (callback) {
                        callback.apply(that, [true]);
                    }
                });
            } catch (err) {
                QtiLogger.error(err);
                if (callback) {
                    callback.apply(that, [false, "试卷加载失败"]);
                }
            }
        });
    };


    /** 
     * 初始化试卷的动作列表
     */
    QTIEngine.prototype.__initActionQueue = function() {
        var actionArray = this.paperTree.actions;
        actionArray = this.__initPageActions(actionArray);
        this.actionQueue = new ActionQueue();
        this.actionQueue.initialize(actionArray);
    };


    /**
     * 根据规则生成PageAction
     */
    QTIEngine.prototype.__initPageActions = function(actionArray) {
        var newActions = [];
        var currentPage = null;
        var pageSegement = null;
        var pageIdentifier = [];

        for (var i = 0, len = actionArray.length; i < len; i++) {
            var curAction = actionArray[i];
            var curPage = curAction.hostSegement.page;
            if (curPage != currentPage) {
                pageSegement = new AssessmentPage(null, curPage);
                pageSegement.initialize();

                if (pageIdentifier.length > 0 && pageSegement && pageIdentifier.indexOf(pageSegement.identifier) >= 0) {} else {
                    this.allPageSegments.push(pageSegement);
                    pageIdentifier.push(pageSegement.identifier);
                    newActions = newActions.concat(pageSegement.actions);
                    currentPage = curPage;
                }
            }
            // 在Page_End节点前插入action
            newActions.splice(-1, 0, curAction);

            //如果发现当前的是itemRef_Start节点，则将hostSegement加入到page中
            if (pageSegement && curAction.actionType == EnumActionType.AssessmentItemRef_Start) {
                pageSegement.appendItem(curAction.hostSegement);
                //只有item有pageObject对象
                curAction.hostSegement.pageObject = pageSegement;
            }
        }
        return newActions;
    };


    /**
     * 将所有的item对象合并到一个完整的item列表中
     * 暂时不考虑无item的section处理
     * 合并testPart,section
     * 将所有Section对象中的page对象列表合并成完整的page列表
     * 同时需要对Section本身添加一个page对象,空section时也是一页显示内容
     * 此处暂时没有添加section跳页的业务考虑
     */
    QTIEngine.prototype.getAllHostSegment = function() {
        var testPartSegments = [];
        var sectionSegments = [];
        var itemRefSegments = [];
        if (this.paperTree) {
            for (var i = 0, testPartLen = this.paperTree.children.length; i < testPartLen; i++) {
                var testPart = this.paperTree.children[i];
                testPartSegments.push(testPart);
                for (var j = 0, sectionLen = testPart.children.length; j < sectionLen; j++) {
                    var section = testPart.children[j];
                    sectionSegments.push(section);
                    for (var k = 0, itemLen = section.children.length; k < itemLen; k++) {
                        var itemRef = section.children[k];
                        itemRefSegments.push(itemRef);
                    }
                }
            }
        }
        return [testPartSegments, sectionSegments, itemRefSegments];
    };


    /**
     *排序当前页的所有display的action
     * @param pageAction
     */
    QTIEngine.prototype.sortPageActions = function(pageAction) {
        this.actionQueue.sortActionsInPage(pageAction);
    };

    /**
     * 开始流程
     */
    QTIEngine.prototype.start = function() {
        this.events.onBegin();
        var that = this;
        //开始流程时,需要判断是否是恢复
        QTIResource.getResumeInfo(function(resumeInfo) {
            var nextActionId = '';
            if (resumeInfo) {
                var resumePage = resumeInfo.lastposition; // resumePage="page@2";
                //恢复启动，默认从第一个action执行
                nextActionId = that.__getNextPageStartAction(resumePage);
                //恢复答案数据
                that.__resumeItemRefAnswer(resumeInfo.answers);
            }
            console.log('QTIEngine.start :: 从action=', nextActionId, '开始启动...');
            return that.onStarting(nextActionId);
        });
    };


    /**
     * 默认启动方法
     */
    QTIEngine.prototype.onStarting = function(actionIdentifier) {
        var curAction = null;
        if (actionIdentifier)
            curAction = this.actionQueue.getAction(actionIdentifier);
        else
            curAction = this.actionQueue.getFirstAction();
        this.execFunc(curAction);
    };

    /**
     * 流程暂停
     */
    QTIEngine.prototype.pause = function(callback) {
        var that = this;
        var curAction = that.actionQueue.getAction(that.currentActionId);
        console.log(String.format('[pause@action]暂停当前命令//actionId={0}//actionType={1}', that.currentActionId, curAction.actionType));
        curAction.pause(callback);
    };

    /**
     * 流程继续
     */
    QTIEngine.prototype.continue = function(callback) {
        var that = this;
        var curAction = that.actionQueue.getAction(that.currentActionId);
        console.log(String.format('[continue@action]继续当前命令//actionId={0}//actionType={1}', that.currentActionId, curAction.actionType));
        curAction.continue(callback);
    }

    /**
     * 跳过当前命令
     */
    QTIEngine.prototype.skipAction = function() {
        var that = this;
        console.log(String.format('[skip@action]跳过当前命令//actionId={0}', that.currentActionId));
        var curAction = that.actionQueue.getAction(that.currentActionId);
        curAction.stopExecuting(function() {
            var nextAction = that.actionQueue.getNextAction(that.currentActionId);
            if (nextAction) {
                that.execFunc(nextAction);
            } else {
                console.log("当前没有action需要执行");
                that.events.onEnd();
            }
        });
    }

    /**
     * 跳过当前小题
     */
    QTIEngine.prototype.nextItem = function(prevnext) {
        var that = this;
        console.log(String.format('[nextItem]跳过当前小题'));
        var curAction = that.actionQueue.getAction(that.currentActionId);
        if (that.currentItemRef) {
            // 跳过当前小题
            curAction.stopExecuting(function() {
                var nextAction = that.actionQueue.getItemEndActionByIdentifier(that.currentItemRef.identifier);
                if (nextAction) {
                    that.execFunc(nextAction);
                } else {
                    console.log("当前没有action需要执行");
                    that.events.onEnd();
                }
            });
        }else {
            // 当前为指导语阶段, 没有对应item, 执行下一步操作
            that.skipAction();
        }
    }

    /**
     * 回到上一小题
     */
    QTIEngine.prototype.preItem = function(prevnext) {
        var that = this;
        console.log(String.format('[preItem]回到上一小题'));
        var curAction = that.actionQueue.getAction(that.currentActionId);
        if (that.currentItemRef) {
            // 停止当前小题
            curAction.stopExecuting(function() {
                var currentItemRefPageId = 'page@' + that.currentItemRef.page;
                var preItemRefPageId;
                if (that.allPageSegments.length > 0) {
                    that.allPageSegments.forEach(function(item, index) {
                        if (currentItemRefPageId == item.identifier) {
                            var preIndex = index == 0? 0 : index - 1;
                            preItemRefPageId = that.allPageSegments[preIndex].identifier;
                        }
                    });
                }
                var idinfos = that.actionQueue.getActionFromPageStartToItemStart('', preItemRefPageId);
                var nextAction = that.actionQueue.getAction(idinfos.pageStartActionId);
                if (nextAction) {
                    that.execFunc(nextAction);
                } else {
                    console.log("当前没有action需要执行");
                    that.events.onEnd();
                }
            });
        }
    }

    /** 
     * 执行动作
     */
    QTIEngine.prototype.execFunc = function(action) {
        var that = this;
        //记录当前执行的ActionId
        that.currentActionId = action.actionId;
        console.log(String.format('[begin@action.execute]//actionType={0}/hostSegement={1}/actionId={2}', action.actionType, action.hostSegement.identifier, action.actionId));
        action.execute(function(actionId, ret) {
            console.log(String.format('[  end@action.execute]//actionType={0}/hostSegement={1}/actionId={2}', action.actionType, action.hostSegement.identifier, action.actionId));
            if (ret == undefined || ret == true) {
                var nextAction = that.actionQueue.getNextAction(actionId);
                if (nextAction) {
                    that.execFunc(nextAction);
                } else {
                    that.events.onEnd();
                    console.log("当前没有action需要执行");
                }
            } else {
                console.log('---执行失败，暂停执行!!! ');
            }
        });
    };


    /** 
     * 获取当前page对象的前后page对象
     */
    QTIEngine.prototype.getPrevNextHostSegment = function(curPageHostSegment, allHostSegments) {
        var prevPageHostSegment = null;
        var nextPageHostSegment = null;
        if (curPageHostSegment && allHostSegments) {
            var index = allHostSegments.indexOf(curPageHostSegment);
            if (index > 0) {
                prevPageHostSegment = allHostSegments[index - 1];
            }
            if (index < allHostSegments.length - 1) {
                nextPageHostSegment = allHostSegments[index + 1];
            }
        }
        return [prevPageHostSegment, nextPageHostSegment];
    };


    /**
     * 保存当前页面所有小题的答案，并记录乱序信息
     */
    QTIEngine.prototype.saveCurrentPageItemsAnswers = function(callback) {
        var hostSegment = this.currentItemRef;
        if (hostSegment) {
            console.log('##PAGE-NORMAL##:saveCurrentPageItemsAnswers answer:');
            var answersHash = hostSegment.getAnswerlist();
            QTIResource.saveAnswer(answersHash.allItems(), callback);
        }
    };

    /**
     * 保存当前页面所有小题的乱序信息
     */
    QTIEngine.prototype.saveCurrentPageRandomInfo = function(callback) {
        var hostSegment = this.currentItemRef;
        if (hostSegment) {
            do {
                this.randomInfo.concat(hostSegment.getRandomInfo());
                hostSegment = hostSegment.parent;
            } while (hostSegment);
            QTIResource.saveRandomInfo(this.randomInfo.allItems(), callback);
        }
    };

    /**
     * 获取所有需要额外保存的答案文件
     */
    QTIEngine.prototype.getAllExternalAnswers = function() {
        var items = new Hashtable();
        for (var i = 0, len = this.allItemRefSegments.length; i < len; i++) {
            items.concat(this.allItemRefSegments[i].getExternalAnswer());
        }
        return items;
    }

    /**
     * 获取所有的答案保存信息
     */
    QTIEngine.prototype.getAllAnswers = function() {
        var items = new Hashtable();
        for (var i = 0, len = this.allItemRefSegments.length; i < len; i++) {
            items.concat(this.allItemRefSegments[i].getAnswerlist());
        }
        return items;
    }

    /**
     * 根据资源筛选器获取内容
     */
    QTIEngine.prototype.getSegmentAttribute = function(selector) {
        try {
            var arrMember = selector.split(/\.|>/g);
            var property = arrMember[0];
            var mtProperty = property.match(/\[\s*(\w+)\s*\=\s*(\w+)\s*\]/); //[name=content]
            property = property.replace(/\[.+?\]/g, "");

            var nodes = [];
            nodes.push(this.paperTree);
            while (nodes.length > 0) {
                var children = [];
                if (nodes[0].segementType.toLowerCase() == property.toLowerCase()) {
                    var found = null;
                    // 根据筛选器找到相应的data节点，没有配置筛选器的默认选取第一个
                    if (!mtProperty)
                        found = nodes[0];
                    else
                        found = _.find(nodes, function(node) { return node[mtProperty[1]] == mtProperty[2]; });

                    if (found && found[arrMember[1]])
                        return found[arrMember[1]].trimCData();
                    else
                        return "";
                } else {
                    nodes.forEach(function(node) { children = children.concat(node.children); });
                }

                nodes = children;
            }
        } catch (error) {
            console.error('获取Segement Attribute发生异常:', error);
        }

        return "";
    }


    /**
     * 根据资源筛选器获取data节点属性
     */
    QTIEngine.prototype.getDataContent = function(selector, flag) {
        try {
            var arrMember = selector.split(/\.|>/g);
            var property = arrMember[0];
            var mtProperty = property.match(/\[\s*(\w+)\s*\=\s*(\w+)\s*\]/); //[name=content]
            // 获取data的序号，支持多个同名的data节点
            var index = property.match(/\[\s*(\w+)\s*\]/); //[1]
            index = index ? index[1] : 0;
            property = property.replace(/\[.+?\]/g, "");

            var nodes = [];
            nodes.push(this.paperTree);
            while (nodes.length > 0) {
                var children = [];
                if (nodes[0].segementType.toLowerCase() == property.toLowerCase()) {
                    var found = null;
                    // 根据筛选器找到相应的segement节点，没有配置筛选器的默认选取第一个
                    if (!mtProperty && nodes.length > index)
                        found = nodes[index];
                    else
                        found = _.find(nodes, function(node) { return node[mtProperty[1]] == mtProperty[2]; });
                    // 根据找到的segement节点，查找相应的data标签
                    if (found)
                        return found.dataContent(arrMember[1], flag);
                    else
                        return "";
                } else {
                    nodes.forEach(function(node) { children = children.concat(node.children); });
                }

                nodes = children;
            }
        } catch (error) {
            console.error('获取Segement Attribute发生异常:', error);
        }

        return "";
    }

    /**跳到下一个Page的第一个Action */
    QTIEngine.prototype.__getNextPageStartAction = function(itemIdentifier) {
        var that = this;
        var item = null;
        if (that.allPageSegments && that.allPageSegments.length > 0) {
            var len = that.allPageSegments.length;
            for (var i = 0; i < len; i++) {
                if (that.allPageSegments[i].identifier == itemIdentifier) {
                    // 记录完成page 恢复时进入下一page
                    item = that.allPageSegments[i+1];
                    // item = that.allPageSegments[i];
                    break;
                }
            }
        }

        return item && item.actions[0].actionId;
    };

    /**恢复各个item中的答案 */
    QTIEngine.prototype.__resumeItemRefAnswer = function(answerList) {
        var that = this;
        if (that.allItemRefSegments && that.allItemRefSegments.length > 0) {
            var len = that.allItemRefSegments.length;
            for (var i = 0; i < len; i++) {
                var itemref = that.allItemRefSegments[i];
                for (var j = 0; j < answerList.length; j++) {
                    var answer = answerList[j];
                    // 兼容处理LASAA(制卷命名方式)和用卷(LASA_1_1), 判断方式统一
                    var itemref_id = itemref.identifier.split('_').join('');
                    var answer_id = answer._id.split('_').join('');
                    if (itemref_id == answer_id.slice(0, -1)) {
                        console.log('恢复数据');
                        var obj = {
                            type:answer._type || '', // 小题类型
                            title:answer._sectiontitle||'', //题型名称
                            serialNum:answer._serialNum || '', // 小题归属层级编号
                            category:answer._category || '', // category
                            value:answer.__cdata, // 转字符串
                            resId: answer._resId || '',
                            resIndex: answer._resIndex || '',
                            fullScore: answer._fullScore || ''
                        }
                        itemref.answers.add(answer._id, obj)
                    }
                }
            }
        }
    }

    /** 
     * events,缓存当前执行的一些状态信息
     * 主要给跳题,跳页等缓存一些状态信息
     */
    QTIEngine.prototype.events = {
        onBegin: function(callback) { if (callback) callback(); },
        onStopped: function(callback) { if (callback) callback(); },
        onEnd: function(callback) { if (callback) callback(); },
        onAssessmentTestStart: function(eventArgs, callback) { if (callback) callback(); },
        onAssessmentTestEnd: function(eventArgs, callback) { if (callback) callback(); },
        onTestPartStart: function(eventArgs, callback) { if (callback) callback(); },
        onTestPartEnd: function(eventArgs, callback) { if (callback) callback(); },
        onAssessmentSectionStart: function(eventArgs, callback) { if (callback) callback(); },
        onAssessmentSectionEnd: function(eventArgs, callback) { if (callback) callback(); },
        onAssessmentItemStart: function(eventArgs, callback) { if (callback) callback(); },
        _onAssessmentItemStart: function(eventArgs, callback) {
            this.currentItemRef = eventArgs.segement;
            this.events.onAssessmentItemStart(eventArgs, callback);
        },
        onAssessmentItemEnd: function(eventArgs, callback) { if (callback) callback(); },
        _onAssessmentItemEnd: function(eventArgs, callback) {
            var that = this;
            console.log('stepMode::', this.stepMode);
            // 保存当前小题的答案
            that.saveCurrentPageItemsAnswers(function() {
                that.saveCurrentPageRandomInfo(function() {
                    if (!(that.stepMode == that.STEP_MODE.item)) {
                        console.log('stepMode::continue...');
                        that.events.onAssessmentItemEnd(eventArgs, callback);
                    }
                })
            });
        },
        onAssessmentPageStart: function(eventArgs, callback) { if (callback) callback(); },
        onAssessmentPageEnd: function(eventArgs, callback) { if (callback) callback(); },
        _onAssessmentPageEnd: function(eventArgs, callback) { 
            var that = this;
            that.events.onAssessmentPageEnd(eventArgs, callback);
        },
        onNoPreItem: function(eventArgs, callback) { if (callback) callback(); },
        onNoNextItem: function(eventArgs, callback) { if (callback) callback(); },
        onItemSelected: function(eventArgs, callback) { if (callback) callback(); }
    };

    return new QTIEngine();

})(jQuery);