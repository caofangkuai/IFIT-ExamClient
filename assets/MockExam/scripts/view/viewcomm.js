/// <reference path="../common/jquery-1.4.1.js" />
/// <reference path="../common/IntegrationModels.js" />
/// <reference path="../common/IntegrationComm.js" />
/// <reference path="../Integration.js" />
/*
 * @author: szsheng
 * @date: 2012/12/19
 * @description: View 公共类
 */

//View生成类
function ViewBuilder(jQueryObj) {
    this.QuestionObj = jQueryObj;
    this.QuestionObj.empty();
}

//等比拉伸图片
ViewBuilder.prototype.stretchImage = function (imgJqueryObj, maxWidth, maxHeight) {
    try {
        if (!imgJqueryObj) return;
        var imgWidth = imgJqueryObj.width();
        var imgHeight = imgJqueryObj.height();
        var scale = maxWidth / maxHeight;
        var imgScale = imgWidth / imgHeight;
        if (imgScale >= scale)
            imgJqueryObj.width(maxWidth);
        else
            imgJqueryObj.height(maxHeight);
    } catch (err) {}
};

//等比拉伸图片
ViewBuilder.prototype.stretchImage2 = function (imgJqueryObj, maxWidth, maxHeight) {
    try {
        if (!imgJqueryObj) return;

        console.log(imgJqueryObj);
        var imgWidth = imgJqueryObj.width();

        // var imgHeight = imgJqueryObj.height();
        if (imgWidth > maxWidth) {
            imgJqueryObj.width(maxWidth);
        }
        //var scale = maxWidth / maxHeight;
        // var imgScale = imgWidth / imgHeight;
        // if (imgScale >= scale)
        //     imgJqueryObj.width(maxWidth);
        // else
        //     imgJqueryObj.height(maxHeight);
    } catch (err) {}
};

//获取图片完整路径
ViewBuilder.prototype.getImageFullName = function (fileName) {
    // return $res("root:ExamineePath") + "paper\\" + $res("mb:item.id") + "\\" + fileName;
    return $res("root:Paper") ? 
        "ut://" + $res("root:Paper") + "/" + $res("mb:item.id") + "\\" + fileName :
        $res("root:ExamineePath") + "paper\\" + $res("mb:item.id") + "\\" + fileName;
};

//获取视频完整路径
ViewBuilder.prototype.getVideoFullName = function (fileName) {
    // return $res("root:ExamineePath") + "paper\\" + $res("mb:item.id") + "\\" + fileName;
    return $res("root:Paper") ? 
        "ut://" + $res("root:Paper") + "/" + $res("mb:item.id") + "\\" + fileName :
        $res("root:ExamineePath") + "paper\\" + $res("mb:item.id") + "\\" + fileName;
};

//添加含虚线的题号
ViewBuilder.prototype.Append_DashedNumber = function (number) {
    this.QuestionObj.append('<p class="dashedBottom">' + number + '.</p>');
};

//添加图片
ViewBuilder.prototype.Append_Image = function (imgFile, imgId, isHidden) {
    if (imgId) {
        if (isHidden) {
            this.QuestionObj.append('<div id="container_' + imgId + '"  style="text-align:center;visibility:hidden"><img  id="' + imgId + '" draggable="false" src="' + imgFile + '"/></div>');
        } else {
            this.QuestionObj.append('<div  style="text-align:center"><img  id="' + imgId + '" draggable="false" src="' + imgFile + '"/></div>');
        }
    } else {
        this.QuestionObj.append('<div  style="text-align:center"><img draggable="false" src="' + imgFile + '"/></div>');
    }
};

