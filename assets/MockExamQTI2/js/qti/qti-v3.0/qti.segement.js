var EnumSegementType = {
    Abstract: 'Abstract', //virtual segement.
    AssessmentTest: 'AssessmentTest',
    TestPart: 'TestPart',
    AssessmentSection: 'AssessmentSection',
    AssessmentScreen: 'AssessmentScreen',
    AssessmentItemRef: 'AssessmentItemRef'
};

var EnumSegementDisplayMode = {
    Auto: 'auto',
    Manual: 'manual'
}

var EnumItemType = {
    Normal: 'normal',
    Listen: 'listen',
    Oral: 'oral'
};

/**
 * The grandpa of all qti node.
 * 树的根节点,也是所有子节点类的父类
 */
var AbstractSegement = (function($) {

    function AbstractSegement(parentSegement, resProxy) {

        this.segementType = EnumSegementType.Abstract;

        this.identifier = null;

        this.title = null;

        this.jQueryNode = null;

        //typeof AbstractSegement.
        this.parent = parentSegement;

        // 是否自动显示内容
        this.displayMode = EnumSegementDisplayMode.Auto;

        //子Segement
        this.children = [];

        //数据节点
        this.data = [];

        //actions
        this.actions = [];

        //page值
        this.page = null;

        this.pageObj = null;

        //每个部分考试的限制时间,秒为单位
        this.time = -1;

        //乱序信息
        this.randomInfo = new Hashtable();
    }

    //初始化开始
    AbstractSegement.prototype.initialize = function(callback) {

    };

    //初始化子节点对象
    AbstractSegement.prototype.initChildren = function() {};

    //初始化原始的action
    AbstractSegement.prototype.initActions = function() {};

    //初始化完成
    AbstractSegement.prototype.onInitialized = function() {

    };

    //获取节点的html
    AbstractSegement.prototype.getHtml = function() {

    };

    //负责显示，先显示父级内容，再显示当前自身的内容
    AbstractSegement.prototype.show = function() {
        if (this.parent) {
            this.parent.show();
        }
        if (this.displayMode == EnumSegementDisplayMode.Auto)
            this.onShown();
    };

    AbstractSegement.prototype.showManual = function() {
        this.onShown();
    }

    //need to implement . 显示自身的内容
    AbstractSegement.prototype.onShown = function() {

    };

    // 获取题目编号
    AbstractSegement.prototype.sequenceNo = function() {
        if (this.sequence)
            return this.sequence++;
        else if (this.parent)
            return this.parent.sequenceNo();
        else
            return "1";
    };

    // 获取当前小题的断点续考信息
    AbstractSegement.prototype.getRandomInfo = function(identifier) {
        if (!identifier)
            return this.randomInfo;

        if (this.randomInfo.contains(identifier))
            return this.randomInfo.items(identifier);
        else if (this.parent)
            return this.parent.getRandomInfo(identifier);
    };

    // 获取作答信息
    AbstractSegement.prototype.responseDeclaration = function(identifier) {

    };

    //隐藏所有的子节点
    AbstractSegement.prototype.emptyBody = function() {
        var $existEle = $(['#', this.identifier, '>.body'].join(''));
        $existEle.empty();
    };

    //由底层往上反推page值，如section的page由item反推得到
    AbstractSegement.prototype.backteppingPage = function() {
        for (var i = 0, len = this.children.length; i < len; i++) {
            this.children[i].backteppingPage();
        }
        
        this.page = this.children[0].page;
    };

    //获取data节点的属性内容，优先从父节点查找，flag为true标记查找的是文件路径，需要拼接二级路径
    AbstractSegement.prototype.dataContent = function(dataName, flag) {
        // 获取data的序号，支持多个同名的data节点
        var index = dataName.match(/\[\s*(\w+)\s*\]/); //[1]
        index = index ? index[1] : 0;

        dataName = dataName.replace(/\[.+?\]/g, "");
        var found = _.filter(this.data, function(dataNode) { return dataNode.attr("name") == dataName; });
        // 从父节点查找
        if (found.length <= index) {
            var node = this.parent;
            while (node && found.length <= index) {
                found = _.filter(node.data, function(dataNode) { return dataNode.attr("name") == dataName; });
                node = node.parent;
            }
        }

        var content = "";
        if (found.length > index) {
            content = found[index].html().trimCData();
            if (flag && found[index].attr("href"))
                content = found[index].attr("href") + "\\" + content;
        }
        content = SS_CLIENT_TYPE_DATA == 'Win32' ? content : FilePath.formatLinuxPath(content);
        return content;
    };

    return AbstractSegement;

})(jQuery);


