var EnumActionType = {
    BlankAction: 'Abstract',
    AssessmentTest_Start: 'AssessmentTestStart',
    AssessmentTest_Display: 'AssessmentTestDisplay',
    AssessmentTest_End: 'AssessmentTestEnd',
    TestPart_Start: 'TestPartStart',
    TestPart_Display: 'TestPartDisplay',
    TestPart_End: 'TestPartEnd',
    AssessmentSection_Start: 'AssessmentSectionStart',
    AssessmentSection_Display: 'AssessmentSectionDisplay',
    AssessmentSection_End: 'AssessmentSectionEnd',
    Page_Start: 'AssessmentPageStart',
    Page_Prepare: 'AssessmentPagePrepare',
    Page_Display: 'AssessmentPageDisplay',
    Page_End: 'AssessmentPageEnd',
    AssessmentItemRef_Start: 'AssessmentItemRefStart',
    AssessmentItemRef_Display: 'AssessmentItemRefDisplay',
    AssessmentItemRef_End: 'AssessmentItemRefEnd',
    PlayAction: 'Play',
    WaitAction: 'Wait',
    RecordAction: 'Record',
    PlayvideoAction: 'Playvideo',
    DisplayAction: 'Display',
    RubricBlock: 'RubricBlock',
    SegementDisplayAction: 'SegementDisplay',
    PointCurrentQuestionAction: 'PointCurrentQuestion',	
    ReviewAnswerAction: 'ReviewAnswer',
    SaveReviewAnswerAction: 'SaveReviewAnswer'

};

var EnumActionLevel = {
    Default: 0,
    UserDefine: 1,
    Destructor: 9
}

// Action创建工厂
var QTIActionFactory = function (actionType, segement, actionContentNode) {
    try {
        actionType = actionType[0].toUpperCase() + actionType.substr(1) + 'Action';
        var action = new Function('value', 'return new ' + actionType + '(value)')(segement);
        //var action = eval(`new ${actionType}(segement)`);
        action.initialize(actionContentNode);
        return action;
    } catch (err) {
        console.log('无效actionType', err);
        return null;
    }
};

// The base of Action.
// The action can only execute.no others.
var AbstractAction = (function () {

    function AbstractAction(segement, beginEvent, endEvent) {

        this.actionId = Guid.create();
        this.actionType = EnumActionType.BlankAction;
        this.actionLevel = EnumActionLevel.Default;
        this.hostSegement = segement;
        this.needWaiting = false;
        this.childActions = [];
        this.userData = null;

        //
        this.beginEvent = beginEvent;
        this.endEvent = endEvent;
        // 判断是否需要执行
        this.actionIf = null;
    }

    //set the properties of the action.
    //preparing.
    AbstractAction.prototype.initialize = function (actionContentNode) {
        var that = this;
        if (actionContentNode) {
            this.userData = $(actionContentNode).attr('data-user');
            this.actionIf = $(actionContentNode).attr('qif');
            $(actionContentNode).find('mediaBlock').each(function (index, childNode) {
                var actionAttr = $(childNode).attr('action');
                that.childActions.push(QTIActionFactory(actionAttr, that.hostSegement, $(childNode)));
            });
        }
    };

    //run the action.
    AbstractAction.prototype.execute = function (callback) {
        var that = this;
        var segement = this.hostSegement;

        if(this.actionIf && !eval(this.actionIf)) {
            //when the action complete.
            that.afterExecuting();
            
            //回调
            if (callback) {
                callback.apply(that, [this.actionId, true]);
            }
            return
        }

        //signing before execute.
        this.beforeExecuting();

        //do action.
        this.onExecuting(function (ret) {
            //when the action complete.
            that.afterExecuting();
            
            //回调
            if (callback) {
                callback.apply(that, [that.actionId, ret]);
            }
        }, function () {
            //do child action.
            that.childActions.forEach(function (action) {
                action.execute(function (actionId, ret) {
                    console.log(String.format('执行子流程//actionType={0}/host.identifier={1}', this.actionType, this.hostSegement.identifier));
                });
            });
        });
    };

    //before executing.不用异步，只能同步
    AbstractAction.prototype.beforeExecuting = function () {

        console.log(String.format('[@action.beforeExcuting   ]//actionType={0}/host.identifier={1}', this.actionType, this.hostSegement.identifier));
        if (this.beginEvent) {
            this.beginEvent.apply(this, [{
                actionId: this.actionId,
                actionType: this.actionType,
                segement: this.hostSegement
            }]);
        }
    };

    //实现这个方法，作为具体的action执行步骤
    AbstractAction.prototype.onExecuting = function (callback, childExecuting) {
        if (childExecuting) childExecuting.apply(this, []);
        this.onOverrideExecuting(callback);
    };

    AbstractAction.prototype.onOverrideExecuting = function (callback) {
        var that = this;

        // 强制停止子流程
        if (this.childActions) {
            if (this.childActions.length > 0) {
                this.childActions.forEach(function (action) {
                    action.stopExecuting(null);
                });
            }
        }

        if (callback) {
            callback.apply(that, [true]);
        }
    };

    //after executing.  不用异步，只能同步
    AbstractAction.prototype.afterExecuting = function () {
        if (this.endEvent) {
            this.endEvent.apply(this, [{
                actionId: this.actionId,
                actionType: this.actionType,
                segement: this.hostSegement
            }]);
        }

        console.log(String.format('[@action.afterExcuting    ]//actionType={0}/host.identifier={1}', this.actionType, this.hostSegement.identifier));
    };

    //stop action.
    AbstractAction.prototype.stopExecuting = function (callback) {
        //do child action.
        this.childActions.forEach(function (action) {
            action.stopExecuting(null);
        });

        if (callback) {
            callback.apply(this, [{
                actionId: this.actionId,
                actionType: this.actionType,
                segement: this.hostSegement
            }]);
        }
    };

    AbstractAction.prototype.pause = function (callback) {
        //do child action.
        this.childActions.forEach(function (action) {
            action.pause(null);
        });

        if (callback) {
            callback.apply(this, [{
                actionId: this.actionId,
                actionType: this.actionType,
                segement: this.hostSegement
            }]);
        }
    };

    AbstractAction.prototype.continue = function (callback) {
        //do child action.
        this.childActions.forEach(function (action) {
            action.continue(null);
        });

        if (callback) {
            callback.apply(this, [{
                actionId: this.actionId,
                actionType: this.actionType,
                segement: this.hostSegement
            }]);
        }
    };

    return AbstractAction;

})();


