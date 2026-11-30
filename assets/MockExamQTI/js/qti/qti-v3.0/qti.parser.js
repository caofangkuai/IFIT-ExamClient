/**
 * 解析题型基类,提供默认实现
 */

//配置
var Config = {
    choice: true,
    choiceOptions: ['A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K'],
    autoScroll: true,
    orderingItem: false
};

var AbstractHtmlParser = (function ($) {

    function AbstractHtmlParser() {}

    AbstractHtmlParser.prototype.parse = function (ownerId, jqXmlNode) {
        return this.getHtml(jqXmlNode);
    };

    AbstractHtmlParser.prototype.getHtml = function (jqXmlNode) {
        var cloneNode = jqXmlNode.clone();
        var $hide = $('#qti_xml_to_html');
        if ($hide.length == 0) {
            $hide = $('<div id="qti_xml_to_html"></div>').appendTo($('body'));
        }
        var $children = cloneNode.appendTo($hide.html(''));
        return $hide.html();
    };

    AbstractHtmlParser.prototype.getInnerHtml = function (jqXmlNode) {
        var $children = jqXmlNode.children();
        if ($children && $children.length > 0) {
            return this.getHtml($children);
        }
        return this.getHtml(jqXmlNode);
    };

    return AbstractHtmlParser;

})(jQuery);

/**
 * RubricBlock标签解析类
 */
var RubricBlockHtmlParser = (function (_super) {

    extendClass(RubricBlockHtmlParser, _super);

    function RubricBlockHtmlParser() {
        _super.apply(this, arguments);
    }

    RubricBlockHtmlParser.prototype.getHtml = function (jqXmlNode, segement) {
        return _.template(jqXmlNode.html().trimCData())({
            segement: segement
        });
    }

    RubricBlockHtmlParser.prototype.parse = function (ownerId, jqXmlNode, segement) {
        var $rubricBlock = jqXmlNode.clone();
        if ($rubricBlock.attr("view"))
            return '<div class="' + $rubricBlock.attr("view") + '">' + this.getHtml($rubricBlock, segement) + '</div>';
        else
            return this.getHtml($rubricBlock, segement);
    };

    return RubricBlockHtmlParser;

})(AbstractHtmlParser);


/**
 * UT选择题
 */