/**
 * AssessmentTest
 */
var AssessmentTest = (function(_super) {

    extendClass(AssessmentTest, _super);

    function AssessmentTest() {
        _super.apply(this, arguments);
        //
        this.segementType = EnumSegementType.AssessmentTest;
    }

    /**
     * assessmentTest初始化方法
     */
    AssessmentTest.prototype.initialize = function(parentSegement, resumeInfo, jqueryNode, callback) {
        var that = this;
        that.parent = parentSegement;
        that.jQueryNode = jqueryNode;
        // 在AssessmentTest节点恢复断点续考信息
        for (var key in resumeInfo) {
             that.randomInfo.add(key, resumeInfo[key]) 
             this.randomInfo.add(key, resumeInfo[key]) 
        };
        //解析出doc中相关内容
        that.identifier = jqueryNode.attr('identifier');
        that.title = jqueryNode.attr('title');
        var maxTime = jqueryNode.find('AssessmentTest>timeLimits').attr('maxTime');
        that.time = maxTime ? maxTime : -1;
        //递归加载子节点和相应的Action
        that.load(jqueryNode, function() {
            //处理page值反推
            that.backteppingPage();
            if (callback) callback();
        });
    };

    /**
     * assessmentTest初始化子节点
     * 递归完成下级到assessmentRef层的子节点的初始化工作
     */
    AssessmentTest.prototype.load = function(assessmentTestNode, callback) {
        var that = this;
        that.actions.clear();
        that.children = [];
        assessmentTestNode.find('assessmentTest>data').each(function() { that.data.push($(this)); });

        //start action.
        that.actions.push(QTIActionFactory(EnumActionType.AssessmentTest_Start, that));
        //display action.
        that.actions.push(QTIActionFactory(EnumActionType.AssessmentTest_Display, that));
        //递归解析子节点和本节点的Action
        async.eachSeries(assessmentTestNode.children(), function(testPartNode, callback) {
            // 子节点
            if (testPartNode.nodeName.toLowerCase() == 'testpart') {
                var testPart = new TestPart();
                testPart.initialize(that, $(testPartNode), function() {
                    that.children.push(testPart);
                    that.actions = that.actions.concat(testPart.actions);
                    return callback();
                });
                // 本节点的Action
            } else if (testPartNode.nodeName.toLowerCase() == 'mediablock') {
                var actionAttr = $(testPartNode).attr('action');
                that.actions.push(QTIActionFactory(actionAttr, that, $(testPartNode)));
                return callback();
            } else {
                return callback();
            }
        }, function(err) {
            if (err) throw err;
            //end action.
            that.actions.push(QTIActionFactory(EnumActionType.AssessmentTest_End, that));
            if (callback) callback();
        });
    };

    /**
     * assessmentTest的html标签
     */
    AssessmentTest.prototype.getHtml = function() {
        var that = this;
        var htmlContent = [];
        htmlContent.push('<div class="assessmentTest" id="' + that.identifier + '">');
        that.jQueryNode.find("assessmentTest>stylesheet").each(function() {
            var cssFile = QTIResource.getResourcePath($(this).attr('href'));
            htmlContent.push('<link rel="stylesheet" type="text/css" href="' + cssFile + '"/>');
        });
        that.jQueryNode.find("assessmentTest>rubricBlock").each(function() {
            htmlContent.push(HtmlParserHelper.parse(that.identifier, this.tagName, $(this), that));
        });
        htmlContent.push('<div class="body"></div>');
        htmlContent.push('</div>');
        htmlContent.push('<div class="responseDeclaration" style="display:none"></div>');
        return htmlContent.join('');
    };

    /**
     *显示动作
     */
    AssessmentTest.prototype.onShown = function() {
        var $existTest = $(['#', this.identifier].join(''));
        if (!($existTest && $existTest.length > 0)) {
            var html = this.getHtml();
            $('#context').html(html);
        }
    };


    return AssessmentTest;

})(AbstractSegement);