// AssessmentTest开始
var AssessmentTestStartAction = (function (_super) {

    extendClass(AssessmentTestStartAction, _super);

    function AssessmentTestStartAction(segement, beginEvent, endEvent) {
        _super.apply(this, arguments);
        this.actionType = EnumActionType.AssessmentTest_Start;
    }

    AssessmentTestStartAction.prototype.onExecuting = function (callback) {
        QTIEngine.events.onAssessmentTestStart.apply(QTIEngine, [{
            actionId: this.actionId,
            actionType: this.actionType,
            segement: this.hostSegement
        }, function() {
            _super.prototype.onExecuting(callback)
        }]);
    };

    return AssessmentTestStartAction;

})(AbstractAction);

// AssessmentTest显示内容
var AssessmentTestDisplayAction = (function (_super) {
    extendClass(AssessmentTestDisplayAction, _super);

    function AssessmentTestDisplayAction(segement, beginEvent, endEvent) {
        _super.apply(this, arguments);
        this.actionType = EnumActionType.AssessmentTest_Display;
    }

    AssessmentTestDisplayAction.prototype.onExecuting = function (callback) {
        this.hostSegement.show();
        _super.prototype.onExecuting(callback)
    };

    return AssessmentTestDisplayAction;

})(AbstractAction);

// AssessmentTest结束
var AssessmentTestEndAction = (function (_super) {

    extendClass(AssessmentTestEndAction, _super);

    function AssessmentTestEndAction(segement, beginEvent, endEvent) {
        _super.apply(this, arguments);
        this.actionType = EnumActionType.AssessmentTest_End;
        this.actionLevel = EnumActionLevel.Destructor;
    }

    AssessmentTestEndAction.prototype.onExecuting = function (callback) {
        QTIEngine.events.onAssessmentTestEnd.apply(QTIEngine, [{
            actionId: this.actionId,
            actionType: this.actionType,
            segement: this.hostSegement
        }, function () {
            _super.prototype.onExecuting(callback);
        }]);
    };

    return AssessmentTestEndAction;

})(AbstractAction);


