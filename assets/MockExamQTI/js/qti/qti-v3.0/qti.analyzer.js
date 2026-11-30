/**
 *解析标签答案基类,提供默认的解析方法
 */
var DomResult = (function() {
    function DomResult() {}
    DomResult.prototype.getResult = function($node) {
        return $node.val();
    };
    DomResult.prototype.setResult = function($node, answer) {
        if (answer && answer != '')
            $node.val(answer);
    };
    DomResult.prototype.getRandomInfo = function($node) {
        var randomInfo = [];
        $node.each(function() {
            $(this).attr("index") && randomInfo.push(parseInt($(this).attr("index")));
        });
        return randomInfo;
    }
    return DomResult;
})();

/**
 *解析radioButton答案选项值
 */
var InputRadioResult = (function (_super) {
    extendClass(InputRadioResult, _super);
    function InputRadioResult() {
        _super.apply(this, arguments);
    }
    InputRadioResult.prototype.getResult = function ($node,tagType,attrName) {
        return $('input[type="radio"][name="'+attrName+'"]:checked').val();
    };

    InputRadioResult.prototype.setResult = function ($node, answer) {
        $node.each(function () {
            if ($(this).val() == answer) {
                $(this).prop('checked', true);
            }
        });
    };

    return InputRadioResult;
})(DomResult);

/**
 *解析checkBox答案选项值
 */
var InputCheckboxResult = (function (_super) {
    extendClass(InputCheckboxResult, _super);
    function InputCheckboxResult() {
        _super.apply(this, arguments);
    }
    InputCheckboxResult.prototype.getResult = function ($node,tagType,attrName) {
        var val = [];
        $node.each(function () {
            var isChecked = $(this).prop('checked');
            if (isChecked) {
                val.push($(this).val());
                return true;
            }
            return true;
        });
        return val.join(',');
    };

    InputCheckboxResult.prototype.setResult = function ($node, answer) {

        if(answer&&answer.split){
            var answerArray = answer.split(',');
            $node.each(function () {

                for (var i = 0, len = answerArray.length; i < len; i++) {
                    if ($(this).val() == answerArray[i]) {
                        $(this).prop('checked', true);
                    }
                }
            });
        }
    };

    return InputCheckboxResult;
})(DomResult);

/**
 *解析input答案选项值
 */
var InputTextResult = (function (_super) {
    extendClass(InputTextResult, _super);
    function InputTextResult() {
        _super.apply(this, arguments);
    }
    InputTextResult.prototype.getResult = function ($node,tagType,attrName) {
        // 填空题型格式化特殊符号
        var fommatVal = $node.val().replace(/&/g,'&amp;').replace(/</g,'&lt;').replace(/>/g,'&gt;').replace(/"/g,'&quot;').replace(/'/g,'&apos;')
        return fommatVal;
    };

    InputTextResult.prototype.setResult = function ($node, answer) {
        if($node)
            $node.val(answer);
    };

    return InputTextResult;
})(DomResult);

/**
 *答案统一解析类库
 */
var AnswerAnalyzerHelper = (function (DomResult) {

    function AnswerAnalyzerHelper() {
        this.analyzers = new Hashtable();
        this.analyzers.add('input_radio', new InputRadioResult());
        this.analyzers.add('input_checkbox', new InputCheckboxResult());
        this.analyzers.add('input_text', new InputTextResult());
        this.defaultAnalyzer = new DomResult();
    }

    AnswerAnalyzerHelper.prototype.setAnswers = function (nameAnswerMaps) {
        for (var i = 0, len = nameAnswerMaps.keys().length; i < len; i++) {
            var key = nameAnswerMaps.keys()[i];
            var answer = nameAnswerMaps.items(key);
            this.__setOneAnswer(key, answer);
        }
    };

    AnswerAnalyzerHelper.prototype.__setOneAnswer = function (domName, answer) {
        var $node = $(document).find('[name="' + domName + '"]');
        if ($node.length > 0) {
            var tagName = $node[0].tagName;
            var type = $node.attr('type');
            type = type ? type : '';
            var key = tagName + "_" + type;
            key = key.toLowerCase();

            var value;
            if (this.analyzers.contains(key)) {
                this.analyzers.items(key).setResult($node, answer);
            } else {
                this.defaultAnalyzer.setResult($node, answer);
            }
        }
    };

    /**
     *解析乱序信息
     */
    AnswerAnalyzerHelper.prototype.analyzeRandomInfo = function(domNames) {
        var results = new Hashtable();
        for (var i = 0, len = domNames.length; i < len; i++) {
            results.add(domNames[i], this.__analyzeRandomInfo(domNames[i]));
        }
        return results;
    };

    AnswerAnalyzerHelper.prototype.__analyzeRandomInfo = function(domName) {
        var $node = $(document).find('[name="' + domName + '"]');
        if ($node.length > 0) {
            var tagName = $node[0].tagName;
            var type = $node.attr('type');
            type = type ? type : '';
            var key = tagName + "_" + type;
            key = key.toLowerCase();

            var value;
            if (this.analyzers.contains(key))
                value = this.analyzers.items(key).getRandomInfo($node);
            else
                value = this.defaultAnalyzer.getRandomInfo($node);
            return value;
        } else {
            return [];
        }
    };

    /**
     *解析答案
     */
    AnswerAnalyzerHelper.prototype.analyze = function (domNames) {
        var results = new Hashtable();
        for (var i = 0, len = domNames.length; i < len; i++) {
            var r = this.__analyzeOne(domNames[i]);
            if (r) {
                results.add(r.key, r.value);
            }
        }
        return results;
    };

    AnswerAnalyzerHelper.prototype.__analyzeOne = function (domName) {
        var $node = $(document).find('[name="' + domName + '"]');
        if ($node.length > 0) {
            var tagName = $node[0].tagName;
            var type = $node.attr('type');
            type = type ? type : '';
            var key = tagName + "_" + type;
            key = key.toLowerCase();

            var value;
            if (this.analyzers.contains(key))
                value = this.analyzers.items(key).getResult($node, tagName, domName);
            else
                value = this.defaultAnalyzer.getResult($node);
            return {
                key: domName,
                value: {
                    title: QTIEngine.currentItemRef.parent.parent.segementType == "TestPart"?QTIEngine.currentItemRef.parent.parent.title : "",
                    type: $node.attr('restype'),
                    serialNum: $node.attr('serialNum') || "",
                    category: $node.attr('category') || "",
                    value: value || ""
                }
            }
        } else {
            return null;
        }
    };

    return new AnswerAnalyzerHelper();

})(DomResult);