//添加视频
ViewBuilder.prototype.Append_Video = function (videoFile, maxWidth, maxHeight) {
    var arrHtml = [];
    maxWidth = maxWidth || 700;
    maxHeight = maxHeight || 400;
    arrHtml.push('<div style="text-align:center;">');
    arrHtml.push(String.format('<video id="Player" volumn="100" width="{0}px" height="{1}px" onended="UpdateVideo();" src="{2}">不能播放的视频文件</video>', maxWidth, maxHeight, videoFile));
    arrHtml.push('</div>');
    this.QuestionObj.append(arrHtml.join(''));
};

//添加文本（含html文本）
ViewBuilder.prototype.Append_Text = function (txt) {
    this.QuestionObj.append(txt);
};

//添加单词（数组形式）
ViewBuilder.prototype.Append_Words = function (arrWord) {
    var arrHtml = [];
    arrHtml.push('<div>');
    for (var i = 0; i < arrWord.length; i++) {
        arrHtml.push('<div class="singleword">');
        arrHtml.push(arrWord[i]);
        arrHtml.push('</div>');
    }
    arrHtml.push('<br style="clear:both;" />');
    arrHtml.push('</div>');
    this.QuestionObj.append(arrHtml.join(''));
};

ViewBuilder.prototype.Append_Caption = function (id) {
    return this.QuestionObj.append('<div id="' + id + '" class="caption"></div>');
};


ViewBuilder.prototype.Append_DisableCaption = function (id) {
    return this.QuestionObj.append('<div id="' + id + '" class="caption" style="color:#545454;"></div>');
};

ViewBuilder.prototype.Append_InnerHtml = function (arrHtml) {
    this.QuestionObj.append(arrHtml.join(''));
};

ViewBuilder.prototype.Append_Caption_QuestionText = function (caption, questionNumber, questionText, className) {
    className = className || "Caption_QuestionText";
    var arrHtml = [];
    arrHtml.push('<div class=' + className + '><h1 style="display:inline-block;position:absolute;"><font>' + questionNumber + '.</font></h1><h1 style="padding-left:40px;">');
    arrHtml.push(questionText + '</h1></div>');
    caption.append(arrHtml.join(''));
    //    var arrHtml = [];
    //    arrHtml.push('<h1 style="vertical-align: top;">' + questionNumber + '.');
    //    arrHtml.push(questionText + '</h1>');
    //    caption.append(arrHtml.join(''));
};

ViewBuilder.prototype.Append_Caption_QuestionTextWithoutNum = function(caption,questionText,className){
    className = className || "Caption_QuestionText";
    var arrHtml = [];
    arrHtml.push('<div class=' + className + '><h1 style="display:inline-block;position:absolute;"></h1><h1>');
    arrHtml.push(questionText + '</h1></div>');
    caption.append(arrHtml.join(''));
};

ViewBuilder.prototype.Append_Caption_QuestionText_RSP = function (caption, questionNumber, questionText, className) {
    className = className || "Caption_QuestionText_RSP";
    var arrHtml = [];
    arrHtml.push('<div class=' + className + '><h1 style="display:inline-block;position:absolute;"><font>' + questionNumber + '.</font></h1><h1 style="padding-left:30px;">');
    arrHtml.push(questionText + '</h1></div>');
    caption.append(arrHtml.join(''));
    //    var arrHtml = [];
    //    arrHtml.push('<h1 style="vertical-align: top;">' + questionNumber + '.');
    //    arrHtml.push(questionText + '</h1>');
    //    caption.append(arrHtml.join(''));
};

ViewBuilder.prototype.Append_Caption_Text = function (caption, questionNumber, questionText) {
    var arrHtml = [];
    arrHtml.push('<font>' + questionNumber + '.</font><class="Caption_QuestionText">');
    arrHtml.push(questionText);
    caption.append(arrHtml.join(''));
    //    var arrHtml = [];
    //    arrHtml.push('<h1 style="vertical-align: top;">' + questionNumber + '.');
    //    arrHtml.push(questionText + '</h1>');
    //    caption.append(arrHtml.join(''));
};