// TestPart开始
var TestPartStartAction = (function (_super) {

    extendClass(TestPartStartAction, _super);

    function TestPartStartAction(segement, beginEvent, endEvent) {
        _super.apply(this, arguments);
        this.actionType = EnumActionType.TestPart_Start;
    }

    TestPartStartAction.prototype.onExecuting = function (callback) {

        QTIEngine.events.onTestPartStart.apply(QTIEngine, [{
            actionId: this.actionId,
            actionType: this.actionType,
            segement: this.hostSegement
        }, function () {
            _super.prototype.onExecuting(callback);
        }]);
    };

    return TestPartStartAction;

})(AbstractAction);

// TestPart显示内容
var TestPartDisplayAction = (function (_super) {
    extendClass(TestPartDisplayAction, _super);

    function TestPartDisplayAction(segement, beginEvent, endEvent) {
        _super.apply(this, arguments);
        this.actionType = EnumActionType.TestPart_Display;
    }

    TestPartDisplayAction.prototype.onExecuting = function (callback) {
        this.hostSegement.show();
        _super.prototype.onExecuting(callback)
    };

    return TestPartDisplayAction;

})(AbstractAction);

// TestPart结束
var TestPartEndAction = (function (_super) {

    extendClass(TestPartEndAction, _super);

    function TestPartEndAction(segement, beginEvent, endEvent) {
        _super.apply(this, arguments);
        this.actionType = EnumActionType.TestPart_End;
        this.actionLevel = EnumActionLevel.Destructor;
    }

    TestPartEndAction.prototype.onExecuting = function (callback) {

        QTIEngine.events.onTestPartEnd.apply(QTIEngine, [{
            actionId: this.actionId,
            actionType: this.actionType,
            segement: this.hostSegement
        }, function () {
            _super.prototype.onExecuting(callback);
        }]);
    };

    return TestPartEndAction;

})(AbstractAction);


// AssessmentSection开始
var AssessmentSectionStartAction = (function (_super) {

    extendClass(AssessmentSectionStartAction, _super);

    function AssessmentSectionStartAction(segement, beginEvent, endEvent) {
        _super.apply(this, arguments);
        this.actionType = EnumActionType.AssessmentSection_Start;
    }

    AssessmentSectionStartAction.prototype.onExecuting = function (callback) {

        QTIEngine.events.onAssessmentSectionStart.apply(QTIEngine, [{
            actionId: this.actionId,
            actionType: this.actionType,
            segement: this.hostSegement
        }, function () {
            _super.prototype.onExecuting(callback);
        }]);
    };

    return AssessmentSectionStartAction;

})(AbstractAction);

// AssessmentSection显示内容
var AssessmentSectionDisplayAction = (function (_super) {

    extendClass(AssessmentSectionDisplayAction, _super);

    function AssessmentSectionDisplayAction(segement, beginEvent, endEvent) {
        _super.apply(this, arguments);
        this.actionType = EnumActionType.AssessmentSection_Display;
    }

    AssessmentSectionDisplayAction.prototype.onExecuting = function (callback) {
        this.hostSegement.show();
        _super.prototype.onExecuting(callback)
    };

    return AssessmentSectionDisplayAction;

})(AbstractAction);

// AssessmentSection结束
var AssessmentSectionEndAction = (function (_super) {

    extendClass(AssessmentSectionEndAction, _super);

    function AssessmentSectionEndAction(segement, beginEvent, endEvent) {
        _super.apply(this, arguments);
        this.actionType = EnumActionType.AssessmentSection_End;
        this.actionLevel = EnumActionLevel.Destructor;
    }

    AssessmentSectionEndAction.prototype.onExecuting = function (callback) {

        QTIEngine.events.onAssessmentSectionEnd.apply(QTIEngine, [{
            actionId: this.actionId,
            actionType: this.actionType,
            segement: this.hostSegement
        }, function () {
            _super.prototype.onExecuting(callback);
        }]);
    };

    return AssessmentSectionEndAction;

})(AbstractAction);


// AssessmentPage开始
var AssessmentPageStartAction = (function (_super) {

    extendClass(AssessmentPageStartAction, _super);

    function AssessmentPageStartAction(segement, beginEvent, endEvent) {
        _super.apply(this, arguments);
        this.actionType = EnumActionType.Page_Start;
    }

    AssessmentPageStartAction.prototype.onExecuting = function (callback) {

        QTIEngine.events.onAssessmentPageStart.apply(QTIEngine, [{
            actionId: this.actionId,
            actionType: this.actionType,
            segement: this.hostSegement
        }, function () {
            _super.prototype.onExecuting(callback);
        }]);
    };

    return AssessmentPageStartAction;

})(AbstractAction);