/**
 * TestPart部分
 */
var TestPart = (function(_super) {
    extendClass(TestPart, _super);

    function TestPart() {
        _super.apply(this, arguments);
        this.segementType = EnumSegementType.TestPart;
    }

    TestPart.prototype.initialize = function(parentSegement, jqueryNode, callback) {
        this.parent = parentSegement;
        this.jQueryNode = jqueryNode;
        //解析出doc中相关内容
        this.identifier = $(jqueryNode).attr('identifier');
        this.title = $(jqueryNode).attr('title');
        var maxTime = $(jqueryNode).find('testPart>timeLimits').attr('maxTime');
        this.time = maxTime ? maxTime : -1;

        //初始化下一级
        this.load($(jqueryNode), function() {
            if (callback) callback();
        });
    };

    /**
     * assessmentTest初始化子节点
     * 递归完成下级到assessmentRef层的子节点的初始化工作
     */
    TestPart.prototype.load = function(testPartNode, callback) {
        var that = this;
        that.actions.clear();
        that.children = [];
        testPartNode.find('testPart>data').each(function() { that.data.push($(this)); });

        //start action.
        that.actions.push(QTIActionFactory(EnumActionType.TestPart_Start, that));
        //display action.
        that.actions.push(QTIActionFactory(EnumActionType.TestPart_Display, that));
        //递归解析子节点和本节点的Action
        async.eachSeries(testPartNode.children(), function(assessmentSectionNode, callback) {
            // 子节点
            if (assessmentSectionNode.nodeName.toLowerCase() == 'assessmentsection') {
                var section = new AssessmentSection();
                section.initialize(that, $(assessmentSectionNode), function() {
                    that.children.push(section);
                    that.actions = that.actions.concat(section.actions);
                    return callback();
                });
                // 本节点的Action
            } else if (assessmentSectionNode.nodeName.toLowerCase() == 'mediablock') {
                var actionAttr = $(assessmentSectionNode).attr('action');
                that.actions.push(QTIActionFactory(actionAttr, that, $(assessmentSectionNode)));
                return callback();
            } else {
                return callback();
            }
        }, function(err) {
            if (err) throw err;
            //end action.
            that.actions.push(QTIActionFactory(EnumActionType.TestPart_End, that));
            if (callback) callback();
        });
    };

    TestPart.prototype.getHtml = function() {
        var that = this;
        var htmlContent = [];
        htmlContent.push('<div class="testPart" id="' + that.identifier + '">');
        that.jQueryNode.find("testPart>rubricBlock").each(function() {
            htmlContent.push(HtmlParserHelper.parse(that.identifier, this.tagName, $(this), that));
        });
        htmlContent.push('<div class="body"></div>');
        htmlContent.push('</div>');
        return htmlContent.join('');
    };

    TestPart.prototype.onShown = function() {
        var parentId = this.parent.identifier;
        var $parentBody = $(['#', parentId, '>.body'].join(''));
        var $existPart = $parentBody.find(['#', this.identifier].join(''));
        if (!($existPart && $existPart.length > 0)) {
            var html = this.getHtml();
            $parentBody.append(html);
        }
    };

    return TestPart;

})(AbstractSegement);


/**
 * AssessmentSection部分
 */