var UTChoiceHtmlParser = (function (_super) {

    extendClass(UTChoiceHtmlParser, _super);

    function UTChoiceHtmlParser() {
        _super.apply(this, arguments);
    }

    UTChoiceHtmlParser.prototype.parse = function (ownerId, mbXmlNode, xtXmlNode, segement) {
        var htmlArray = [];
        var optionTitle = mbXmlNode.attr('optionTitle') === "true" ? true : false;
        var responeseNode = mbXmlNode.children('responseDeclaration');
        var identifier = responeseNode.attr('identifier');
        var found = xtXmlNode.children("data[name='questionText']");
        var questionChoice = xtXmlNode.children("data[name='questionChoice']");
        // 兼容两种UT的试题格式
        var choiceNodeArr = questionChoice.length == 0 ? xtXmlNode.children('choice') : questionChoice.children('choice');
        var choiceType = questionChoice.attr("choiceType");
        var arrayType = questionChoice.attr("arrayType"); //横排：0，竖排：1，一排两列：2

        htmlArray.push('<div class="simpleChoice questionInteractions question-type type-choice">');

        var addClassul = " ";
        var divpicTextclass = " ";
        var ulpicTextClass = " ";
        var displayfLex = "";
        var columnWidth="style='width:"+ 99/choiceNodeArr.length +"%'";
        if(arrayType == 2){
            columnWidth="style='width:"+ 99/2 +"%'";
        }
        if (choiceType == "picture") {
            //divpicTextclass = "title-img title-option-line";
            if(arrayType == 2 || arrayType == 1 ){
                ulpicTextClass = "choice-option-img";
            }else{
                ulpicTextClass = " ";
            }
        } else if (choiceType == "text") {
            ulpicTextClass = "choice-option-text";
            divpicTextclass = " ";
        } else {};

        if (arrayType == 1 && choiceType == "picture") {
            divpicTextclass = " ";
            addClassul = "flex-column"
            columnWidth="";
        } else if (arrayType == 0 && choiceType == "picture") {
            divpicTextclass = " ";
            addClassul = " flex-row-reverse"
        } else if (arrayType == 1 && choiceType == "text") {
            addClassul = "flex-column"
            columnWidth="";
        }

        if (found.length > 0) {
            displayfLex = " ";
        } else {
            displayfLex = "title-short";
        }

        htmlArray.push('<div id="'+$(responeseNode).attr('identifier')+'" class=" ' + $(responeseNode).attr('identifier') + displayfLex + '  type-choice-item  ' + divpicTextclass + ' ">');
        if (found.length > 0) { //选项题干
            htmlArray.push('<h3 class="choice-item-title" >', '<span class="questionNo">'+segement.sequenceNo()+'.</span>');
            htmlArray.push(found.html().trimCData());
            
        }else{
            htmlArray.push('<h3 class="choice-item-title left" >',  '<span class="questionNo">'+segement.sequenceNo()+'.</span>');
        }
        htmlArray.push('</h3>');

        var randomIndexArr = [];
        var shuffle = mbXmlNode.attr('shuffle') == 'true' ? true : false;
        var randomIndexArr = segement.getRandomInfo(identifier) || serialArray(choiceNodeArr.length, shuffle);

        var classul = String.format('<ul class="' + ulpicTextClass + ' choice-item-option  ' + addClassul + ' ">');
        htmlArray.push(classul);
        for (var index = 0; index < choiceNodeArr.length; index++) {
            var choice = $(choiceNodeArr[randomIndexArr[index]]);
            var strChoice = String.format('<li onclick="CheckAnswer(\'{0}\',this)" {1}>', $(responeseNode).attr('identifier'), columnWidth);
            htmlArray.push(strChoice);
            htmlArray.push('<span><i>');
            if (optionTitle && Config.choiceOptions)
                htmlArray.push(Config.choiceOptions[index]);
            var category;
            if (responeseNode.attr('category')) {
                category = responeseNode.attr('category');
            }
            htmlArray.push('. <input type="radio" class="radio_type" name="', identifier,
                '" index=', randomIndexArr[index],
                ' serialNum="', responeseNode.attr('serialNum'),
                '" restype="', responeseNode.attr('type'),
                '" category="', category,
                '" value="', randomIndexArr[index], '" /></i></span>');

            if (choiceType == "picture") {
                //获取图片路径
                var imgPath = QTIResource.getResourcePath(ownerId + "\\" + choice.html().trimCData());
                htmlArray.push('<div class="choice-item-img"><img src="' + imgPath + '" align="absmiddle" style="width:140px;height:120px;"/></div></li>');
            } else {
                htmlArray.push('<div class="choice-item-text">', choice.html().trimCData(), "</div>");
            }
        }
        htmlArray.push('</div>');
        htmlArray.push('</div>');
        return htmlArray.join('');
    }

    return UTChoiceHtmlParser;
})(AbstractHtmlParser);

/**
 * 选项口语题
 */