// AssessmentPage准备
var AssessmentPagePrepareAction = (function (_super) {

    extendClass(AssessmentPagePrepareAction, _super);

    function AssessmentPagePrepareAction(segement, beginEvent, endEvent) {
        _super.apply(this, arguments);
        this.actionType = EnumActionType.Page_Prepare;
    }

    AssessmentPagePrepareAction.prototype.onExecuting = function (callback) {
        var that = this;
        that.hostSegement.prepare(function () {
            _super.prototype.onExecuting(callback)
        });
    };

    return AssessmentPagePrepareAction;

})(AbstractAction);

// AssessmentPage显示
var AssessmentPageDisplayAction = (function (_super) {

    extendClass(AssessmentPageDisplayAction, _super);

    function AssessmentPageDisplayAction(segement, beginEvent, endEvent) {
        _super.apply(this, arguments);
        this.actionType = EnumActionType.Page_Display;
    }

    AssessmentPageDisplayAction.prototype.onExecuting = function (callback) {
        this.hostSegement.show();
        _super.prototype.onExecuting(callback)
    };

    return AssessmentPageDisplayAction;

})(AbstractAction);

// AssessmentPage结束
var AssessmentPageEndAction = (function (_super) {

    extendClass(AssessmentPageEndAction, _super);

    function AssessmentPageEndAction() {
        _super.apply(this, arguments);
        this.actionType = EnumActionType.Page_End;
        this.actionLevel = EnumActionLevel.Destructor;
    }

    AssessmentPageEndAction.prototype.onExecuting = function (callback) {
        var that = this;
        this.savePageAllItemRefAnswers(function () {
            QTIEngine.events._onAssessmentPageEnd.apply(QTIEngine, [{
                actionId: this.actionId,
                actionType: this.actionType,
                pageId: this.hostSegement.identifier,
                segement: this.hostSegement
            }, function () {
                _super.prototype.onExecuting(callback);
            }]);
        })
    };

    // 保存当前页下所有item的answer
    AssessmentPageEndAction.prototype.savePageAllItemRefAnswers = function (callback) {
        var page = this.hostSegement;
        if (page.children && page.children.length > 0) {
            page.children.forEach(function (itemRef) {
                if (itemRef) {
                    itemRef.saveAnswerlist();
                }
            });
        }

        return callback.apply(this, []);
    }
    return AssessmentPageEndAction;

})(AbstractAction);


// assessmentItemRef开始
var AssessmentItemRefStartAction = (function (_super) {

    extendClass(AssessmentItemRefStartAction, _super);

    function AssessmentItemRefStartAction(segement, beginEvent, endEvent) {
        _super.apply(this, arguments);
        this.actionType = EnumActionType.AssessmentItemRef_Start;
    }

    AssessmentItemRefStartAction.prototype.onExecuting = function (callback) {
        var that = this;
        var itemRef = this.hostSegement;
        var pageObj = itemRef.pageObject;

        //进入小题时，先让page去测试一下是否准备好资源
        //这种情况，应对跳题直接进入item
        //进入小题时，添加当前题样式
        pageObj.prepare(function (result) {
            if (!result) { //小题已经初始化
                QTIEngine.events._onAssessmentItemStart.apply(QTIEngine, [{
                    actionId: that.actionId,
                    actionType: that.actionType,
                    segement: that.hostSegement
                }, function () {
                    _super.prototype.onExecuting(callback);
                }]);
            } else {
                _super.prototype.onExecuting(callback)
            }
        });
    };

    return AssessmentItemRefStartAction;

})(AbstractAction);

// assessmentItemRef显示
var AssessmentItemRefDisplayAction = (function (_super) {

    extendClass(AssessmentItemRefDisplayAction, _super);

    function AssessmentItemRefDisplayAction(segement, beginEvent, endEvent) {
        _super.apply(this, arguments);
        this.actionType = EnumActionType.AssessmentItemRef_Display;
    }

    AssessmentItemRefDisplayAction.prototype.onExecuting = function (callback) {
        this.hostSegement.show();
        //显示的时候就初始化页面答案值
        this.hostSegement.pageObject.setAnswers(this.hostSegement);
        //restyleButton(); //给选项添加手型
        _super.prototype.onExecuting(callback);
    };

    return AssessmentItemRefDisplayAction;

})(AbstractAction);

