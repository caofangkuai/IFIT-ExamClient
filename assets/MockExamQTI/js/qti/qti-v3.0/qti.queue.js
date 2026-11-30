/*
 * @Author: your name 
 * @Date: 2020-07-02 14:46:34
 * @LastEditTime: 2020-07-02 14:46:51
 * @LastEditors: Please set LastEditors
 * @Description: In User Settings Edit
 * @FilePath: \QTI引擎\qti-v3.0\qti.queue.js
 */

/**
 * 动作队列
 */
var ActionQueue = (function() {

    /**
     * key:动作的guid
     * value对应的动作
     */
    function ActionQueue() {
        this.__keys = [];
        this.__values = [];
    }

    /**
     * 提取动作的索引
     * 初始化动作队列
     */
    ActionQueue.prototype.initialize = function(actionArray) {
        this.__keys.clear();
        this.__values.clear();

        for (var i = 0, len = actionArray.length; i < len; i++) {
            var value = actionArray[i];
            var key = value.actionId;
            this.__keys.push(key);
            this.__values.push(value);
        }
    };

    /**
     * 在某个动作前插入一系列动作
     */
    ActionQueue.prototype.insertBefore = function(nextActionId, actionArray) {
        var keyIndex = this.__keys.indexOf(nextActionId);
        if (keyIndex >= 0) {
            var newKeys = [];
            for (var i = 0, len = actionArray.length; i < len; i++) {
                newKeys.push(actionArray[i].actionId);
            }
            this.__keys.insertArray(keyIndex, newKeys);
            this.__values.insertArray(keyIndex, actionArray);
        } else {
            throw new Error('insertBefore::actionQueue中未找到actionid=' + nextActionId + '的元素。');
        }
    };

    /**
     * 在某个动作后插入一系列动作
     */
    ActionQueue.prototype.insertAfter = function(prevActionId, actionArray) {
        var keyIndex = this.__keys.indexOf(prevActionId);
        keyIndex = keyIndex;
        if (keyIndex >= 0) {
            var newKeys = [];
            for (var i = 0, len = actionArray.length; i < len; i++) {
                newKeys.push(actionArray[i].actionId);
            }
            this.__keys.insertArray(keyIndex + 1, newKeys);
            this.__values.insertArray(keyIndex + 1, actionArray);
        } else {
            throw new Error('insertAfter::actionQueue中未找到actionid=' + prevActionId + '的元素。');
        }
    };

    /**
     * 获取指定的action
     * @param actionId
     * @returns {*}
     */
    ActionQueue.prototype.getAction = function(actionId) {
        if (actionId) {
            var keyIndex = this.__keys.indexOf(actionId);
            if (keyIndex >= 0) {
                return this.__values[keyIndex];
            }
        }
        //throw new Error('getAction::actionQueue中未找到actionid='+actionId+'的元素。');
        return null;
    };

    /**
     * 获取动作队列中的第一个动作Action
     */
    ActionQueue.prototype.getFirstAction = function() {
        if (this.__values.length == 0) {
            //throw new Error('getFirstActionId::actionQueue中没有元素');
            return null;
        }
        return this.__values[0];
    };

    /**
     * 根据当前的动作Id,找到当前动作的下一个动作
     */
    ActionQueue.prototype.getNextAction = function(curActionId) {
        var keyIndex = this.__keys.indexOf(curActionId);
        keyIndex = keyIndex + 1;
        if (keyIndex >= 0 && keyIndex < this.__keys.length) {
            return this.__values[keyIndex];
        }

        //throw new Error('getNextActionId::actionQueue中未找到actionid='+curActionId+'的元素。');
        return null;
    };

    /**
     * 根据当前的动作Id,找到当前动作的上一个动作
     */
    ActionQueue.prototype.getPrevActionId = function(curActionId) {
        var keyIndex = this.__keys.indexOf(curActionId);
        keyIndex = keyIndex - 1;
        if (keyIndex >= 0 && keyIndex < this.__keys.length) {
            return this.__keys[keyIndex];
        }

        //throw new Error('getNextActionId::actionQueue中未找到actionid='+curActionId+'的元素。');
        return null;
    };

    /**
     * 根据小题的Item标示符找该小题相关的action
     */
    ActionQueue.prototype.getActionIdByIdentifier = function(itemIdentifier, actionType) {
        for (var i = 0, len = this.__keys.length; i < len; i++) {
            var action = this.__values[i];
            if (action.actionType == actionType && actionType == EnumActionType.Page_Start) {
                for (var j = 0, lenj = action.hostSegement.children.length; j < lenj; j++) {
                    var child = action.hostSegement.children[j];
                    if (child && child.identifier == itemIdentifier) {
                        return action.actionId;
                    }
                }
            } else if (action.actionType == actionType && (actionType == EnumActionType.AssessmentItemRef_Start || actionType == EnumActionType.AssessmentSection_Start)) {
                if (action.hostSegement.identifier == itemIdentifier) {
                    return action.actionId;
                }
            }
        }
        return null;
    };

    /**
     * 根据小题的Item标示符找该小题相关的EndAction
     */
    ActionQueue.prototype.getItemEndActionByIdentifier = function(identifier) {
        for (var i = 0, len = this.__keys.length; i < len; i++) {
            var action = this.__values[i];
            if (action.actionType == EnumActionType.AssessmentItemRef_End) {
                if (action.hostSegement.identifier == identifier) {
                    return action;
                }
            }
        }
        return null;
    };

    /**
     * 根据小题的Item标示符找该小题相关的StartAction
     */
    ActionQueue.prototype.getItemStartActionByIdentifier = function(identifier) {
        for (var i = 0, len = this.__keys.length; i < len; i++) {
            var action = this.__values[i];
            if (action.actionType == EnumActionType.AssessmentItemRef_Start) {
                if (action.hostSegement.identifier == identifier) {
                    return action;
                }
            }
        }
        return null;
    };

    /**
     * 根据page标示符找小题动作
     * identifier 是当前页的标示符
     * 返回当前页的所有小题的EndAction
     */
    ActionQueue.prototype.getActionsByPageIdentifier = function(identifier, actionType) {
        var actions = [];
        for (var i = 0, len = this.__keys.length; i < len; i++) {
            var action = this.__values[i];
            if (action.identifier == identifier && action.actionType == EnumActionType.Page_Start) {
                //首先定位到page action.actionType == EnumActionType.AssessmentItemRef_End
                for (var j = 0, lenj = action.hostSegement.children.length; j < lenj; j++) {
                    var child = action.hostSegement.children[j];
                    if (child) {
                        for (var k = 0, lenk = child.actions.length; k < lenk; k++) {
                            var action = child.actions[k];
                            if (action && action.actionType == EnumActionType.AssessmentItemRef_End && actionType == EnumActionType.AssessmentItemRef_End) {
                                actions.push(action);
                            }
                        }
                    }
                }
            }
        }
        return actions;
    };

    /**
     */
    ActionQueue.prototype.getActionFromPageStartToItemStart = function(itemIdentifier, pageIdentifier) {
        var page_start_actionId, item_start_actionId;
        for (var i = 0, len = this.__keys.length; i < len; i++) {
            var action = this.__values[i];
            if (action.hostSegement.identifier == pageIdentifier && action.actionType == EnumActionType.Page_Start) { //从page_start开始
                page_start_actionId = action.actionId;
            }
            if (action.hostSegement.identifier == itemIdentifier && action.actionType == EnumActionType.AssessmentItemRef_Start) { //item_start
                item_start_actionId = action.actionId;
            }

        }

        return { pageStartActionId: page_start_actionId, itemStartActionId: item_start_actionId };

    };

    /**
     * 获取从PageStart到PageEnd的Action。 为的是先进行Page的显示，再走流程。
     */
    ActionQueue.prototype.getActionsFromPageStartToEnd = function(pageIdentifier) {
        var page_start_actionId, page_end_actionId;
        for (var i = 0, len = this.__keys.length; i < len; i++) {
            var action = this.__values[i];
            if (action.hostSegement.identifier == pageIdentifier && action.actionType == EnumActionType.Page_Start) { //从page_start开始
                page_start_actionId = action.actionId;
            } else if (action.hostSegement.identifier == pageIdentifier && action.actionType == EnumActionType.Page_End) { //item_start
                page_end_actionId = action.actionId;
            }

        }

        return { startActionId: page_start_actionId, endActionId: page_end_actionId };

    };


    /**
     *将指定page内的displayaction前置
     * @param diplayActionId
     */
    ActionQueue.prototype.sortActionsInPage = function(pageAction) {
        var newPageActions = [];
        var newPageKeys = [];
        var pageDisplayActions = [];
        var pageDisplayKeys = [];
        var curIndex = this.__values.indexOf(pageAction);
        // page内displayaction相关前置, startAction保持相对位置
        for (var i = curIndex + 1; i < this.__values.length; i++) {
            var curAction = this.__values[i];
            if (curAction.actionType == EnumActionType.Page_Start) {
                break;
            } else if (curAction.actionLevel > EnumActionLevel.Default || curAction.actionType == EnumActionType.AssessmentItemRef_Start) {
                newPageActions.push(curAction);
                newPageKeys.push(curAction.actionId);
            } else {
                pageDisplayActions.push(curAction);
                pageDisplayKeys.push(curAction.actionId);
            }
        }

        if (newPageActions.length > 0) {
            var newActions = pageDisplayActions.concat(newPageActions);
            var newKeys = pageDisplayKeys.concat(newPageKeys);
            this.__values.splice(curIndex + 1, newKeys.length);
            this.__values.insertArray(curIndex + 1, newActions);
            this.__keys.splice(curIndex + 1, newKeys.length);
            this.__keys.insertArray(curIndex + 1, newKeys);
        }
    };

    /**
     * 动作队列清空
     */
    ActionQueue.prototype.clear = function() {
        this.__keys.clear();
        this.__values.clear();
    };

    return ActionQueue;
})();