var OralChoiceHtmlParser = (function (_super) {
    extendClass(OralChoiceHtmlParser, _super);

    function OralChoiceHtmlParser() {
        _super.apply(this, arguments);
    }
    OralChoiceHtmlParser.prototype.parse = function (ownerId, mbXmlNode, xtXmlNode, segement) {
        var htmlArray = [];
        var optionTitle = mbXmlNode.attr('optionTitle') === "true" ? true : false;
        var responeseNode = mbXmlNode.children('responseDeclaration');
        var identifier = responeseNode.attr('identifier');
        var found = xtXmlNode.children("data[name='questionText']");
        var questionChoice = xtXmlNode.children("data[name='questionChoice']");
        // 兼容两种UT的试题格式
        var choiceNodeArr = questionChoice.length == 0 ? xtXmlNode.children('choice') : questionChoice.children('choice');
        var choiceType = questionChoice.attr("choiceType");
        var arrayType = questionChoice.attr("arrayType"); //横排：0，竖排：1，一排两列：2

        htmlArray.push('<div class="simpleChoice questionInteractions question-type type-choice">');

        var addClassul = " ";
        var divpicTextclass = " ";
        var ulpicTextClass = " ";
        var columnWidth="style='width:"+ 99/choiceNodeArr.length +"%'";
        if(arrayType == 2){
            columnWidth="style='width:"+ 99/2 +"%'";
        }
        if (choiceType == "picture") {
            //divpicTextclass = "title-img title-option-line";
            ulpicTextClass = " ";
        } else if (choiceType == "text") {
            ulpicTextClass = "choice-option-text";
            divpicTextclass = " ";
        } else {};

        if (arrayType == 1 && choiceType == "picture") {
            divpicTextclass = " ";
            ulpicTextClass = "choice-option-img";
            addClassul = "flex-column"
            columnWidth="";
        } else if (arrayType == 0 && choiceType == "picture") {
            divpicTextclass = " ";
            addClassul = " flex-row-reverse"
        } else if (arrayType == 1 && choiceType == "text") {
            addClassul = "flex-column"
            columnWidth="";
        }

        htmlArray.push('<div id="'+$(responeseNode).attr('identifier')+'" class=" ' + $(responeseNode).attr('identifier') + '  type-choice-item  ' + divpicTextclass + ' ">');
        if (found.length > 0) { //选项题干
            htmlArray.push('<h3 class="choice-item-title" >', segement.sequenceNo(), '.');
            htmlArray.push(found.html().trimCData());
            
        }else{
            htmlArray.push('<h3 class="choice-item-title left" >', segement.sequenceNo(), '.');
        }
        htmlArray.push('</h3>');

        var randomIndexArr = [];
        var shuffle = mbXmlNode.attr('shuffle') == 'true' ? true : false;
        var randomIndexArr = segement.getRandomInfo(identifier) || serialArray(choiceNodeArr.length, shuffle);

        var classul = String.format('<ul class="' + ulpicTextClass + ' choice-item-option  ' + addClassul + ' ">');
        htmlArray.push(classul);
        for (var index = 0; index < choiceNodeArr.length; index++) {
            var choice = $(choiceNodeArr[randomIndexArr[index]]);
            var strChoice = String.format('<li onmouseover="addClass(\'{0}\',this)"  onclick="(\'{0}\',this)" {1}>', $(responeseNode).attr('identifier'), columnWidth);
            htmlArray.push(strChoice);
            htmlArray.push('<span>');
            if (optionTitle && Config.choiceOptions) {
                htmlArray.push(Config.choiceOptions[index]);
                htmlArray.push('.</span>');
            }else {
                htmlArray.push('</span>');
            }

            var category;
            if (responeseNode.attr('category')) {
                category = responeseNode.attr('category');
            }

            if (choiceType == "picture") {
                //获取图片路径
                var imgPath = QTIResource.getResourcePath(ownerId + "\\" + choice.html().trimCData());
                htmlArray.push('<div class="choice-item-img choiceOral"><img src="' + imgPath + '" align="absmiddle" style="width:80px;height:68px;"/></div></li>');
            } else {
                htmlArray.push('<div class="choice-item-text">', choice.html().trimCData(), "</div>");
            }
        }
        htmlArray.push('</div>');
        htmlArray.push('</div>');
        return htmlArray.join('');
    }
    return OralChoiceHtmlParser;

})(AbstractHtmlParser);


/**
 * 模考选择题
 */
var MKChoiceHtmlParser = (function (_super) {
    extendClass(MKChoiceHtmlParser, _super);

    function MKChoiceHtmlParser() {
        _super.apply(this, arguments);
    }

    MKChoiceHtmlParser.prototype.parse = function (ownerId, mbXmlNode, xtXmlNode, segement) {
        var htmlArray = [];
        var optionTitle = mbXmlNode.attr('optionTitle') === "true" ? true : false;
        var responeseNode = mbXmlNode.children('responseDeclaration');
        var identifier = responeseNode.attr('identifier');
        var found = xtXmlNode.children("data[name='questionText']");
        var questionChoice = xtXmlNode.children("data[name='questionChoice']");

        var choiceNodeArr = xtXmlNode.children('choice')
        var choiceType;
        htmlArray.push('<div class="simpleChoice questionInteractions question-type type-choice">');

        htmlArray.push('<div id="'+$(responeseNode).attr('identifier')+'" class=" ' + $(responeseNode).attr('identifier') + ' type-choice-item ">');
        htmlArray.push('<h3 class="choice-item-title" >', segement.sequenceNo(), '.');
        if (found.length > 0) { //选项题干
            htmlArray.push(found.html().trimCData());
        }
        htmlArray.push('</h3>');
        var randomIndexArr = [];
        var shuffle = mbXmlNode.attr('shuffle') == 'true' ? true : false;
        var randomIndexArr = segement.getRandomInfo(identifier) || serialArray(choiceNodeArr.length, shuffle);
        var classul = String.format('<ul class=" choice-option-text choice-item-option flex-column ">');
        htmlArray.push(classul);
        for (var index = 0; index < choiceNodeArr.length; index++) {
            var choice = $(choiceNodeArr[randomIndexArr[index]]);
            choiceType = choice.attr("type");
            var strChoice = String.format('<li  onclick="CheckAnswer(\'{0}\',this)">', $(responeseNode).attr('identifier'));
            htmlArray.push(strChoice);
            htmlArray.push('<span><i>');
            if (optionTitle && Config.choiceOptions)
                htmlArray.push(Config.choiceOptions[index]);
            var category;
            if (responeseNode.attr('category')) {
                category = responeseNode.attr('category');
            }
            htmlArray.push('. <input type="radio" class="radio_type" name="', identifier,
                '" index=', randomIndexArr[index],
                ' serialNum="', responeseNode.attr('serialNum'),
                '" restype="', responeseNode.attr('type'),
                '" category="', category,
                '" value="', randomIndexArr[index], '" /></i></span>');

            if (choiceType == "pic") {
                //获取图片路径
                var imgPath = QTIResource.getResourcePath(ownerId + "\\" + choice.html().trimCData());
                htmlArray.push('<div class="choice-item-img"><img src="' + imgPath + '" align="absmiddle" /></div></li>');
            } else {
                htmlArray.push('<div class="choice-item-text">', choice.html().trimCData(), "</div>");
            }
        }
        htmlArray.push('</div>');
        htmlArray.push('</div>');
        return htmlArray.join('');

    }
    return MKChoiceHtmlParser;

})(AbstractHtmlParser);