// assessmentItemRef结束
var AssessmentItemRefEndAction = (function (_super) {

    extendClass(AssessmentItemRefEndAction, _super);

    function AssessmentItemRefEndAction(segement, beginEvent, endEvent) {
        _super.apply(this, arguments);
        this.actionType = EnumActionType.AssessmentItemRef_End;
        this.actionLevel = EnumActionLevel.Destructor;
    }

    //AssessmentItemRefEndAction中执行保存答案功能再进行回调
    AssessmentItemRefEndAction.prototype.onExecuting = function (callback) {
        var that = this;
        this.saveItemRefAnswers(function () {
            QTIEngine.events._onAssessmentItemEnd.apply(QTIEngine, [{
                actionId: this.actionId,
                actionType: this.actionType,
                segement: this.hostSegement
            }, function () {
                _super.prototype.onExecuting(callback);
            }]);
        });
    };

    AssessmentItemRefEndAction.prototype.saveItemRefAnswers = function (callback) {
        var itemRef = this.hostSegement;
        if (itemRef) {
            itemRef.saveAnswerlist();
            itemRef.saveInterationRandomInfo();
        }

        return callback.apply(this, []);
    };

    return AssessmentItemRefEndAction;

})(AbstractAction);

// 播放事件
var PlayAction = (function (_super) {
    extendClass(PlayAction, _super);

    function PlayAction(segement, beginEvent, endEvent) {
        _super.apply(this, arguments);
        this.actionType = EnumActionType.PlayAction;
        this.actionLevel = EnumActionLevel.UserDefine;
        this.audioFile = null;
        this.title = null;
        this.audioType = null;
        this.needWaiting = true;
    }

    PlayAction.prototype.initialize = function (actionContentNode) {

        _super.prototype.initialize.apply(this, actionContentNode);
        if (actionContentNode) {
            this.audioFile = actionContentNode.attr('file');
            this.title = actionContentNode.attr('title');
            this.audioType = actionContentNode.attr('type');
        }
    };

    PlayAction.prototype.onExecuting = function (callback, childExecuting) {
        var that = this;
        var file = that.hostSegement.dataContent(that.audioFile, true);
        QtiMedia.playSound(that.actionId, that.title, file,
            function (audioTime) { //开始播放回调
                childExecuting();
            },
            function () {
                _super.prototype.onExecuting(callback)
            }, 0);
    };

    PlayAction.prototype.stopExecuting = function (callback) {
        var that = this;
        QtiMedia.stopPlay(that.actionId, function (data) {
            console.log('PlayAction.prototype.stopExecuting // stopPlay stopped');
            _super.prototype.stopExecuting.apply(that, [callback]);
        });
    };

    PlayAction.prototype.pause = function (callback) {
        var that = this;
        QtiMedia.pausePlay(that.actionId, function (data) {
            console.log('PlayAction.prototype.pause');
            _super.prototype.pause.apply(that, [callback]);
        });
    };

    PlayAction.prototype.continue = function (callback) {
        var that = this;
        QtiMedia.continuePlay(that.actionId, function (data) {
            console.log('PlayAction.prototype.continue');
            _super.prototype.continue.apply(that, [callback]);
        });
    };

    return PlayAction;
})(AbstractAction);

// 录音事件
var RecordAction = (function (_super) {
    extendClass(RecordAction, _super);

    function RecordAction(segement, beginEvent, endEvent) {
        _super.apply(this, arguments);
        this.actionType = EnumActionType.RecordAction;
        this.actionLevel = EnumActionLevel.UserDefine;
        this.audioFile = null;
        this.audioType = null;
        this.audioTime = 10;
        this.title = '';
        this.responseIdentifier = null;
        this.needWaiting = true;
    };

    RecordAction.prototype.initialize = function (actionContentNode) {
        _super.prototype.initialize.apply(this, actionContentNode);

        if (actionContentNode) {
            this.title = actionContentNode.attr('title');
            this.audioTime = parseInt(actionContentNode.attr('time'), 10);
            this.audioType = actionContentNode.attr('type');
            this.responseIdentifier = actionContentNode.attr('responseIdentifier');
            var responseDeclaration = this.hostSegement.responseDeclaration(this.responseIdentifier);
            this.audioFile = QTIResource.getAnswerWovName(responseDeclaration.attr('pprcode'), responseDeclaration.attr('file'));
        }
    };

    RecordAction.prototype.onExecuting = function (callback, childExecuting) {
        var that = this;

        QtiMedia.record(that.actionId, that.title, that.audioTime, that.audioFile, function () { //record begin
            childExecuting();
        }, function () { //record end;
            that.hostSegement.setExternalAnswer(that.responseIdentifier, that.audioFile);
            _super.prototype.onExecuting(callback);
        });
    };

    RecordAction.prototype.stopExecuting = function (callback) {
        var that = this;
        QtiMedia.stopRecord(that.actionId, function () {

            // 提交本题 记录当前录音文件
            that.hostSegement.setExternalAnswer(that.responseIdentifier, that.audioFile);

            console.log(' RecordAction.prototype.stopExecuting // stopRecord stopped');
            _super.prototype.stopExecuting.apply(that, [callback]);
        });
    };

    RecordAction.prototype.pause = function (callback) {
        var that = this;
        QtiMedia.pauseRecord(that.actionId, function (data) {
            console.log('RecordAction.prototype.pause');
            _super.prototype.pause.apply(that, [callback]);
        });
    };

    RecordAction.prototype.continue = function (callback) {
        var that = this;
        QtiMedia.continueRecord(that.actionId, function (data) {
            console.log('RecordAction.prototype.continue');
            _super.prototype.continue.apply(that, [callback]);
        });
    };

    return RecordAction;
})(AbstractAction);