ViewBuilder.prototype.Append_Caption_OnlyQuestionText = function (caption, questionText) {
    var arrHtml = [];
    arrHtml.push('<h1 class="Caption_QuestionText">');
    arrHtml.push(questionText + '</h1>');
    caption.append(arrHtml.join(''));
};

//添加文字
ViewBuilder.prototype.Append_Caption_OnlyText = function (caption, questionText) {
    caption.append(questionText);
};

//添加图片
ViewBuilder.prototype.Append_Caption_Image = function (caption, imgFile, imgId, isHidden) {
    if (imgId) {
        if (isHidden) {
            caption.append('<div id="container_' + imgId + '" style="text-align:center;visibility:hidden"><img style="max-height: 400px;max-width: 700px" id="' + imgId + '" draggable="false" src="' + imgFile + '"/></div>');
        } else {
            caption.append('<div style="text-align:center;"><img id="' + imgId + '" draggable="false" src="' + imgFile + '"/></div>');
        }
    } else {
        caption.append('<div style="text-align:center;"><img draggable="false" src="' + imgFile + '"/></div>');
    }
};

//添加视频
ViewBuilder.prototype.Append_Caption_Video = function (caption, videoFile, maxWidth, maxHeight) {
    var arrHtml = [];
    maxWidth = maxWidth || 700;
    maxHeight = maxHeight || 400;
    arrHtml.push('<div style="text-align:center;">');
    arrHtml.push(String.format('<video id="Player" volumn="100" width="{0}px" height="{1}px" onended="UpdateVideo();" src="{2}">不能播放的视频文件</video>', maxWidth, maxHeight, videoFile));
    arrHtml.push('</div>');
    caption.append(arrHtml.join(''));
};
//添加选项
ViewBuilder.prototype.Append_Caption_QuestionChoiceMk = function (caption, questionId, choiceName, arrChoice, needRand, showABC) {
    var rndArr = [];
    var arrHtml = [];
    var _this = this;
    // debugger;
    $.each(arrChoice, function (i, choice) {
        var choiceValue = choice.choice;
        var choiceHtml = (choice.type == "pic") ? '<img src="' + _this.getImageFullName(choiceValue) + '" align="absmiddle" style="max-height:120px;max-width:180px"/>' : choiceValue;
        var strChoice = String.format('<span class="radio_btn radio_normal" style="vertical-align: middle;" onclick="CheckAnswer(\'{0}\',this);FixRadioClass(\'{1}\');" onmouseover="$(this).addClass(\'cur\')" onmouseout="$(this).removeClass(\'cur\')"><input name="{1}" type="radio" value="{2}" />{3}. {4}</span> ', questionId, choiceName, i, "#num#", choiceHtml);
        rndArr.push(strChoice);
    });
    if (needRand) {
        rndArr.random();
    }
    showABC = showABC || true;
    $.each(rndArr, function (n, item) {
        if (showABC) {
            item = item.replace(/#num#/g, String.fromCharCode(65 + n));
        }
        arrHtml.push(item);
    });
    var p = $('<p/>');
    caption.append(p);
    p.append(arrHtml.join(''));
};

//添加选项
ViewBuilder.prototype.Append_Caption_QuestionChoice = function (caption, questionId, choiceName, arrChoice, needRand, showABC, isCheckAnswer,picWidth, picHeight, arrType) {

    arrType = arrType || '0';
    var columns;
    if(arrType=='0'){
        columns = 1;
    }else{
        if(arrChoice.length==3){
            columns=3;
        }else{
            columns=2;
        }
    }
    var wid = 100/columns-5;


    picWidth = picWidth || '82px';
    picHeight = picHeight || '60px';
    var rndArr = [];
    var arrHtml = [];
    var _this = this;
    $.each(arrChoice, function (i, choice) {
        var choiceValue = choice.choice;
        var choiceHtml = (choice.type == "pic") ? '<img src="' + _this.getImageFullName(choiceValue) + '" align="absmiddle" style="width:' + picWidth + ';height:' + picHeight + ';"/>' : choiceValue;
        var clickFun = "CheckAnswer";
        var strChoice = String.format('<span class="radio_btn radio_normal" style="vertical-align: middle;width:{6}%" onclick="{5}(\'{0}\',this);FixRadioClass(\'{1}\');" onmouseover="$(this).addClass(\'cur\')" onmouseout="$(this).removeClass(\'cur\')"><input name="{1}" type="radio" value="{2}" style="margin-right: 8px"/>{3}. {4}</span> ', questionId, choiceName, i, "#num#", choiceHtml, clickFun,wid);
        rndArr.push(strChoice);
    });

    // 选项乱序
    var indexList = [];
    if ($res('mb:section').randomItem && $res('mb:section').randomItem['choice_' + questionId])
        indexList = $res('mb:section').randomItem['choice_' + questionId];

    var tempArr = [];
    // 必须两个列表数量一样才进行乱序处理
    if (indexList.length == rndArr.length) {
        for (var k = 0; k < rndArr.length; k++) {
            tempArr.push(rndArr[indexList[k]]);
        }
        rndArr = tempArr;
    }

    showABC = showABC || true;
    var randomIndexArr = [];
    $.each(rndArr, function (n, item) {
        var input = $(item).find("input[type='radio']")[0];
        randomIndexArr.push($(input).val());
        if (showABC) {
            item = item.replace(/#num#/g, String.fromCharCode(65 + n));
        }
        arrHtml.push(item);
    });
    var p = $('<p/>');
    caption.append(p);

    var htmlEle = [];
    for(var i=0;i<rndArr.length;){
        htmlEle.push('<div>');
        for(var j=0;j<columns;j++){
            htmlEle.push(arrHtml[i+j]);
        }
        htmlEle.push('</div>');
        i = i + parseInt(columns);
    }
    p.append(htmlEle.join(''));
};


ViewBuilder.prototype.Append_DisableCaption_QuestionChoice = function (caption, questionId, choiceName, arrChoice, needRand, showABC, picWidth, picHeight) {
    picWidth = picWidth || '82px';
    picHeight = picHeight || '60px';
    var rndArr = [];
    var arrHtml = [];
    var _this = this;
    $.each(arrChoice, function (i, choice) {
        var choiceValue = choice.choice;
        var choiceHtml = (choice.type == "pic") ? '<img src="' + _this.getImageFullName(choiceValue) + '" align="absmiddle" style="width:' + picWidth + ';height:' + picHeight + ';"/>' : choiceValue;
        var strChoice = String.format('<span class="radio_btn radio_normal" style="vertical-align: middle;"><input name="{1}" type="radio" disabled="true" value="{2}" />{3}. {4}</span> ', questionId, choiceName, i, "#num#", choiceHtml);
        rndArr.push(strChoice);
    });

    // 选项乱序
    var indexList = [];
    if ($res('mb:section').randomItem && $res('mb:section').randomItem['choice_' + questionId])
        indexList = $res('mb:section').randomItem['choice_' + questionId];

    var tempArr = [];
    // 必须两个列表数量一样才进行乱序处理
    if (indexList.length == rndArr.length) {
        for (var k = 0; k < rndArr.length; k++) {
            tempArr.push(rndArr[indexList[k]]);
        }
        rndArr = tempArr;
    }

    showABC = showABC || true;
    $.each(rndArr, function (n, item) {
        if (showABC) {
            item = item.replace(/#num#/g, String.fromCharCode(65 + n));
        }
        arrHtml.push(item);
    });
    var p = $('<p/>');
    caption.append(p);
    p.append(arrHtml.join(''));
};


ViewBuilder.prototype.Append_Caption_PicQuestionChoice = function (caption, questionId, choiceName, arrChoice, needRand, showABC) {
    var rndArr = [];
    var arrHtml = [];
    var _this = this;
    $.each(arrChoice, function (i, choice) {
        var choiceValue = choice.choice;
        var choiceHtml = (choice.type == "pic") ? '<img src="' + _this.getImageFullName(choiceValue) + '" align="absmiddle" style="width:80px;height:68px;"/>' : choiceValue;
        var strChoice = String.format('<span class="radio_btn radio_normal" style="vertical-align: middle;" onclick="CheckAnswer(\'{0}\',this);FixRadioClass(\'{1}\');" onmouseover="$(this).addClass(\'cur\')" onmouseout="$(this).removeClass(\'cur\')"><input name="{1}" type="radio" value="{2}" />{3}. {4}</span> ', questionId, choiceName, i, "#num#", choiceHtml);
        rndArr.push(strChoice);
    });

    // 选项乱序
    var indexList = [];
    if ($res('mb:section').randomItem && $res('mb:section').randomItem['choice_' + questionId])
        indexList = $res('mb:section').randomItem['choice_' + questionId];

    var tempArr = [];
    // 必须两个列表数量一样才进行乱序处理
    if (indexList.length == rndArr.length) {
        for (var k = 0; k < rndArr.length; k++) {
            tempArr.push(rndArr[indexList[k]]);
        }
        rndArr = tempArr;
    }

    showABC = showABC || true;
    $.each(rndArr, function (n, item) {
        if (showABC) {
            item = item.replace(/#num#/g, String.fromCharCode(65 + n));
        }
        arrHtml.push(item);
    });
    var p = $('<p/>');
    caption.append(p);
    p.append(arrHtml.join(''));
};

ViewBuilder.prototype.Append_Caption_OnlyNumber = function (caption, questionNumber, className) {
    if (className) {
        caption.append(String.format('<div class="{0}"><h1>{1}.</h1></div>', className, questionNumber));
    } else {
        caption.append('<div class="Caption_Number"><h1>' + questionNumber + '.</h1></div>');
    }
};

//只有选项和题号
ViewBuilder.prototype.Append_Caption_QuestionChoice_IncludeNum = function (caption, questionNumber, questionId, choiceName, arrChoice, needRand, showABC) {
    var rndArr = [];
    var arrHtml = [];
    var _this = this;
    //var p = $('<p/>');
    //caption.append(p);
    arrHtml.push('<h1><font>' + questionNumber + '.</font></h1>');
    $.each(arrChoice, function (i, choice) {
        var choiceValue = choice.choice;
        var choiceHtml = (choice.type == "pic") ? '<img src="' + _this.getImageFullName(choiceValue) + '" align="absmiddle" style="width:60px;height:60px;"/>' : choiceValue;
        var strChoice = String.format('<span class="radio_btn radio_normal" style="vertical-align: middle;" onclick="CheckAnswer(\'{0}\',this);FixRadioClass(\'{1}\');" onmouseover="$(this).addClass(\'cur\')" onmouseout="$(this).removeClass(\'cur\')"><input name="{1}" type="radio" value="{2}" />{3}. {4}</span> ', questionId, choiceName, i, "#num#", choiceHtml);
        rndArr.push(strChoice);
    });

    // 选项乱序
    var indexList = [];
    if ($res('mb:section').randomItem && $res('mb:section').randomItem['choice_' + questionId])
        indexList = $res('mb:section').randomItem['choice_' + questionId];

    var tempArr = [];
    // 必须两个列表数量一样才进行乱序处理
    if (indexList.length == rndArr.length) {
        for (var k = 0; k < rndArr.length; k++) {
            tempArr.push(rndArr[indexList[k]]);
        }
        rndArr = tempArr;
    }

    showABC = showABC || true;
    $.each(rndArr, function (n, item) {
        if (showABC) {
            item = item.replace(/#num#/g, String.fromCharCode(65 + n));
        }
        arrHtml.push(item);
    });
    caption.append(arrHtml.join(''));
};

//添加描述信息
ViewBuilder.prototype.Append_Caption_DiscriptionText = function (caption, descriptiontext, descriptionId) {
    var arrHtml = [];
    if (descriptionId) {
        arrHtml.push('<div id="' + descriptionId + '" class="Caption_DiscriptionText">');
        arrHtml.push('<span>' + descriptiontext + '</span>');
        arrHtml.push('</div>');
        caption.append(arrHtml.join(''));
    } else {
        var div = $('<div class="Caption_DiscriptionText"/>');
        arrHtml.push('<span>' + descriptiontext + '</span>');
        caption.append(div)
        div.append(arrHtml.join(''));
    }
};

//无ABC的选项
ViewBuilder.prototype.Append_Caption_QuestionChoice_NoIndex = function (caption, questionId, choiceName, arrChoice, needRand, showABC) {
    var rndArr = [];
    var arrHtml = [];
    var _this = this;
    $.each(arrChoice, function (i, choice) {
        var choiceValue = choice.choice;
        var choiceHtml = (choice.type == "pic") ? '<img src="' + _this.getImageFullName(choiceValue) + '" align="absmiddle" style="width:60px;height:60px;"/>' : choiceValue;
        var strChoice = String.format('<span class="radio_btn radio_normal" onclick="CheckAnswer(\'{0}\',this);FixRadioClass(\'{1}\');" onmouseover="$(this).addClass(\'cur\')" onmouseout="$(this).removeClass(\'cur\')"><input name="{1}" type="radio" value="{2}" /> {3}</span>', questionId, choiceName, i, choiceHtml);
        rndArr.push(strChoice);
    });

    // 选项乱序
    var indexList = [];
    if ($res('mb:section').randomItem && $res('mb:section').randomItem['choice_' + questionId])
        indexList = $res('mb:section').randomItem['choice_' + questionId];

    var tempArr = [];
    // 必须两个列表数量一样才进行乱序处理
    if (indexList.length == rndArr.length) {
        for (var k = 0; k < rndArr.length; k++) {
            tempArr.push(rndArr[indexList[k]]);
        }
        rndArr = tempArr;
    }

    showABC = showABC || true;
    $.each(rndArr, function (n, item) {
        if (showABC) {
            item = item.replace(/#num#/g, String.fromCharCode(65 + n));
        }
        arrHtml.push(item);
    });

    var p = $('<p/>');
    caption.append(p);
    p.append(arrHtml.join(''));
};

//无ABC的选项,选项宽度固定
ViewBuilder.prototype.Append_Caption_QuestionChoice_NoIndex_PinWidth = function (caption, questionId, choiceName, arrChoice, needRand, pinWidth, showABC) {
    var rndArr = [];
    var arrHtml = [];
    var _this = this;
    $.each(arrChoice, function (i, choice) {
        var choiceValue = choice.choice;
        var choiceHtml = (choice.type == "pic") ? '<img src="' + _this.getImageFullName(choiceValue) + '" align="absmiddle" style="width:60px;height:60px;"/>' : choiceValue;
        if (pinWidth) {
            var strChoice = String.format('<span class="radio_btn radio_normal" onclick="CheckAnswer(\'{0}\',this);FixRadioClass(\'{1}\');" onmouseover="$(this).addClass(\'cur\')" onmouseout="$(this).removeClass(\'cur\')" style="display:inline-block;width:{2}px;"><input name="{1}" type="radio" value="{3}" /> {4}</span>', questionId, choiceName, pinWidth, i, choiceHtml);
            rndArr.push(strChoice);
        } else {
            var strChoice = String.format('<span class="radio_btn radio_normal" onclick="CheckAnswer(\'{0}\',this);FixRadioClass(\'{1}\');" onmouseover="$(this).addClass(\'cur\')" onmouseout="$(this).removeClass(\'cur\')"><input name="{1}" type="radio" value="{2}" /> {3}</span>', questionId, choiceName, i, choiceHtml);
            rndArr.push(strChoice);
        }
    });

    // 选项乱序
    var indexList = [];
    if ($res('mb:section').randomItem && $res('mb:section').randomItem['choice_' + questionId])
        indexList = $res('mb:section').randomItem['choice_' + questionId];

    var tempArr = [];
    // 必须两个列表数量一样才进行乱序处理
    if (indexList.length == rndArr.length) {
        for (var k = 0; k < rndArr.length; k++) {
            tempArr.push(rndArr[indexList[k]]);
        }
        rndArr = tempArr;
    }

    showABC = showABC || true;
    $.each(rndArr, function (n, item) {
        if (showABC) {
            item = item.replace(/#num#/g, String.fromCharCode(65 + n));
        }
        arrHtml.push(item);
    });

    var p = $('<p/>');
    caption.append(p);
    p.append(arrHtml.join(''));
};

ViewBuilder.prototype.Append_Caption_ItemText = function (caption, itemText) {
    var arrHtml = [];
    var div = $('<div/>');
    arrHtml.push(String.format('<span>{0}</span>', itemText));
    caption.append(div);
    div.append(arrHtml.join(''));
};

ViewBuilder.prototype.Append_Caption_TopicContent = function (caption, topicContent, maxWidth, maxHeight) {
    if (!topicContent) {
        return;
    }
    maxWidth = maxWidth || 700;
    maxHeight = maxHeight || 400;
    var _this = this;
    var showTxt = "<div style='font-size: 22px;margin-top: 25px;'>"+topicContent.data+"</div>";
    if (topicContent.type === "pic") {
        _this.Append_Caption_Image(caption,_this.getImageFullName(topicContent.data), "picviewer", true);
        document.getElementById("picviewer").onload = function () {
            _this.stretchImage2($("#container_picviewer>img"), maxWidth, maxHeight);
            $("#container_picviewer").css("visibility", "visible");
            $("#container_picviewer").css("margin-top", "10px");
            $("#container_picviewer").css("text-align", "center");
        };
    } else if (topicContent.type === "video") {
        _this.Append_Caption_Video(caption, _this.getVideoFullName(topicContent.data), maxWidth, maxHeight);
        var player = document.getElementById("Player");
        player.play();
    } else {
        _this.Append_Caption_OnlyText(caption, showTxt);
    }
};



ViewBuilder.prototype.Append_Caption_TopicContentHasTxtAndPic = function (caption,toicContentPic ,topicContent, maxWidth, maxHeight) {
    if (!topicContent||!toicContentPic) {
        return;
    }
    maxWidth = maxWidth || 700;
    maxHeight = maxHeight || 400;
    var _this = this;
    var showTxt = "<div style='font-size: 22px;margin-top: 25px;'>"+topicContent.data+"</div>";
    _this.Append_Caption_OnlyText(caption,showTxt);
    if (toicContentPic.type === "pic") {
        _this.Append_Caption_Image(caption, _this.getImageFullName(toicContentPic.data), "picviewer", true);
        document.getElementById("picviewer").onload = function () {
            _this.stretchImage2($("#container_picviewer>img"), maxWidth, maxHeight);
            $("#container_picviewer").css("visibility", "visible");
            $("#container_picviewer").css("text-align", "center");
        };
    }
}

//添加情景内容
ViewBuilder.prototype.Append_TopicContent = function (topicContent, maxWidth, maxHeight, contentClass) {
    if (!topicContent) {
        return;
    }
    var _this = this;
    maxWidth = maxWidth || 700;
    maxHeight = maxHeight || 400;
    if (topicContent.type === "pic") {
        _this.Append_Image(_this.getImageFullName(topicContent.data), "picviewer", true);
        document.getElementById("picviewer").onload = function () {
            _this.stretchImage($("#question>div>img"), maxWidth, maxHeight);
            $("#container_picviewer").css("visibility", "visible");
        };
    } else if (topicContent.type === "video") {
        _this.Append_Video(_this.getVideoFullName(topicContent.data), maxWidth, maxHeight);
        var player = document.getElementById("Player");
        player.play();
    } else {
        var topicData = [];
        var contentArr = topicContent.data.split('<br>');
        var htmlArr = [];
        $.each(contentArr, function (index, item) {
            htmlArr.push('<div style="text-indent:30px;">' + item + '</div>');
        });
        topicData.push('<div class="' + contentClass + '">');
        topicData.push('<div>要点 ：</div>' + htmlArr.join(''));
        topicData.push('</div>');
        _this.Append_Text(topicData.join(''));
    }
};

//添加页面标识
ViewBuilder.prototype.Append_ViewPageFlag = function (flagId) {
    this.QuestionObj.append('<input id="' + flagId + '" type="hidden" />');
};

//获取view页面的HTML
ViewBuilder.prototype.toHtml = function () {
    return this.QuestionObj.html();
};

//选择项单独一行
ViewBuilder.prototype.VerticalChoice = function (matchStr) {
    if (matchStr) {
        $(matchStr).each(function (i) {
            var inHtml = this.parentNode.innerHTML;
            inHtml = inHtml.replace(/(<span[^>]*>)/ig, '<p>$1');
            inHtml = inHtml.replace(/<\/span>/ig, '</span></p>');
            this.parentNode.innerHTML = inHtml;
        });
    } else {
        $("div.caption>p").each(function (i) {
            var inHtml = this.parentNode.innerHTML;
            inHtml = inHtml.replace(/(<span[^>]*>)/ig, '<p>$1');
            inHtml = inHtml.replace(/<\/span>/ig, '</span></p>');
            this.parentNode.innerHTML = inHtml;
        });
    }
};

//一行显示不下才换行
ViewBuilder.prototype.AutoChoice = function (matchStr) {
    if (matchStr) {
        $(matchStr).each(function (i) {
            var inHtml = this.parentNode.innerHTML;
            var maxSingleLineHeight = /\<img/i.test(inHtml) ? 90 : 40;
            if (this.offsetHeight > maxSingleLineHeight) {
                inHtml = inHtml.replace(/(<span[^>]*>)/ig, '<p>$1');
                inHtml = inHtml.replace(/<\/span>/ig, '</span></p>');
                this.parentNode.innerHTML = inHtml;
            }
        });
    } else {

        $("div.caption>p").each(function (i) {
            var inHtml = this.parentNode.innerHTML;
            var maxSingleLineHeight = /\<img/i.test(inHtml) ? 90 : 40;
            if (this.offsetHeight > maxSingleLineHeight) {
                // inHtml = inHtml.replace(/(<span[^>]*>)/ig, '<p>$1');
                // inHtml = inHtml.replace(/<\/span>/ig, '</span></p>');
                // this.parentNode.innerHTML = inHtml;
                $(this).find("span.item_choice").css("display", "block");
            }
        });
    }
};

//格式化选项
ViewBuilder.prototype.FormatChoice = function (category, defaultValue, matchStr) {
    category = category || defaultValue;
    switch (category) {
        case "vertical":
            this.VerticalChoice(matchStr);
            break;
        case "auto":
            this.AutoChoice(matchStr);
            break;
    };
};
//添加题干视频
ViewBuilder.prototype.Append_SectionVideo = function (videoFile, maxWidth, maxHeight) {
    var arrHtml = [];
    maxWidth = maxWidth || 700;
    maxHeight = maxHeight || 400;
    arrHtml.push('<div style="text-align:center;padding-top: 60px;">');
    arrHtml.push(String.format('<video id="Player" volumn="100" width="{0}px" height="{1}px" onended="UpdateVideo();" src="{2}">不能播放的视频文件</video>', maxWidth, maxHeight, videoFile));
    arrHtml.push('</div>');
    this.QuestionObj.append(arrHtml.join(''));
};