/**
 * 听后填空
 */
var UTFillBlankParser = (function (_super) {

    extendClass(UTFillBlankParser, _super);

    function UTFillBlankParser() {
        _super.apply(this, arguments);
    }


    UTFillBlankParser.prototype.parse = function (ownerId, mbXmlNode, xtXmlNode, segement) {
        // var cloneNode = mbXmlNode;
        var htmlArray = [];
        var ulHtml = "<ul class='retell-list'>";
        htmlArray.push(ulHtml);
        mbXmlNode.children().each(function () {
            if (this.tagName == "responseDeclaration") {
                var fillBlankHtml = [' <li style="float: left;margin-bottom: 18px;"><label>', segement.sequenceNo(), '.&nbsp;</label><input style="font-size: 16px;width:170px;border-top: none;border-left: none;border-right: none;border-bottom: 1px solid #ccc;"  type="text" name="', $(this).attr("identifier"),
                    '" index=0 serialNum="', $(this).attr('serialNum'),
                    '"restype="', $(this).attr('type'),
                    '" maxlength="200" spellcheck="false" onchange="FillBlankChanged(this)" /></li>'
                ].join('');
                htmlArray.push(fillBlankHtml);
            } else {
                htmlArray.push(HtmlParserHelper.parse("", this.tagName, $(this)));
            }
        });
        htmlArray.push("</ul>");
        return htmlArray.join('');
    }
    return UTFillBlankParser;
})(AbstractHtmlParser);

/**
 * 朗读短文
 */
var UTReadChapterHtmlParser = (function (_super) {

    extendClass(UTReadChapterHtmlParser, _super);

    function UTReadChapterHtmlParser() {
        _super.apply(this, arguments);
    }

    UTReadChapterHtmlParser.prototype.parse = function (ownerId, mbXmlNode, xtXmlNode) {
        var htmlArray = [];
        return htmlArray.join('');
    }

    return UTReadChapterHtmlParser;
})(AbstractHtmlParser);

/**
 * 文本或图片
 */
var UTTextOrPictureHtmlParser = (function (_super) {

    extendClass(UTTextOrPictureHtmlParser, _super);

    function UTTextOrPictureHtmlParser() {
        _super.apply(this, arguments);
    }

    UTTextOrPictureHtmlParser.prototype.parse = function (ownerId, mbXmlNode, xtXmlNode, segement) {
        var htmlArray = [];
        var html = '';
        if(xtXmlNode.children("data[name='questionChoice']").attr('choiceType') == 'picture'){
            var img = QTIResource.getResourcePath(ownerId + "\\" + $(xtXmlNode.children("data[name='questionChoice']").children("choice")[0]).html().trimCData())
            html += '<div style="margin-top: 20px;"><img src = "' + img + '"/></div>';   
        }else{
            html += '<div style="margin-top: 20px;font-size:20px;line-height: 1.5;">' + $(xtXmlNode.children("data[name='questionChoice']").children("choice")[0]).html().trimCData() + '</div>';
        }
        html += '<p style="font-size: 20px;line-height: 40px;color:#000;">' + segement.sequenceNo() + '.</p>'
        htmlArray.push(html);
        return htmlArray.join('');
    }

    return UTTextOrPictureHtmlParser;
})(AbstractHtmlParser);

/**
 * 朗读句子及单词
 */