// 倒计时事件
var WaitAction = (function (_super) {
    extendClass(WaitAction, _super);

    function WaitAction(segement, beginEvent, endEvent) {
        _super.apply(this, arguments);
        this.actionType = EnumActionType.WaitAction;
        this.actionLevel = EnumActionLevel.UserDefine;
        this.title = null;
        this.time = 0; //parseInt(time, 10);
        this.desc = true; // true：降序，false：升序
        this.needWaiting = true;
    };

    WaitAction.prototype.initialize = function (actionContentNode) {
        _super.prototype.initialize.apply(this, actionContentNode);

        if (actionContentNode) {
            this.time = actionContentNode.attr('time');
            this.title = actionContentNode.attr('title');
            this.desc = actionContentNode.attr('desc') ? actionContentNode.attr('desc') == 'true' : true;
            this.showProgress = actionContentNode.attr('showprogress') ? actionContentNode.attr('showprogress') == 'true' : true;
        }
    };

    WaitAction.prototype.onExecuting = function (callback) {
        var that = this;
        QtiMedia.wait(that.actionId, that.title, that.time, that.desc, this.showProgress, that.userData, function () { //等待开始
        }, function (leftTime) { //时间剩余
        }, function () { //等待结束
            console.log(' WaitAction.prototype.onExecuting // end.');
            _super.prototype.onExecuting(callback);
        })
    };

    WaitAction.prototype.stopExecuting = function (callback) {
        var that = this;
        QtiMedia.stopWait(that.actionId, function () {
            console.log(' WaitAction.prototype.stopExecuting // stopWait stopped');
            _super.prototype.stopExecuting.apply(that, [callback]);
        });
    };

    WaitAction.prototype.pause = function (callback) {
        var that = this;
        QtiMedia.pauseWait(that.actionId, function (data) {
            console.log('WaitAction.prototype.pause');
            _super.prototype.pause.apply(that, [callback]);
        });
    };

    WaitAction.prototype.continue = function (callback) {
        var that = this;
        QtiMedia.continueWait(that.actionId, function (data) {
            console.log('WaitAction.prototype.continue');
            _super.prototype.continue.apply(that, [callback]);
        });
    };

    return WaitAction;
})(AbstractAction);


var DisplayAction = (function (_super) {

    extendClass(DisplayAction, _super);

    function DisplayAction(segement, beginEvent, endEvent) {
        _super.apply(this, arguments);
        this.actionType = EnumActionType.DisplayAction;
        this.actionLevel = EnumActionLevel.UserDefine;
        this.actionContent = null;
    };

    DisplayAction.prototype.initialize = function (actionContentNode) {
        this.actionContent = actionContentNode;
    };

    DisplayAction.prototype.onExecuting = function (callback) {
        var displayIndentifier = this.actionContent.attr("domIndentifier") || this.hostSegement.identifier;
        var $parentDiv = document.getElementById(displayIndentifier).getElementsByClassName(this.actionContent.attr("view"));
        if (!$parentDiv || $parentDiv.length ==0)
            $parentDiv = document.getElementById(displayIndentifier).getElementsByClassName("body");

        if ($parentDiv) {
            var segement = this.hostSegement;
            var displayBody = _.template(this.actionContent.html().trimCData())({
                segement: segement
            });

            if (!this.actionContent.attr("display") || this.actionContent.attr("display") == "replace")
                $($parentDiv).html(displayBody);
            else if (this.actionContent.attr("display") == "append")
                $(displayBody).appendTo($parentDiv);
        }

        _super.prototype.onExecuting(callback);
    };

    return DisplayAction;

})(AbstractAction);