var AssessmentSection = (function(_super) {
    extendClass(AssessmentSection, _super);

    function AssessmentSection() {
        _super.apply(this, arguments);

        //节点类型
        this.segementType = EnumSegementType.AssessmentSection;
    }

    AssessmentSection.prototype.initialize = function(parentSegement, jqueryNode, callback) {
        this.parent = parentSegement;
        this.jQueryNode = jqueryNode;
        //解析出doc中相关内容
        this.identifier = $(jqueryNode).attr('identifier');
        this.title = $(jqueryNode).attr('title');
        var maxTime = $(jqueryNode).find('assessmentSection>timeLimits').attr('maxTime');
        this.time = maxTime ? maxTime : -1;
        this.shuffle = $(jqueryNode).attr('shuffle') == 'true' ? true : false;

        this.displayMode = $(jqueryNode).attr('display') && $(jqueryNode).attr('display') == "manual" ? EnumSegementDisplayMode.Manual : EnumSegementDisplayMode.Auto;

        this.randomInfo.clear();

        //初始化下一级
        this.load($(jqueryNode), function() {
            if (callback) callback();
        });
    };

    /**
     * assessmentTest初始化子节点
     * 递归完成下级到assessmentRef层的子节点的初始化工作
     */
    AssessmentSection.prototype.load = function(assessmentSectionNode, callback) {
        var that = this;
        that.actions.clear();
        that.children = [];
        assessmentSectionNode.find('assessmentSection>data').each(function() { that.data.push($(this)); });

        //start action.
        that.actions.push(QTIActionFactory(EnumActionType.AssessmentSection_Start, that));
        //display action.
        that.actions.push(QTIActionFactory(EnumActionType.AssessmentSection_Display, that));

        // itemRef乱序
        var assessmentitemrefList = assessmentSectionNode.children("assessmentitemref");
        var itemIndexRemoveUnShuffle =[];
        $.each(assessmentitemrefList,function(index,itemRef){
            var shuffleFlag = $(this).attr('unShuffle');
            if(shuffleFlag){
                itemIndexRemoveUnShuffle.push(index);
            }
        })
        var assessmentitemrefListShuffle = [];
        var randomIndex = this.getRandomInfo(this.identifier) || serialArray(assessmentitemrefList.length, this.shuffle);
        itemIndexRemoveUnShuffle.forEach(function(num,index){
            randomIndex.forEach(function(rnum, rindex) {
                if(num==rnum){
                    var val  = randomIndex[rnum];
                    randomIndex[rnum] = rnum;
                    randomIndex[rindex] = val;
                }
            });
        })
        //var assessmentitemrefList = assessmentSectionNode.children("assessmentitemref");
        //var assessmentitemrefListShuffle = [];
        //var randomIndex = this.getRandomInfo(this.identifier) || serialArray(assessmentitemrefList.length, this.shuffle);
        // 保存乱序信息
        this.randomInfo.add(this.identifier, randomIndex);
        randomIndex.forEach(function(num, index) {
            var itemRef = $(assessmentitemrefList[num]).clone();
            // screen属性不进行乱序
            itemRef.attr('screen', $(assessmentitemrefList[index]).attr('screen'));
            // sequence属性不进行乱序
            itemRef.attr('sequence', $(assessmentitemrefList[index]).attr('sequence'));
            // 所有的data数据不进行乱序
            itemRef.children('data').remove();
            itemRef.append($(assessmentitemrefList[index]).children('data'));
            assessmentitemrefListShuffle.push(itemRef);
        });

        //递归解析子节点和本节点的Action
        var index = 0;
        async.eachSeries(assessmentSectionNode.children(), function(itemRefNode, callback) {
            // 子节点
            if (itemRefNode.nodeName.toLowerCase() == 'assessmentitemref') {
                var itemRef = new AssessmentItemRef();
                itemRef.initialize(that, assessmentitemrefListShuffle[index], '', function() {
                    that.children.push(itemRef);
                    that.actions = that.actions.concat(itemRef.actions);
                    return callback();
                });
                index++;
                // 本节点的Action
            } else if (itemRefNode.nodeName.toLowerCase() == 'mediablock') {
                var actionAttr = $(itemRefNode).attr('action');
                that.actions.push(QTIActionFactory(actionAttr, that, $(itemRefNode)));
                return callback();
            } else {
                return callback();
            }
        }, function(err) {
            if (err) throw err;
            //end action.
            that.actions.push(QTIActionFactory(EnumActionType.AssessmentSection_End, that));
            if (callback) callback();
        });
    };

    AssessmentSection.prototype.onShown = function() {
        var parentId = this.parent.identifier;
        var $parentBody = $(['#', parentId, '>.body'].join(''));
        var $existSection = $parentBody.find(['#', this.identifier].join(''));
        if (!($existSection && $existSection.length > 0)) {
            var html = this.getHtml();
            $parentBody.append(html);
        }
        // 继续加载下级节点
        if (this.children.length > 0 && this.displayMode == EnumSegementDisplayMode.Manual) {
            this.children.forEach(function(item, index) {
                item.onShown();
            })
        }
    };

    AssessmentSection.prototype.getHtml = function() {
        var that = this;
        var htmlContent = [];
        htmlContent.push('<div class="assessmentSection" id="' + that.identifier + '">');
        that.jQueryNode.find("assessmentSection>rubricBlock").each(function() {
            htmlContent.push(HtmlParserHelper.parse(that.identifier, this.tagName, $(this), that));
        });
        htmlContent.push('<div class="body"></div>');
        htmlContent.push('</div>');
        return htmlContent.join('');
    };

    AssessmentSection.prototype.backteppingPage = function() {
        if (this.children.length > 0) {
            this.page = this.children[0].page;
        } else {
            //空section生成一个独立的page值
            this.page = this.identifier;
        }
    };

    return AssessmentSection;

})(AbstractSegement);