var UTReadSentenceHtmlParser = (function (_super) {

    extendClass(UTReadSentenceHtmlParser, _super);

    function UTReadSentenceHtmlParser() {
        _super.apply(this, arguments);
    }

    UTReadSentenceHtmlParser.prototype.parse = function (ownerId, mbXmlNode, xtXmlNode, segement) {
        var html = '<div class="simpleChoice questionInteractions question-type word-box"><div class="type-choice-item">';
        if(!!xtXmlNode.children("data[name='content']").html()){
            html += segement.sequenceNo() + '. ' + xtXmlNode.children("data[name='content']").html().trimCData() + "</div></div>";
        }else{
            html += segement.sequenceNo() + '. ' + "</div></div>";
        }
        
        var htmlArray = [];
        htmlArray.push(html)
        return htmlArray.join('');
    }

    return UTReadSentenceHtmlParser;
})(AbstractHtmlParser);

/**
 * 情景反应
 */
var UTSimpleExpressionHtmlParser = (function (_super) {
    extendClass(UTSimpleExpressionHtmlParser, _super);

    function UTSimpleExpressionHtmlParser() {
        _super.apply(this, arguments);
    }
    UTSimpleExpressionHtmlParser.prototype.parse = function (ownerId, mbXmlNode, xtXmlNode) {
        var htmlArray = [];
        return htmlArray.join('');
    }
    return UTSimpleExpressionHtmlParser;
})(AbstractHtmlParser);

/**
 * 话题表述(模考)
 */
var MkTopicHtmlParser = (function (_super) {
    extendClass(MkTopicHtmlParser, _super);

    function MkTopicHtmlParser() {
        _super.apply(this.arguments);
    }
    MkTopicHtmlParser.prototype.parse = function (ownerId, mbXmlNode, xtXmlNode) {
        var htmlArray = [];
        var contentPicture = xtXmlNode.children("data[name='contentPic']");
        var content = xtXmlNode.children("data[name='content']");
        if (contentPicture.length > 0) {
            //获取图片路径
            var imgPath = QTIResource.getResourcePath(ownerId + "\\" + contentPicture.html().trimCData());
            var contentPicHtml = "<img style='-webkit-user-select: none;cursor: default;pointer-events: none; height: 200px;' src='" + imgPath + "'/>"
            htmlArray.push(contentPicHtml);
            if (content.length > 0) {
                var contentHtml = "<div class='question-type type-topic'>" + content.html().trimCData() + "</div>";
                htmlArray.push(contentHtml);
            }
        }
        return htmlArray.join('');
    }
    return MkTopicHtmlParser;
})(AbstractHtmlParser);

/**
 *统一解析类库
 */
var HtmlParserHelper = (function ($) {

    function HtmlParserHelper() {
        this.parsers = new Hashtable();
        this.parsers.add('rubricBlock', new RubricBlockHtmlParser());
        this.parsers.add('utChoice', new UTChoiceHtmlParser());
        this.parsers.add('mkChoice', new MKChoiceHtmlParser());
        this.parsers.add('utFillBlank', new UTFillBlankParser());
        this.parsers.add('readChapter', new UTReadChapterHtmlParser());
        this.parsers.add('simple_expression', new UTSimpleExpressionHtmlParser());
        this.parsers.add('topic_expression', new MkTopicHtmlParser());
        this.parsers.add('oralChoice', new OralChoiceHtmlParser());
        this.parsers.add('textOrPecture', new UTTextOrPictureHtmlParser());
        this.parsers.add('readSentence', new UTReadSentenceHtmlParser());
        this.defaultParser = new AbstractHtmlParser();
    }

    HtmlParserHelper.prototype.parse = function (ownerId, type, jqXmlNode, segement) {
        if (this.parsers.contains(type)) {
            var parser = this.parsers.items(type);
            var html = parser.parse(null, jqXmlNode, segement);
            return html;
        }
        return '';
    };

    HtmlParserHelper.prototype.parseInteration = function (ownerId, mbXmlNode, xtXmlNode, segement) {
        if (!mbXmlNode || !xtXmlNode)
            return '';

        var tagName = mbXmlNode.attr("type");
        if (this.parsers.contains(tagName)) {
            var parser = this.parsers.items(tagName);
            var html = parser.parse(ownerId, mbXmlNode, xtXmlNode, segement);
            return html;
        }
        return '';
    };

    HtmlParserHelper.prototype.parseResponseDeclaration = function (mbXmlNode) {
        var html = ['<input type="hidden" name="', mbXmlNode.attr('identifier'), '" value=""'];
        if (mbXmlNode.attr('type')) html.push(' restype="', mbXmlNode.attr('type'), '" ');
        if (mbXmlNode.attr('category')) html.push(' category="', mbXmlNode.attr('category'), '" ');
        if (mbXmlNode.attr('serialNum')) html.push(' serialNum="', mbXmlNode.attr('serialNum'), '" ');
        html.push(' />');
        return html.join('');
    }

    return new HtmlParserHelper();

})(jQuery);