var PlayvideoAction = (function (_super) {

    extendClass(PlayvideoAction, _super);

    function PlayvideoAction(segement, beginEvent, endEvent) {
        _super.apply(this, arguments);
        this.actionType = EnumActionType.PlayvideoAction;
        this.actionLevel = EnumActionLevel.UserDefine;
    };

    PlayvideoAction.prototype.initialize = function (actionContentNode) {
        _super.prototype.initialize.apply(this, actionContentNode);

        if (actionContentNode) {
            this.video = actionContentNode.attr('file');
            this.title = actionContentNode.attr('title');
            this.nodeId = actionContentNode.attr('view');
            this.volume = actionContentNode.attr('volume');
            this.showCountDown = actionContentNode.attr('showCountDown');
            this.showDisplay = actionContentNode.attr("showDisplay");
        }
    };

    PlayvideoAction.prototype.onExecuting = function (callback) {
        QtiMedia.playVideo(this.nodeId, this.title, this.hostSegement.dataContent(this.video, true), this.volume, this.showDisplay, this.showCountDown, function () {

        }, function () {
            _super.prototype.onExecuting(callback)
        });
    };

    return PlayvideoAction;

})(AbstractAction);

// segementDisplay显示
var SegementDisplayAction = (function (_super) {

    extendClass(SegementDisplayAction, _super);

    function SegementDisplayAction(segement, beginEvent, endEvent) {
        _super.apply(this, arguments);
        this.actionType = EnumActionType.SegementDisplayAction;
        this.actionLevel = EnumActionLevel.UserDefine;
    }

    SegementDisplayAction.prototype.onExecuting = function (callback) {
        this.hostSegement.showManual();
        _super.prototype.onExecuting(callback);
    };

    return SegementDisplayAction;

})(AbstractAction);

//小手指向
var PointCurrentQuestionAction = (function (_super) {

    extendClass(PointCurrentQuestionAction, _super);

    function PointCurrentQuestionAction(segement, beginEvent, endEvent) {
        _super.apply(this, arguments);
        this.actionType = EnumActionType.PointCurrentQuestionAction;
        this.actionLevel = EnumActionLevel.UserDefine;
    }
    PointCurrentQuestionAction.prototype.initialize = function (actionContentNode) {
        _super.prototype.initialize.apply(this, actionContentNode);

        if (actionContentNode) {
            this.pointIndex = actionContentNode.attr('index');
            this.pointType = actionContentNode.attr('pointType');
            this.parentIdentifier = actionContentNode.attr('identifier');
        }
    };
    PointCurrentQuestionAction.prototype.onExecuting = function (callback) {
        var questions;
        var $questions = $(".questionInteractions");
        var pointIndex = parseInt(this.pointIndex);
        var currentPoint = 0;
        if (this.pointType == "question") {
            questions = $questions.children();
            var questionRandoms = [];
            for(var i=0; i<QTIEngine.allItemRefSegments.length;i++){
               if(QTIEngine.allItemRefSegments[i].identifier == this.parentIdentifier){
                questionRandoms=QTIEngine.allItemRefSegments[i].randomInfo.items(this.parentIdentifier, []);
                if(questionRandoms.indexOf(pointIndex)==-1 && QTIEngine.allItemRefSegments[i].shuffle){
                    currentPoint = 0;
                }else if(questionRandoms.indexOf(pointIndex)!=-1){
                    currentPoint=questionRandoms.indexOf(pointIndex);
                }else{
                    currentPoint=pointIndex;
                }
                break;
               }
            }
        } else if (this.pointType == "item") {
            questions = $(".assessmentItemRef").find($questions).children();
            var itemRandoms = [];
            var itemindex=0;
            for(var i=0; i<QTIEngine.allSectionSegments.length;i++){
               if(QTIEngine.allSectionSegments[i].identifier == this.parentIdentifier){
                itemRandoms=QTIEngine.allSectionSegments[i].randomInfo.items(this.parentIdentifier, []);
                if(itemRandoms.indexOf(pointIndex)==-1 && QTIEngine.allSectionSegments[i].shuffle){
                    itemindex = 0;
                }else if(itemRandoms.indexOf(pointIndex)!=-1){
                    itemindex=itemRandoms.indexOf(pointIndex);
                }else{
                    itemindex=pointIndex;
                }
                break;
               }
            }
            if($(".assessmentItemRef").length >= itemindex && itemindex>0){
                for(var i=0; i<$(".assessmentItemRef").length; i++){
                    if(i>=itemindex){
                        break;
                    }
                    var itemRef = $(".assessmentItemRef")[i];
                    currentPoint+=$(itemRef).children().length;
                }
            }else{
                currentPoint = 0;
            }
        }
        $.each(questions, function (questionindex, question) {
            if (questionindex == currentPoint) {
                $(question).addClass("active");
                // $(question)[0].scrollIntoView(true);
            } else {
                $(question).removeClass("active");
            }
        });

        _super.prototype.onExecuting(callback);
    };

    return PointCurrentQuestionAction;

})(AbstractAction);