/**
 * AssessmentItemRef部分
 */
var AssessmentItemRef = (function(_super) {
    extendClass(AssessmentItemRef, _super);

    function AssessmentItemRef() {
        _super.apply(this, arguments);

        this.segementType = EnumSegementType.AssessmentItemRef;

        //item.xml的href
        this.href = null;

        //page值
        this.page = null;

        //xml
        this.xmlDoc = null;

        //小题描述
        this.description = '';

        //type=1,听力,type=2,口语题型,type=0,常规题型
        this.itemType = EnumItemType.Normal;

        //小题页面缓存
        this.cachehtml = '';

        //答案保存节点缓存
        this.responsehtml = '';

        //答案信息
        this.answers = new Hashtable();

        //需要保存外部文件的答案信息（口语题）
        this.externalAnswers = new Hashtable();

        // 内部的Interaction是否需要乱序
        this.shuffle = false;

        // item内部的小题序号
        this.sequence = 1;
    }

    //type=1听力,type=2,口语题,type=0常规题
    AssessmentItemRef.prototype._getItemType = function(itemType) {
        if (itemType.indexOf('listen')!=-1) {
            return EnumItemType.Listen;
        } else if (itemType.indexOf('oral')!=-1) {
            return EnumItemType.Oral;
        }

        return EnumItemType.Normal;
    }

    AssessmentItemRef.prototype.initialize = function(parentSegement, jqueryNode, description, callback) {
        var that = this;
        this.parent = parentSegement;
        this.jQueryNode = jqueryNode;
        this.description = description;

        //解析出doc中相关内容
        this.identifier = $(jqueryNode).attr('identifier');
        this.title = $(jqueryNode).attr('title') || '';
        this.href = $(jqueryNode).attr('href');
        var maxTime = $(jqueryNode).find('assessmentItemRef>timeLimits').attr('maxTime');
        this.time = maxTime ? maxTime : -1;
        $(jqueryNode).find('assessmentItemRef>weight').each(function(i) {
            that.weights.push($(this).attr('value'));
        });

        var type = $(jqueryNode).attr('itemType') ? $(jqueryNode).attr('itemType') : EnumItemType.Normal;
        this.itemType = this._getItemType(type);

        this.displayMode = $(jqueryNode).attr('display') && $(jqueryNode).attr('display') == "manual" ? EnumSegementDisplayMode.Manual : EnumSegementDisplayMode.Auto;

        this.page = $(jqueryNode).attr('screen');
        if (!this.page || this.page.trim() == "") {
            this.page = new Date().toFormatString('yyyyMMddHHmmssfff');
        }

        // item内部的小题序号
        this.sequence = $(jqueryNode).attr('sequence') ? parseInt($(jqueryNode).attr('sequence')) : 1;
        this.shuffle = $(jqueryNode).attr('shuffle') == 'true' ? true : false;
        this.randomInfo.clear();

        //初始化下一级,itemRef是树中最底一级结构
        this.load($(jqueryNode), function() {
            if (callback) callback();
        });
    };

    /**
     * assessmentTest初始化子节点
     * 递归完成下级到assessmentRef层的子节点的初始化工作
     */
    AssessmentItemRef.prototype.load = function(assessmentItemRefNode, callback) {
        var that = this;
        that.actions.clear();
        that.children = [];
        assessmentItemRefNode.find('assessmentItemRef>data').each(function() { that.data.push($(this)); });

        //start action.
        that.actions.push(QTIActionFactory(EnumActionType.AssessmentItemRef_Start, that));
        //display action.
        that.actions.push(QTIActionFactory(EnumActionType.AssessmentItemRef_Display, that));

        //递归解析子节点和本节点的Action
        assessmentItemRefNode.children().each(function() {
            var childNode = $(this)[0];
            if (childNode.nodeName.toLowerCase() == 'mediablock') {
                var actionAttr = $(childNode).attr('action');
                that.actions.push(QTIActionFactory(actionAttr, that, $(childNode)));
            }
        });
        //解析item.xml文件
        QTIResource.load(QTIResource.getResourcePath(assessmentItemRefNode.attr("identifier") + "\\" + assessmentItemRefNode.attr('href')), function(xmlContent) {
            that.initItemXml(assessmentItemRefNode.attr("identifier"), xmlContent);
            //end action.
            that.actions.push(QTIActionFactory(EnumActionType.AssessmentItemRef_End, that));
            if (callback) return callback();
        });
    };

    //初始化小题xml
    AssessmentItemRef.prototype.initItemXml = function(identifier, itemXmlString) {
        var that = this;
        var parser = new DOMParser();
        itemXmlString = itemXmlString.replace('<?xml version=\"1.0\" encoding=\"utf-8\"?>', '').replace('<?xml version=\"1.0\" encoding=\"UTF-8\"?>', '');
        this.xmlDoc = $(parser.parseFromString(itemXmlString, "text/xml"));
        //递归item.xml的Action，放到action列表后面，但是在end动作之前
        this.xmlDoc.find('itemBody').children('mediaBlock').each(function(index, childNode) {
            // this.xmlDoc.find('mediaBlock').each(function(index, childNode) {
            var actionAttr = $(childNode).attr('action');
            that.actions.push(QTIActionFactory(actionAttr, that, $(childNode)));
        });
        this.xmlDoc.find('data').each(function() {
            $(this).attr("href", identifier);
            that.data.push($(this));
        });
    };

    // 获取作答信息
    AssessmentItemRef.prototype.responseDeclaration = function(identifier) {
        return this.jQueryNode.find('assessmentItemRef>questionInteraction>responseDeclaration[identifier=' + identifier + ']');
    };

    //获取响应单位题目的id列表
    AssessmentItemRef.prototype.getResponseIdList = function() {
        if (!this.xmlDoc) {
            throw new Error('AssessmentItemRef.getResponseIdList:还没有成功加载小题xml.');
        }

        var that = this;
        var array = [];
        var $assessmentItem = this.xmlDoc.find('assessmentItem');
        if ($assessmentItem) {
            $assessmentItem.find('responseDeclaration').each(function() {
                array.push(that.identifier + "." + $(this).attr('identifier'));
            });
        }
        //兼容UT格式
        that.jQueryNode.find('assessmentItemRef>questionInteraction>responseDeclaration').each(function() {
            array.push($(this).attr('identifier'));
        });

        return array;
    };

    //实时从当前展示的题目页面中获取响应答案列表
    AssessmentItemRef.prototype.saveAnswerlist = function() {
        if (!this.xmlDoc) {
            throw new Error('AssessmentItemRef.getAnswerlist:还没有成功加载小题xml.');
        }

        var responseIdList = this.getResponseIdList();
        //答案是HashTable
        this.answers = AnswerAnalyzerHelper.analyze(responseIdList);
    };

    //实时从当前展示的题目页面中获取随机信息
    AssessmentItemRef.prototype.saveInterationRandomInfo = function() {
        var responseIdList = this.getResponseIdList();
        this.randomInfo.concat(AnswerAnalyzerHelper.analyzeRandomInfo(responseIdList));
    };

    //实时从当前展示的题目页面中获取响应答案列表
    AssessmentItemRef.prototype.getAnswerlist = function() {
        return this.answers;
    };

    //保存需要外部单独存储的答案文件
    AssessmentItemRef.prototype.setExternalAnswer = function(identifier, answer) {
        this.externalAnswers.add(identifier, answer);
        $("input[name='" + identifier + "']").val(answer);
    };

    //获取需要外部单独存储的答案文件
    AssessmentItemRef.prototype.getExternalAnswer = function() {
        return this.externalAnswers;
    };

    //获取显示的html
    AssessmentItemRef.prototype.getHtml = function() {
        var that = this;
        if (!that.xmlDoc) {
            throw new Error('AssessmentItemRef.getHtml:还没有成功加载小题xml.');
        }

        var htmlContent = [];
        htmlContent.push('<div class="assessmentItemRef" id="' + that.identifier + '">');
        that.jQueryNode.find("assessmentItemRef>rubricBlock").each(function() {
            htmlContent.push(HtmlParserHelper.parse(that.identifier, this.tagName, $(this), that));
        });
        htmlContent.push('<div class="body">');
        // htmlContent.push('<div class="questionInteractions">');
        //htmlContent.push('<div class="simpleChoice questionInteractions question-type type-choice">');

        // 解析小题内容
        if (that.cachehtml == '') {
            var questionInteractions = that.jQueryNode.find('assessmentItemRef>questionInteraction');
            var xtQuestionNodes = that.xmlDoc.find('assessmentItem>itemBody>questionInteraction');
            if (xtQuestionNodes.length == 0) {
                xtQuestionNodes = that.xmlDoc.find('item>group>question');
            }

            var cacheHtmlContent = [];
            var responseHtmlContent = [];

            // itemRef内部乱序
            var randomIndex = that.getRandomInfo(that.identifier) || serialArray(questionInteractions.length, that.shuffle);
            // 保存乱序信息
            that.randomInfo.add(that.identifier, randomIndex);
            randomIndex.forEach(function(num, index) {
                cacheHtmlContent.push(HtmlParserHelper.parseInteration(that.identifier, $(questionInteractions[num]), $(xtQuestionNodes[num]), that));
                responseHtmlContent.push(HtmlParserHelper.parseResponseDeclaration($(questionInteractions[num]).children('responseDeclaration')));
            });
            that.cachehtml = cacheHtmlContent.join('');
            that.responsehtml = responseHtmlContent.join('');
        }

        $(".responseDeclaration").append(that.responsehtml);
        htmlContent.push(that.cachehtml);

        htmlContent.push('</div>');
        // htmlContent.push('</div>');
        // htmlContent.push('</div>');
        return htmlContent.join('');
    };

    //显示小题内容,先判断存在，然后再显示
    AssessmentItemRef.prototype.onShown = function() {
        var parentId = this.parent.identifier;
        var $parentBody = $(['#', parentId, '>.body'].join(''));
        var $existItem = $parentBody.find(['#', this.identifier].join(''));
        if (!($existItem && $existItem.length > 0)) {
            var html = this.getHtml();
            $parentBody.append(html);
        }
    };

    return AssessmentItemRef;

})(AbstractSegement);