/*
* 检查答案
*/
var ReviewAnswerAction = (function (_super) {
    extendClass(ReviewAnswerAction, _super);
    function ReviewAnswerAction(segement, beginEvent, endEvent) {
        _super.apply(this, arguments);
        this.actionType = EnumActionType.ReviewAnswerAction;
        this.actionLevel = EnumActionLevel.UserDefine;
        this.actionContent = null;
    };

    ReviewAnswerAction.prototype.initialize = function (actionContentNode) {
        this.actionContent = actionContentNode;
    };

    ReviewAnswerAction.prototype.onExecuting = function (callback) {
        //回显试题内容
        var testpartArr = this.actionContent.attr("checkTestPart").split(",");
        for(var i=0; i<QTIEngine.allTestpartSegments.length; i++){
            var testpart=QTIEngine.allTestpartSegments[i];
            if(testpart.identifier && testpartArr.indexOf(testpart.identifier)!=-1){
                testpart.onShown();
                for(var j=0; j<testpart.children.length; j++){
                    var section=testpart.children[j];
                    section.onShown();
                    for(var k=0; k<section.children.length; k++){
                        var itemRef = section.children[k];
                        itemRef.onShown();
                    }
                }
            }
        }
        //回显客观题作答信息
        this.loadListenAnswer();
        _super.prototype.onExecuting(callback);
    };

    ReviewAnswerAction.prototype.loadListenAnswer =function(){
        // $.each(QTIEngine.allPageSegments, function(pageindex, pageSagment){
        //     $.each(pageSagment.children, function(itemindex, itemRef){
        //         pageSagment.setAnswers(itemRef);
        //     });
        // });

        var responseList=document.getElementsByClassName("responseDeclaration")[0].children;
        $.each(responseList, function(index, response){
            var identifyId= $(response).attr('name');
            var checkVal = QTIEngine.getAllAnswers().items(identifyId,{}).value;
            $(response).val(checkVal);
            $inputRadio = $('input[type="radio"][name="'+identifyId+'"][index="'+checkVal+'"]');
            $inputRadio.parent().parent().parent().click();
        });
    }

    return ReviewAnswerAction;

})(AbstractAction);

/*
* 保存检查界面答案
*/
var SaveReviewAnswerAction = (function (_super) {
    extendClass(SaveReviewAnswerAction, _super);
    function SaveReviewAnswerAction(segement, beginEvent, endEvent) {
        _super.apply(this, arguments);
        this.actionType = EnumActionType.ReviewAnswerAction;
        this.actionLevel = EnumActionLevel.UserDefine;
        this.actionContent = null;
    };

    SaveReviewAnswerAction.prototype.initialize = function (actionContentNode) {
        this.actionContent = actionContentNode;
    };

    SaveReviewAnswerAction.prototype.onExecuting = function (callback) {
        var testpartArr = this.actionContent.attr("checkTestPart").split(",");
        for(var i=0; i<QTIEngine.allTestpartSegments.length; i++){
            var testpart=QTIEngine.allTestpartSegments[i];
            if(testpart.identifier && testpartArr.indexOf(testpart.identifier)!=-1){
                for(var j=0; j<testpart.children.length; j++){
                    var section=testpart.children[j];
                    for(var k=0; k<section.children.length; k++){
                        var itemRef = section.children[k];
                        itemRef.saveAnswerlist();
                    }
                }
            }
        }
        _super.prototype.onExecuting(callback);
    };
    return SaveReviewAnswerAction;

})(AbstractAction);