/**
 * AssessmentPage部分
 */
var AssessmentPage = (function(_super) {
    extendClass(AssessmentPage, _super);

    function AssessmentPage(segement, pageIdentifier) {
        _super.apply(this, arguments);

        this.identifier = 'page@' + pageIdentifier;

        //prop
        this.isInitialized = false;

        //一页显示的所有小题的答案信息
        this.answersHash = new Hashtable();
    }

    //initialize the page on the tree.
    AssessmentPage.prototype.initialize = function() {
        this.isInitialized = false;
        //初始化默认的action信息
        this.initActions();
    };

    //初始化动作
    AssessmentPage.prototype.initActions = function() {
        var that = this;
        that.actions.clear();

        //start action.
        that.actions.push(QTIActionFactory(EnumActionType.Page_Start, that));
        //display action.
        that.actions.push(QTIActionFactory(EnumActionType.Page_Display, that));
        //准备资源action.
        that.actions.push(QTIActionFactory(EnumActionType.Page_Prepare, that));
        //end action.
        that.actions.push(QTIActionFactory(EnumActionType.Page_End, that));
    };

    //添加小题
    AssessmentPage.prototype.appendItem = function(itemRef) {
        if (this.children.indexOf(itemRef) == -1) {
            this.children.push(itemRef);
        }
    };

    //prepare resource and answers for this screen.
    AssessmentPage.prototype.prepare = function(callback) {
        var that = this;
        //3.recovery answer info

        that.__getAnswerHash(function(ret) {
            if (!ret)
                return that.__onPreparingError(callback);
            else {
                if (!that.isInitialized) {
                    return that.__onPreparingSuccess(callback);
                } else {
                    if (callback) {
                        callback.apply(that, [false]);
                    }
                }
            }
        });
    };

    //0. on error.
    AssessmentPage.prototype.__onPreparingError = function(callback) {
        console.log("加载资源失败");
        //todo:当下去资源失败时，给出提示等。
        this.__hideWait();
        //告知结果
        if (callback) {
            callback.apply(this, [false]);
        }
    };

    //0. on success.
    AssessmentPage.prototype.__onPreparingSuccess = function(callback) {
        console.log("成功加载资源");
        //关闭等待效果
        this.__hideWait();

        //将当前页除用户追加的action外，都排到display后面
        var pagePrepare = this.actions[2];
        //调整display顺序
        QTIEngine.sortPageActions(pagePrepare);

        //显示资源
        this.show();

        this.isInitialized = true;
        //告知加载结构
        if (callback) {
            callback.apply(this, [true]);
        }
    };

    //0. show waitting.
    AssessmentPage.prototype.__showWait = function() {

        //todo:展示一个等待效果
        //alert('waiting...');
        console.log('wating...');

    };

    //0. close waiting.                                                    ·
    AssessmentPage.prototype.__hideWait = function() {

        //todo:关闭等待效果
        //alert('hide waiting...');
        console.log('hide wating...');

    };

    //5.获取一页显示的小题答案列表信息
    AssessmentPage.prototype.__getAnswerHash = function(callback) {
        var that = this;
        var itemArray = [];
        for (var i = 0, len = this.children.length; i < len; i++) {
            var itemRef = this.children[i];
            itemArray.push(itemRef.identifier);
        }
        // //读取所有答案信息
        // if (itemArray.length > 0) {
        //     getItemAnswers(itemArray, function (retObj) {
        //         if (retObj.flag == EnumFlag.Success) {
        //             if (retObj.data) {
        //                 //将所有答案信息存储起来
        //                 that.answersHash.clear();
        //                 for (var i = 0, len = that.children.length; i < len; i++) {
        //                     var responseIdList = that.children[i].getResponseIdList();
        //                     for (var j = 0, length = responseIdList.length; j < length ; j++) {
        //                         if (retObj.data[responseIdList[j]]) {
        //                             that.answersHash.add(responseIdList[j], retObj.data[responseIdList[j]]);
        //                         }
        //                         else {
        //                             that.answersHash.add(responseIdList[j], '');
        //                         }
        //                     }
        //                 }
        //             }
        //         }

        //         if (callback) {
        //             callback.apply(that, [retObj.flag == EnumFlag.Success]);
        //         }
        //     });
        // }
        // else {
        if (callback) {
            callback.apply(that, [true]);
        }
        // }
    };

    //将答案解析到页面展示中
    //一题一解析
    AssessmentPage.prototype.setAnswers = function(itemRef) {
        var responseIdList = itemRef.getResponseIdList();
        var itemRefHash = new Hashtable();
        for (var i = 0, len = responseIdList.length; i < len; i++) {
            var key = responseIdList[i];
            var answer = this.answersHash.items(key);
            itemRefHash.add(key, answer);
        }
        // AnswerAnalyzerHelper.setAnswers(itemRefHash);
    };

    //在page的show时，告知上一级section清空上一页的内容
    AssessmentPage.prototype.onShown = function() {
        //this.parent.emptyBody();
        $('#context').html(''); //清空页内容
    };

    return AssessmentPage;

})(AbstractSegement);