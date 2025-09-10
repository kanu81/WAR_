var platforms;
var templateId;
var templateName;
var uncommitids = "";
var questionId = "";
var questionList = "";
var surveyName = "";
var startDate = "";
var endDate = "";
var comments = "";
var newQuestionList = "";
var deleteIds = "";
var templateId = "";
var dmCheck = "N";
var platform = ":platform";
var productType = ":productType";
var model = ":model";
var displayFeaturetoken = ":displayFeature";
var parts = ":parts";
var promo = ":promo";
var displayArea = ":displayArea";
var product = ":product";
var title = ":title";
var questioncounter = 0;
var surveyId = "";
var editFlag = false;
var newQuestionFlag = 0;
var responses = 0;
var questionOrder = "";
var contentArray = "";
var createSurvyeBak = false;
var statusPublishedFlag = 0;
var preview = false;
var questionIdLovMap = "";
var selectedQuestionResponseType = "";
function createSurvey() {
	statusPublishedFlag = 0;
	$('#loaderdiv').show();
	responses = 0;
	createSurvyeBak = false;
	editFlag = false;
	showDBAndPageTitleOnTopOfReports("Surveys","Create New Survey","");
	$("#data").load("create_Survey_Step_1.html", function() {
		$('.wbDatePicker').datepickerWB({
			autoclose : true,
			format: 'mm/dd/yy'
		});
		populateTag();
		var canadaTag = new RegExp("Share Of Self"); 
		if (canadaTag.test(formatSurvey)) {
		document.getElementById('dmSurveyCheck').style.display = 'none';
		 } 
		getDetails();
		populateTemplateListDropDown(false);
		questionList="";
		contentArray = "";
		$('#templateList').multipleSelect({
			filter : true,
			single : true,
			placeholder : "Select",
			position : {
				my : 'center',
				at : 'center'

			// only include the "of" property if you want to position
			// the menu against an element other than the button.
			// multiselect automatically sets "of" unless you explictly
			// pass in a value.
			}
		});
		
		$(".ms-search").css("width", "100%");
		adjustWindowSize();
		// $('#loaderdiv').hide();
		// createDynamiceContent();

		// loadProjectTypes();
	});

}

function addQuestionToArray(newQuestion, questionArray, newCounter, type, val1,
		val2, val3, val4,order) {
	var duplicate = false;
	for ( var i = 0; i < newQuestionList.length; i++) {

		if (newQuestionList[i][0] == newQuestion) {
			duplicate = true;
			questioncounter--;
			break;
		}
	}
	if (!duplicate) {
		var newQuestionDetails = [];
		//alert(newQuestion);
		newQuestionDetails[0] = newQuestion;
		newQuestionDetails[1] = questionArray.responseType;
		newQuestionDetails[2] = questionArray.isMandatory;
		newQuestionDetails[3] = questionArray.visiblity;
		newQuestionDetails[4] = questionArray.parentQuestion;
		newQuestionDetails[5] = questionArray.parentQuestionValue;
		newQuestionDetails[6] = questionArray.placement;
		newQuestionDetails[7] = questionArray.engaged;
		newQuestionDetails[8] = questionArray.content;
		newQuestionDetails[9] = questionArray.funded;
		newQuestionDetails[10] = questionArray.trained;
		newQuestionDetails[11] = questionArray.demos;
		newQuestionDetails[12] = questionArray.items;
		newQuestionDetails[13] = questionArray.lov;
		newQuestionDetails[14] = questionArray.optionId;
		if (type == "type") {
			newQuestionDetails[15] = type;
			newQuestionDetails[16] = val1;
			newQuestionDetails[17] = val2;
			newQuestionDetails[18] = val3;
			newQuestionDetails[19] = order;
			
		} else if (type == "model") {
			newQuestionDetails[15] = type;
			newQuestionDetails[16] = val1;
			newQuestionDetails[17] = val2;
			newQuestionDetails[18] = val3;
			newQuestionDetails[19] = val4;
			newQuestionDetails[20] = order;
		} else if (type == "display") {
			newQuestionDetails[15] = type;
			newQuestionDetails[16] = val1;
			newQuestionDetails[17] = val2;
			newQuestionDetails[18] = val3;
			newQuestionDetails[19] = order;

		}
		newQuestionDetails[21] = questionArray.questionId;
		newQuestionList[newCounter] = newQuestionDetails;
	}

}

function editSurvey2() {
	editFlag = true;
	surveyName = document.getElementById('surveyName').value;
	startDate = document.getElementById('startDate').value;
	endDate = document.getElementById('endDate').value;
	comments = document.getElementById('instructions').value;
	if(convert(startDate) > convert(endDate))
	{
		jAlert('survey start date should be less than survey end date', 'Warning');
		return;
	}
	if (document.getElementById('surveyName').value == null
			|| document.getElementById('surveyName').value == "") {
		jAlert('Please enter a Survey Name', 'Warning');
		return;
	}
	if (document.getElementById('startDate').value == null
			|| document.getElementById('startDate').value == "") {
		jAlert('Please enter a Survey Start Date', 'Warning');
		return;
	}
	if (document.getElementById('endDate').value == null
			|| document.getElementById('endDate').value == "") {
		jAlert('Please enter a Survey End Date', 'Warning');
		return;
	}

	
	updateSurvey(0);
	editFlag = true;
	$("#data").load("create_Survey_Step_2.html", function() {
		$('#loaderdiv').show();
		$('.wbDatePicker').datepickerWB({
			autoclose : true,
			format: 'mm/dd/yy'
		});
		loadList();
		$.ajax({
			type : "POST",
			dataType : 'json',
			async : false,
			data : {
				"requestType" : "getSurveyQuestionDetails",
				"surveyId" : surveyId
			},
			url : "../CreateSurveyServlet",
			headers : {
				"cache-control" : "no-cache"
			},
			success : function(data, textStatus) {
				if (data.msg == "Session Expired") {
					document.location.href = "./SessionExpiredLogout.html";
				}
				questionList = data.msg.questionList;
				populateSurveyQuestionTable(questionList);
				//$('#loaderdiv').hide();
			},
			error : function(xhr, textStatus, errorThrown) {
				save = "false";
				errorMessage = "Unable to save Dashboard";
				$('#loaderdiv').hide();
				//
			}
		});
	});

}

function isValidInput(date1, date2) {
    return date2 >= getNextDate(date1);
}

function getNextDate(date) {
    // The number of milliseconds in one day
    var ONE_DAY = 1000 * 60 * 60 * 24;

    var date_ms = date.getTime();
    var nextDate_ms = date_ms + ONE_DAY;

    var nextDate = new Date(nextDate_ms);

    // Make sure to get rid of time, so that it's always at 00:00:00 hour.
    return new Date(nextDate.getYear(), nextDate.getMonth(), nextDate.getYear());
}

function convert(date1)
{
	var splitedvalues = date1.split("-");
	var month = "";
	if(splitedvalues[1]== "Jan")
		month = "01";
	else if(splitedvalues[1]== "Feb")
		month = "02";
	else if(splitedvalues[1]== "Mar")
		month = "03";
	else if(splitedvalues[1]== "Apr")
		month = "04";
	else if(splitedvalues[1]== "May")
		month = "05";
	else if(splitedvalues[1]== "Jun")
		month = "06";
	else if(splitedvalues[1]== "Jul")
		month = "07";
	else if(splitedvalues[1]== "Aug")
		month = "08";
	else if(splitedvalues[1]== "Sep")
		month = "09";
	else if(splitedvalues[1]== "Oct")
		month = "10";
	else if(splitedvalues[1]== "Nov")
		month = "11";
	else if(splitedvalues[1]== "Dec")
		month = "12";
	return splitedvalues[2]+"-"+month+"-"+splitedvalues[0];
	
}



function createSurvey2() {
	surveyName = document.getElementById('surveyName').value;
	startDate = document.getElementById('startDate').value;
	endDate = document.getElementById('endDate').value;
	comments = document.getElementById('instructions').value;
	var radios = document.getElementsByName('dm_chk');
	for (var i = 0, length = radios.length; i < length; i++) {
	    if (radios[i].checked) {
	    	dmCheck = radios[i].value ;
	        break;
	    }
	}
	uncommitids = "";
	// Declaring again as some times variable is coming as undefined
	var platform = ":platform";
	var productType = ":productType";
	var model = ":model";
	var displayFeaturetoken = ":displayFeature";
	var parts = ":parts";
	var promo = ":promo";
	var displayArea = ":displayArea";
	var product = ":product";
	var title = ":title";
	
	if(convert(startDate) > convert(endDate))
	{
		jAlert('survey start date should be less than survey end date ', 'Warning');
		return;
	}
	
	if (editFlag == true) {
		//showDBAndPageTitleOnTopOfReports("Surveys","Edit Survey","");
		showThirdDBAndPageTitleOnTopOfReports("Surveys","Edit Survey",surveyName,"","");
		//editSurvey2();
		//return;
	}else {
		//	showDBAndPageTitleOnTopOfReports("Surveys","Create New Survey ----> " + surveyName,"");
		showThirdDBAndPageTitleOnTopOfReports("Surveys","Create New Survey",surveyName,"","");
	}
	
	uncommitids = "";
	if (document.getElementById('surveyName').value == null
			|| document.getElementById('surveyName').value == "") {
		jAlert('Please enter a Survey Name', 'Warning');
		return;
	}
	if (document.getElementById('startDate').value == null
			|| document.getElementById('startDate').value == "") {
		jAlert('Please enter a Survey Start Date', 'Warning');
		return;
	}
	if (document.getElementById('endDate').value == null
			|| document.getElementById('endDate').value == "") {
		jAlert('Please enter a Survey End Date', 'Warning');
		return;
	}

	
	var counters = document.getElementById('counters').value;
	
	var counterArray = counters.split(",");
	contentArray = [];
	contentArray.splice(0,contentArray.length);
	var counter = 0;
	for ( var i = 0; i < counterArray.length; i++) {
		var x = [];
		 var displayStyle="";
		var elem = document.getElementById('tr'+counterArray[i]);
		if (elem !=null && elem!=undefined && elem.currentStyle) {
		    displayStyle = elem.currentStyle.display;
		} else if (elem !=null && elem!=undefined && window.getComputedStyle) {
		    displayStyle = window.getComputedStyle(elem, null).getPropertyValue("display");
		}
		if(displayStyle != 'none' &&  displayStyle != "none" )
			{
			x[0] = document.getElementById('platform' + counterArray[i]);
			x[1] = document.getElementById('product' + counterArray[i]);
			x[2] = document.getElementById('model' + counterArray[i]);
			x[3] = document.getElementById('displayFeature' + counterArray[i]);
			x[4] = document.getElementById('displayArea' + counterArray[i]);
			x[5] = document.getElementById('items' + counterArray[i]);
			x[6] = $('#product' + counterArray[i]).multipleSelect("getSelects")
					.toString();
			x[7] = $('#model' + counterArray[i]).multipleSelect("getSelects")
					.toString();
			x[8] = $('#displayFeature' + counterArray[i]).multipleSelect(
					"getSelects").toString();
			x[9] = $('#displayArea' + counterArray[i]).multipleSelect("getSelects")
					.toString();
			x[10] = $('#items' + counterArray[i]).multipleSelect("getSelects")
					.toString();
			
			x[11] = counterArray[i];
			x[12] = $('#title' + counterArray[i]).multipleSelect("getSelects")
			.toString();
	
			contentArray[counter] = x;
			counter++;
			}
	}
	if(document.getElementById('templateList')!=null)
		{
		var id = document.getElementById('templateList').options[document.getElementById('templateList').selectedIndex].id;
     	var ids = id.split("_");
     	templateId = ids[0];
     	templateName = document.getElementById('templateList').options[document.getElementById('templateList').selectedIndex].value;
		
		}
	
	var operation = "";
	if(!createSurvyeBak && !editFlag)
	{
		saveSurvey(0);
		operation = "insert";
	}else {
		updateSurvey(0);
		operation = "update";
	}

	$("#data").load("create_Survey_Step_2.html", function() {
						$('#loaderdiv').show();
						loadDropDownListTags(formatSurvey);	//For Reporting Tags
						loadDropDownProductTags(productTags);	//For Product Tags
						loadList();
						loadListOfResolution();
						loadListOfNoOfPictures();
						loadListOfOperationNames();
						
						$.ajax({
									type : "POST",
									dataType : 'json',
									data : {
										"requestType" : "getTemplateDetails",
										"templateId" : templateId
									},
									url : "../CreateTemplateServlet",
									headers : {
										"cache-control" : "no-cache"
									},
									success : function(data, textStatus) {
										if (data.msg == "Session Expired") {
											document.location.href = "./SessionExpiredLogout.html";
										}
										questionList = data.msg.questionList;
										newQuestionList = [];
										questioncounter = 0;
										for ( var j = 0; j < questionList.length; j++) {
											var flag = false;
											var question1 = questionList[j].question;
											if (question1.indexOf(platform) < 0
													&& question1
															.indexOf(productType) < 0
													&& question1
															.indexOf(product) < 0
													&& question1.indexOf(model) < 0
													&& question1
															.indexOf(displayFeature) < 0
													&& question1.indexOf(parts) < 0
													&& question1
															.indexOf(displayArea) < 0
													&& question1.indexOf(promo) < 0
													&& question1.indexOf(title) < 0) {
												addQuestionToArray(question1,
														questionList[j],
														questioncounter, "",
														"", "", "", "",questionList[j].order);
												questioncounter++;
											} else {
												for ( var k = 0; k < contentArray.length; k++) {
													if (contentArray[k][0] != null
															&& contentArray[k][0].value != null
															&& contentArray[k][5].value != "") {
														if (contentArray[k][1] != null
																&& contentArray[k][1].value != null
																&& contentArray[k][1].value != "") {
															if (contentArray[k][5] != null
																	&& contentArray[k][5].value != null
																	&& contentArray[k][5].value != "") {
																for ( var i = 0; i < platforms.length; i++) {
																	var question = questionList[j].question;
																	if (platforms[i].platform == contentArray[k][0].value) {
																		question = question
																				.replace(
																						platform,
																						contentArray[k][0].value);
																		if (!(question
																				.indexOf(productType) < 0 && question
																				.indexOf(product) < 0 && question
																				.indexOf(title) < 0)) {
																			for ( var l = 0; l < platforms[i].typeArray.length; l++) {
																				question = questionList[j].question;
																				var type = platforms[i].typeArray[l].type;
																				var selectedValues = contentArray[k][6];
																				if (selectedValues != null
																						&& selectedValues != "") {
																					selectedValues = selectedValues
																							.toString();
																					var splitValue = selectedValues
																							.split(",");
																					for ( var splitcounter = 0; splitcounter < splitValue.length; splitcounter++) {
																						if (type == splitValue[splitcounter]) {
																							question = question
																									.replace(
																											platform,
																											contentArray[k][0].value);
																							question = question
																									.replace(
																											productType,
																											type);
																							if (!(question
																									.indexOf(product) < 0 && question
																									.indexOf(title) < 0)) {
																								for ( var m = 0; m < platforms[i].typeArray[l].itemList.length; m++) {

																									question = questionList[j].question;
																									var item = platforms[i].typeArray[l].itemList[m].item;
																									itemsValues = contentArray[k][10]
																											.split(",");
																									for ( var cou = 0; cou < itemsValues.length; cou++) {
																										if (item == itemsValues[cou]) {
																											question = question
																													.replace(
																															platform,
																															contentArray[k][0].value);
																											question = question
																													.replace(
																															productType,
																															type);
																											question = question
																													.replace(
																															product,
																															item);
																											question = question
																											.replace(
																													title,
																													platforms[i].typeArray[l].itemList[m].title);
																											addQuestionToArray(
																													question,
																													questionList[j],
																													questioncounter,
																													"type",
																													contentArray[k][0].value,
																													type,
																													item,
																													"",questionList[j].order);
																											questioncounter++;
																										}
																									}
																								}
																							} else {
																								addQuestionToArray(
																										question,
																										questionList[j],
																										questioncounter,
																										"type",
																										contentArray[k][0].value,
																										type,
																										"",
																										"",
																										questionList[j].order);
																								questioncounter++;
																							}
																						}
																					}
																				}

																			}
																		} else {
																			addQuestionToArray(
																					question,
																					questionList[j],
																					questioncounter,
																					"type",
																					contentArray[k][0].value,
																					"",
																					"",
																					"",
																					questionList[j].order);
																			questioncounter++;

																		}
																	}
																}

															}
														} else if (contentArray[k][2] != null
																&& contentArray[k][2].value != null
																&& contentArray[k][2].value != "") {
															if (contentArray[k][3] != null
																	&& contentArray[k][3].value != null
																	&& contentArray[k][3].value != "") {
																if (contentArray[k][5] != null
																		&& contentArray[k][5].value != null
																		&& contentArray[k][5].value != "") {
																	for ( var i = 0; i < platforms.length; i++) {
																		if (platforms[i].platform == contentArray[k][0].value) {
																			for ( var n = 0; n < platforms[i].interactiveArray.length; n++) {
																				var display = platforms[i].interactiveArray[n].interactive;
																				var selectedValues = contentArray[k][7];
																				if (selectedValues != null
																						&& selectedValues != "") {
																					selectedValues = selectedValues
																							.toString();
																					var splitValue = selectedValues
																							.split(",");
																					for ( var splitcounter = 0; splitcounter < splitValue.length; splitcounter++) {

																						if (display == splitValue[splitcounter]) {
																							for ( var p = 0; p < platforms[i].interactiveArray[n].displayFeatureList.length; p++) {
																								var displayFeature = platforms[i].interactiveArray[n].displayFeatureList[p].displayFeature;
																								var selectedValues1 = contentArray[k][8];
																								if (selectedValues1 != null
																										&& selectedValues1 != "") {
																									selectedValues1 = selectedValues1
																											.toString();
																									var splitValue1 = selectedValues1
																											.split(",");
																									for ( var splitcounter1 = 0; splitcounter1 < splitValue1.length; splitcounter1++) {

																										if (splitValue1[splitcounter1] == displayFeature) {

																											for ( var m = 0; m < platforms[i].interactiveArray[n].displayFeatureList[p].itemList.length; m++) {
																												var question = questionList[j].question;
																												var item = platforms[i].interactiveArray[n].displayFeatureList[p].itemList[m].item;
																												itemsValues = contentArray[k][10]
																														.split(",");
																												for ( var cou = 0; cou < itemsValues.length; cou++) {
																													if (item == itemsValues[cou]) {
																														question = question
																																.replace(
																																		platform,
																																		contentArray[k][0].value);
																														question = question
																																.replace(
																																		model,
																																		display);
																														question = question
																																.replace(
																																		displayFeaturetoken,
																																		displayFeature);
																														question = question
																																.replace(
																																		parts,
																																		item);
																														question = question
																														.replace(
																																title,
																																platforms[i].interactiveArray[n].displayFeatureList[p].itemList[m].title);
																														addQuestionToArray(
																																question,
																																questionList[j],
																																questioncounter,
																																"model",
																																contentArray[k][0].value,
																																display,
																																displayFeature,
																																item,
																																questionList[j].order);
																														questioncounter++;
																													}
																												}

																											}

																										}
																									}
																								}
																							}
																						}
																					}
																				}
																			}

																		}
																	}

																}
															}
														} else if (contentArray[k][4] != null
																&& contentArray[k][4].value != null
																&& contentArray[k][4].value != "") {
															if (contentArray[k][5] != null
																	&& contentArray[k][5].value != null
																	&& contentArray[k][5].value != "") {
																// if((question.indexOf(":platform")
																// > -1) ||
																// (question.indexOf(":displayArea")
																// > -1) ||
																// (question.indexOf(":items")
																// > -1) )
																for ( var i = 0; i < platforms.length; i++) {
																	if (platforms[i].platform == contentArray[k][0].value) {
																		for ( var l = 0; l < platforms[i].displayArray.length; l++) {
																			var display = platforms[i].displayArray[l].display;
																			var selectedValues1 = contentArray[k][9];
																			if (selectedValues1 != null
																					&& selectedValues1 != "") {
																				selectedValues1 = selectedValues1
																						.toString();
																				var splitValue1 = selectedValues1
																						.split(",");
																				for ( var splitcounter1 = 0; splitcounter1 < splitValue1.length; splitcounter1++) {
																					if (splitValue1[splitcounter1] == display) {
																						for ( var m = 0; m < platforms[i].displayArray[l].itemList.length; m++) {
																							var item = platforms[i].displayArray[l].itemList[m].item;
																							var question = questionList[j].question;
																							itemsValues = contentArray[k][10]
																									.split(",");
																							for ( var cou = 0; cou < itemsValues.length; cou++) {
																								if (item == itemsValues[cou]) {
																									question = question
																											.replace(
																													platform,
																													contentArray[k][0].value);
																									question = question
																											.replace(
																													displayArea,
																													display);
																									question = question
																											.replace(
																													promo,
																													item);
																									question = question
																									.replace(
																											title,
																											platforms[i].displayArray[l].itemList[m].title);
																									addQuestionToArray(
																											question,
																											questionList[j],
																											questioncounter,
																											"display",
																											contentArray[k][0].value,
																											display,
																											item,
																											"",
																											questionList[j].order);
																									questioncounter++;

																								}
																							}
																						}
																					}
																				}
																			}
																		}

																	}
																}

															}
														}
													}
												}
											}
										}
										
										if(operation == "update")
										{
											newQuestionList = [];
										}
										insertIntoDBQuestion(newQuestionList, operation);
										//$('#loaderdiv').hide();
									},
									error : function(xhr, textStatus,
											errorThrown) {
										save = "false";
										errorMessage = "Unable to save Dashboard";
										$('#loaderdiv').hide();
										// //
									}
								});

					});
}


function loadDropDownListTags(listValues){
	if(listValues != undefined){
		var str = listValues.split(",").sort().join(",");
		var tag = str.split(',');
		document.getElementById("reportingTags").innerHTML = "";
		
		var option = document.createElement('option');
		option.innerHTML = "- Select -";
		option.setAttribute("value", "");
		document.getElementById('reportingTags').appendChild(option);
		
		for(var i =0; i< tag.length ; i++)
		{
			var option = document.createElement('option');
			option.innerHTML = tag[i];
			option.setAttribute("value", tag[i]);
			//option.setAttribute("id", days[i]);
			document.getElementById('reportingTags').appendChild(option);
		}
	}
	$('#reportingTags').multipleSelect({
		filter : true,
		single : true,
		 maxHeight: 250,
		placeholder : "Reporting Tag",
		position : {
			my : 'center',
			at : 'center'

		// only include the "of" property if you want to position
		// the menu against an element other than the button.
		// multiselect automatically sets "of" unless you explictly
		// pass in a value.
		}
	});
	
	 $(document.getElementById('reportingTags')).multipleSelect('uncheckAll');
	 $(".ms-search").css("width","100%");
	 
}
function loadDropDownProductTags(listValues){
	if(listValues != undefined){
		var str = listValues.split(",").sort().join(",");
		var tag = str.split(',');
		document.getElementById("productTags").innerHTML = "";
		
		var option = document.createElement('option');
		option.innerHTML = "- Select -";
		option.setAttribute("value", "");
		document.getElementById('productTags').appendChild(option);
		
		for(var i =0; i< tag.length ; i++)
		{
			var option = document.createElement('option');
			option.innerHTML = tag[i];
			option.setAttribute("value", tag[i]);
			//option.setAttribute("id", days[i]);
			document.getElementById('productTags').appendChild(option);
		}
	}
	$('#productTags').multipleSelect({
		filter : true,
		single : true,
		 maxHeight: 250,
		placeholder : "Product Tag",
		position : {
			my : 'center',
			at : 'center'

		// only include the "of" property if you want to position
		// the menu against an element other than the button.
		// multiselect automatically sets "of" unless you explictly
		// pass in a value.
		}
	});
	
	 $(document.getElementById('productTags')).multipleSelect('uncheckAll');
	 $(".ms-search").css("width","100%");
	 
}
function insertIntoDBQuestion(newQuestionDetailsList, operation) {
	$('#loaderdiv').show();
	var questionList = [];
	if(newQuestionDetailsList.length > 0)
		{
			$.ajax({
				type : "POST",
				dataType : 'json',
				async : false,
				data : {
					"requestType" : "insertSurveyQuestion",
					"questionList" : encodeURIComponent(JSON
							.stringify(newQuestionDetailsList)),
					"templateId" : templateId,
					"surveyId" : surveyId,
					"operation" : operation
				},
	
				url : "../CreateSurveyServlet",
				headers : {
					"cache-control" : "no-cache"
				},
				success : function(data, textStatus) {
					if (data.msg == "Session Expired") {
						document.location.href = "./SessionExpiredLogout.html";
					}
					
					
					questionList = data.msg.questionList;
					
					//$('#loaderdiv').hide();
				},
				error : function(xhr, textStatus, errorThrown) {
					save = "false";
					errorMessage = "Unable to save Dashboard";
					$('#loaderdiv').hide();
					//
				}
			});
		}
	
	
	if(editFlag == true)
	{
		var len = questionList.length;
		$.ajax({
			type : "POST",
			dataType : 'json',
			async : false,
			data : {
				"requestType" : "getSurveyQuestionDetails",
				"surveyId" : surveyId
			},
			url : "../CreateSurveyServlet",
			headers : {
				"cache-control" : "no-cache"
			},
			success : function(data, textStatus) {
				if (data.msg == "Session Expired") {
					document.location.href = "./SessionExpiredLogout.html";
				}
				
					
				var qList = data.msg.questionList;
				for(var i =0 ; i< qList.length; i++)
					{
						questionList[len] = qList[i];
						len++;
					}
				
				$('#loaderdiv').hide();
			},
			error : function(xhr, textStatus, errorThrown) {
				save = "false";
				errorMessage = "Unable to save Dashboard";
				$('#loaderdiv').hide();
				//
			}
		});
		
	}
	populateSurveyQuestionTable(questionList);
			$('#loaderdiv').hide();
	
}


function previewSurvey(surveyId)
{
	var funcName = arguments.callee.caller.name ;
	
	$("#data")
	.load(
			"create_Survey_Step_2.html",
			function() {
				$('#loaderdiv').show();
				loadDropDownListTags(formatSurvey);
				loadDropDownProductTags(productTags);	//For Product Tags
				loadList();
				loadListOfOperationNames();
				var len = 0;
				var questionList = [];
				$('#buttonsTbl').empty();
				if(funcName == 'previewAssisgnedSurvey'){
					$('#buttonsTbl').append('<tr height="50px"><td align="right" width="100%" style="padding-left: 5px"><input type="button" value="Back" class="btn" onclick="adjustWindowSize();publishProject();" style="height: 32px;padding-bottom: 10px;padding-top:3px;"></td></tr>');
				}else
				{
					$('#buttonsTbl').append('<tr height="50px"><td align="right" width="100%" style="padding-left: 5px"><input type="button" value="Back" class="btn" onclick="adjustWindowSize();surveyList();" style="height: 32px;padding-bottom: 10px;padding-top:3px;"></td></tr>');
				}
				document.getElementById('line').style="width: 52%;padding:0px;";
				document.getElementById('btnsDiv').style="display:none";
				$.ajax({
					type : "POST",
					dataType : 'json',
					async : false,
					data : {
						"requestType" : "getSurveyQuestionDetails",
						"surveyId" : surveyId
					},
					url : "../CreateSurveyServlet",
					headers : {
						"cache-control" : "no-cache"
					},
					success : function(data, textStatus) {
						if (data.msg == "Session Expired") {
							document.location.href = "./SessionExpiredLogout.html";
						}
						
							
						var qList = data.msg.questionList;
						for(var i =0 ; i< qList.length; i++)
							{
								questionList[len] = qList[i];
								len++;
							}
						populateSurveyQuestionTable(questionList,true);
						$('#loaderdiv').hide();
					},
					error : function(xhr, textStatus, errorThrown) {
						save = "false";
						errorMessage = "Unable to save Dashboard";
						$('#loaderdiv').hide();
						//
					}
				});
				
				
			});
	

}



function populateSurveyQuestionTable(data,preview) 
{
	$('#loaderdiv').show();
	questionOrder = "";
	questionList = data;
	$('#table_id').dataTable().fnDestroy();
	var elm = document.getElementById('dynamictable');
	$(elm).empty();
	var table = document.getElementById('dynamictable');
	table.innerHTML = "";
	uncommitids = "";
	questionIdLovMap = [];
	
	for ( var i = 0; i < data.length; i++) {
		var qid = data[i].questionId;
		if (uncommitids == "")
			uncommitids = qid;
		else
			uncommitids = uncommitids + "," + qid;
		
		var hiddenIndicatorImg = "";
		
		if(data[i].visibility == 1) {
			hiddenIndicatorImg	=	"&nbsp;&nbsp;&nbsp;<img title='Hidden' src='../images/home/hidden_icon.png' width='32px' height='32px' />";
		}
		else if(data[i].visibility == 2) {
			hiddenIndicatorImg	=	"&nbsp;&nbsp;&nbsp;<img title='Conditional Hidden' src='../images/home/hidden_icon_condition.png' width='32px' height='32px' />";
		}
		
		var row = "<tr class='odd gradeX' style='width:100%'><td>:id</td><td>"+hiddenIndicatorImg+"</td><td  ";
		if(data[i].newQuestion == 0 && responses > 0)
			{
				row = row + ">:name</td>";
			}
		else
			{
				row = row + "style='cursor: pointer' onclick='getQuestionDetails("+ qid + ")'>:name</td>";
			}
		
	var img = "";
	var optionValues = "";
	var moved = false;
	if (data[i].responseType == "SINGLE")
	{
		optionValues = data[i].lov;
		if(data[i].lov == "No;Yes")
		{
			img="yesno_response.png";
		}else
		{
			img="single_select.png";		
		}
	}else if (data[i].responseType == "MULTIPLE")
	{
		optionValues = data[i].lov;
		img="multiselect.png";
	}	
	else if (data[i].responseType == "YESNO")
		img="yesno_response.png";	
	else if (data[i].responseType == "FLOAT")
		img="numer_float.png";
	else if (data[i].responseType == "NUMBER")
		img="number.png";
	else if (data[i].responseType == "EMAIL")
		img="email.png";
	else if (data[i].responseType == "TEXT")
		img="text.png";
	else if (data[i].responseType == "TEXTCONTROL")
		img="text_area.png";
	else if (data[i].responseType == "CAMERA")
		img="camera.png";
	else if (data[i].responseType == "DATE")
		img="date_selector.png";
	else
	{
		moved = true;
		row = row + "<td align='center'>"+data[i].responseType+"</td>";
	}
		//img=data[i].responseType;
	//row = row + "<td><img src=../img/"+img+" /></td>";
	if(!moved)
	{
		row = row + "<td align='center'><img src='../images/home/"+img+"' width='25px' height='25px' /></td>";
	}
	
	if(data[i].isMandatory == "0" || data[i].isMandatory == 0)
	{
		row =row + "<td align='center' ><img title='Mandatory' src='../images/projects/Check_Icon_16p.png' width='' height='' /></td>";
	}else{
		
		row =row + "<td align='center'><img title='Not Mandatory' src='../images/projects/cancel_1.png' width='' height='' /></td>";
	}
	
	var reportingTag = "";	

	if(data[i].reportingTag != undefined)
	{
		reportingTag = data[i].reportingTag;
	}

	if(data[i].productTag != undefined)
	{
		productTag = data[i].productTag;
	}


	

	row = row + "<td style='width:100px'>"+reportingTag+"</td>";
	row = row + "<td style='width:100px'>"+productTag+"</td>";
	
	
	
		if (i != 0 && !preview)
		//	if(!preview)
			row = row
					+ "<td align='center'><img  alt='Edit' src='../images/projects/up_arrow.png' height='' width='' style='cursor:pointer' index="
					+ i + "  onclick='moveUp(this)' </td>";
		else
		//	if(!preview)
			
			row = row
					+ "<td align='center'><img  alt=''  height='' width='' style='cursor:pointer' index="
					+ i + "  </td>";
		if (i + 1 != data.length && !preview)
		//	if(!preview)
			row = row
					+ "<td align='center'><img  alt='Edit' src='../images/projects/dwn_arrow.png' height='' width='' style='cursor:pointer' index="
					+ i + "  onclick='moveDown1(this)'></td>";
		else
		//	if(!preview)
			row = row
					+ "<td align='center'><img  alt=''  height='' width='' style='cursor:pointer' index="
					+ i + " '></td>";
	//	if(!preview)
		row = row
				+ "<td align='center'> ";
		if((data[i].newQuestion == 0 && responses > 0) || statusPublishedFlag == 1 || preview)
			{
		//	if(!preview)
				row = row + "</td></tr>";
			}
		else
			{
			//	if(!preview)
				row = row + "<img  alt='Edit' src='../images/projects/trash_tble.png' height='' width='' style='cursor:pointer' onclick='deleteQuestion("+ qid + ")'></td></tr>";
			}
		
		questionIdLovMap[qid] = optionValues;
		
		row = row.replace(":name", data[i].question);
		row = row.replace(":id", data[i].questionId);
		
		if (questionOrder == "")
			questionOrder = data[i].questionId + "_" + i;
		else
			questionOrder = questionOrder + "," + data[i].questionId + "_" + i;
		$("#dynamictable").append(row);
	}
	// moveDown('');
	$("#table_id_wrapper").css({
		"width" : "98%",
		"margin" : "5px"
	});
	$("#table_id_length").css({
		"width" : "50%",
		"margin" : "5px"
	});
	$("#table_id_info").css({
		"width" : "50%"
	});
	$("#table_id_paginate").css({
		"width" : "50%"
	});
	$("table.reference th").addClass("tableHeader");
	$(".dataTables_scroll").css({
		"width" : "100%"
	});
	$(".dataTables_scrollBody table").find('#thead').css({
		"height" : "0px"
	});
	$("a .current").css({
		"background-color" : "#0770FF"
	});
	//$(".dbListLeft").height($(".data").height() + 20);
	clearQuestion();
	$('#loaderdiv').hide();
}

function populateEditTemplateListValues(data) {
	var dropDownType = 'templateList';
	var elm = document.getElementById(dropDownType);
	$(elm).empty();
	if (data) {
		$('#loaderdiv').show();
		for ( var i = 0; i < data.length; i++) {
			var option = document.createElement("OPTION");

			option.setAttribute("value", data[i].templateName);
			option.innerHTML = data[i].templateName;
			var id = data[i].id + "_" + data[i].platform + "_"
					+ data[i].product + "_" + +data[i].title + "_"
					+ data[i].model + "_" + data[i].displayFeature + "_"
					+ data[i].displayArea + "_" + data[i].item;
			option.setAttribute("id", id);
			option.selected = true;
			elm.appendChild(option);
			break;
		}
		populateDynamiceContent();
	}
}

function populateEditTemplateListDropDown(templateName) {
	$.ajax({
		type : "GET",
		dataType : 'json',
		data : "templateName="+templateName,
		async : false,
		url : "../TemplateServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if (data.msg == "Session Expired") {
				document.location.href = "./SessionExpiredLogout.html";
			}
			var templateList = data.msg.templateList;
			populateEditTemplateListValues(templateList);
			//editFlag = false;
			// $('#loaderdiv').hide();
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			$('#loaderdiv').hide();
			// //
		}
	});
}

function populateTemplateListDropDown(check) {
	$.ajax({
		type : "GET",
		dataType : 'json',
		data : "templateName=",
		async : false,
		url : "../TemplateServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if (data.msg == "Session Expired") {
				document.location.href = "./SessionExpiredLogout.html";
			}
			var templateList = data.msg.templateList;
			populateTemplateListValues(templateList,check);
			//editFlag = false;
			// $('#loaderdiv').hide();
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			$('#loaderdiv').hide();
			// //
		}
	});
}

function surveyBack() {
	/*if (editFlag == true)
		editSurveyBack();
	else*/
		createSurveyBack();
}

function createSurveyBack()
{
	
	$('#loaderdiv').show();
	$("#data").load("create_Survey_Step_1.html", function() {
		$('.wbDatePicker').datepickerWB({
			autoclose : true,
			format: 'mm/dd/yy'
		});
		var canadaTag = new RegExp("Share Of Self"); 
		if (canadaTag.test(formatSurvey)) {
		document.getElementById('dmSurveyCheck').style.display = 'none';
		 } 
		createSurvyeBak = true;
		document.getElementById('surveyName').value = surveyName;
		document.getElementById('startDate').value = startDate;
		document.getElementById('endDate').value = endDate;
		if (comments == undefined || comments == "undefined")
			document.getElementById('instructions').value = "";
		else
			document.getElementById('instructions').value = comments;
		if(editFlag == true)
			populateEditTemplateListDropDown(templateName);
		else
			populateTemplateListDropDown(templateId);
		for(var i = 0; i< contentArray.length ; i++)
			{
				/*contentArray[0] = document.getElementById('platform' + counterArray[i]);
				contentArray[1] = document.getElementById('product' + counterArray[i]);
				contentArray[2] = document.getElementById('model' + counterArray[i]);
				contentArray[3] = document.getElementById('displayFeature' + counterArray[i]);
				contentArray[4] = document.getElementById('displayArea' + counterArray[i]);
				contentArray[5] = document.getElementById('items' + counterArray[i]);
				contentArray[6] = $('#product' + counterArray[i]).multipleSelect("getSelects")
							.toString();
				contentArray[7] = $('#model' + counterArray[i]).multipleSelect("getSelects")
							.toString();
				contentArray[8] = $('#displayFeature' + counterArray[i]).multipleSelect(
							"getSelects").toString();
				contentArray[9] = $('#displayArea' + counterArray[i]).multipleSelect("getSelects")
							.toString();
				contentArray[10] = $('#items' + counterArray[i]).multipleSelect("getSelects")
						.toString();*/
			var platform = 1;
			var product = 1;
			var model = 1;
			var displayFeatures = 1;
			var displayArea = 1;
			var items = 1;
			var platformValue = null;
			var productValue = null;
			var modelValue = null;
			var displayFeaturesValue = null;
			var displayAreaValue = null;
			var itemsValue = null;
			var titleValue = null;
			
			if(contentArray[i][0]!=null)
				{
					platform = 0;
					platformValue = contentArray[i][0].value;
				}
			if(contentArray[i][1]!=null)
				{
					product = 0;
					productValue = contentArray[i][6];
				}
			if(contentArray[i][2]!=null)
				{
					model = 0;
					modelValue = contentArray[i][7];
				}
			if(contentArray[i][3]!=null)
				{
					displayFeatures = 0;
					displayFeaturesValue = contentArray[i][8];
				}
			if(contentArray[i][4]!=null)
				{
					displayArea = 0;
					displayAreaValue = contentArray[i][9];
				}
			if(contentArray[i][5]!=null)
				{
					items = 0;
					itemsValue = contentArray[i][10];
					titleValue = contentArray[i][12];
				}
			createSurvyeBackDropDownValues(platform, product, 1, model, displayFeatures, displayArea, items, 
					contentArray[i][11],platformValue,productValue,
					itemsValue,modelValue,displayFeaturesValue,displayAreaValue,titleValue);
			}
		
		

		$('#loaderdiv').hide();
	});

	}
function editSurveyBack() {

	
	$('#loaderdiv').show();
	$("#data").load("create_Survey_Step_1.html", function() {
		$('.wbDatePicker').datepickerWB({
			autoclose : true,
			format: 'mm/dd/yy'
		});
		document.getElementById('surveyName').value = surveyName;
		document.getElementById('startDate').value = startDate;
		document.getElementById('endDate').value = endDate;
		if (comments == undefined || comments == "undefined")
			document.getElementById('instructions').value = "";
		else
			document.getElementById('instructions').value = comments;
		/*var option = document.createElement('OPTION');
		option.setAttribute("value", templateName);
		option.innerHTML = templateName;
		option.setAttribute("id", templateId);
		document.getElementById('templateList').appendChild(option);
		*///document.getElementById('templateList').setAttribute("id", templateId);
		getDetails();
		populateEditTemplateListDropDown(templateName);
		$('#loaderdiv').hide();
	});
}
function editSurvey(surveyId1,response,statusPublishedFlag1) {
	statusPublishedFlag = statusPublishedFlag1;
	editFlag = true;
	responses = response;
	questionList="";
	showDBAndPageTitleOnTopOfReports("Surveys","Edit Survey","");
	surveyId = surveyId1;
	$('#loaderdiv').show();
	$("#data")
			.load(
					"create_Survey_Step_1.html",
					function() {
						$('.wbDatePicker').datepickerWB({
							autoclose : true,
							format : 'dd-M-yyyy'

						});
						var canadaTag = new RegExp("Share Of Self"); 
						if (canadaTag.test(formatSurvey)) {
						document.getElementById('dmSurveyCheck').style.display = 'none';
						 } 
						$.ajax({
									type : "POST",
									dataType : 'json',
									data : {
										"requestType" : "getSurveyDetails",
										"surveyId" : surveyId
									},
									async : false,
									url : "../SurveyServlet",
									headers : {
										"cache-control" : "no-cache"
									},
									success : function(data, textStatus) {
										if (data.msg == "Session Expired") {
											document.location.href = "./SessionExpiredLogout.html";
										}
										var templateDetails = data.msg;
										document.getElementById('surveyName').value = templateDetails.surveyName;
										document.getElementById('startDate').value = templateDetails.startDate;
										document.getElementById('endDate').value = templateDetails.endDate;
										if(templateDetails.dmEnabled =="Y"){
											document.getElementById("dmY").checked = true;
										}else{
											document.getElementById("dmN").checked = true;
										}

										if (templateDetails.comments == undefined
												|| templateDetails.comments == "undefined")
											document
													.getElementById('instructions').value = "";
										else
											document
													.getElementById('instructions').value = templateDetails.comments;

										var tempName = templateDetails.templateName;
										var tempId = templateDetails.templateId;
										if (templateDetails.templateName == undefined) {
											tempName = "Select";
											tempId = "-11";
											var option = document
											.createElement('OPTION');
											option.setAttribute("value", tempName);
											option.innerHTML = tempName;
											document.getElementById('templateList')
													.appendChild(option);
											document.getElementById('templateList')
													.setAttribute("id", tempId);
										}
										else
											{
												getDetails();
												populateEditTemplateListDropDown(tempName);
											}
										
										
										
										templateId = tempId;
										templateName = tempName;
										$('#loaderdiv').hide();
									},
									error : function(xhr, textStatus,
											errorThrown) {
										save = "false";
										errorMessage = "Unable to save Dashboard";
										$('#loaderdiv').hide();
										// //
									}
								});
					});
	


}

function populateTemplateListValues(data,check) {
	var dropDownType = 'templateList';
	var elm = document.getElementById(dropDownType);
	$(elm).empty();
	if (data) {
		$('#loaderdiv').show();
		var option1 = document.createElement("OPTION");

		option1.setAttribute("value", "Select");
		option1.innerHTML = "Select";
		option1.setAttribute("id", "select00");
		elm.appendChild(option1);
		for ( var i = 0; i < data.length; i++) {
			var option = document.createElement("OPTION");

			option.setAttribute("value", data[i].templateName);
			option.innerHTML = data[i].templateName;
			var id = data[i].id + "_" + data[i].platform + "_"
					+ data[i].product + "_" + +data[i].title + "_"
					+ data[i].model + "_" + data[i].displayFeature + "_"
					+ data[i].displayArea + "_" + data[i].item;
			option.setAttribute("id", id);
			if(check == data[i].id)
				option.selected = true;
			elm.appendChild(option);
		}
		populateDynamiceContent();
	}
}
function populateDynamiceContent() {

	var templateName = document.getElementById('templateList').value;
	var id = "";
	if(document.getElementById('templateList') !=null && document.getElementById('templateList').options != null 
			&& document.getElementById('templateList').options != undefined && document.getElementById('templateList').selectedIndex != undefined
			&& document.getElementById('templateList').options[document.getElementById('templateList').selectedIndex] != undefined)
		{
			id = document.getElementById('templateList').options[document.getElementById('templateList').selectedIndex].id;
		}
	else
		{
		var option = document
		.createElement('OPTION');
		option.setAttribute("value", "Select");
		option.innerHTML = "Select";
		document.getElementById('templateList')
				.appendChild(option);
		document.getElementById('templateList')
				.setAttribute("id", "-11");
		}
	if (id != "Select00" && id != "") {
		var ids = id.split("_");
		var platform;
		var product;
		var title;
		var model;
		var displayFeatures;
		var displayArea;
		var items;
		var templateId;
		templateId = ids[0];
		platform = ids[1];
		product = ids[2];
		title = ids[3];
		model = ids[4];
		displayFeatures = ids[5];
		displayArea = ids[6];
		items = ids[7];

		var subtemplates = document.getElementById('subtemplates');
		subtemplates.innerHTML = "";
		var table = document.createElement("table");
		table.setAttribute("id", "dynamicTable");

		var tr = document.createElement("tr");
		var flag = false;
		if (platform == 0) {
			var td = document.createElement("td");
			td.style.width = '250px';
			var label = document.createElement('LABEL');
			label.setAttribute("value", "Platform");
			label.innerHTML = "Platform";
			td.appendChild(label);
			tr.appendChild(td);
			flag = true;
		}
		if (product == 0) {
			var td = document.createElement("td");
			td.style.width = '200px';
			var label = document.createElement('LABEL');
			label.setAttribute("value", "Product Type");
			label.innerHTML = "Product Type";
			td.appendChild(label);
			tr.appendChild(td);
			flag = true;
		}

		if (model == 0) {
			var td = document.createElement("td");
			td.style.width = '200px';
			var label = document.createElement('LABEL');
			label.setAttribute("value", "Model");
			label.setAttribute("style", "width:125px");
			label.innerHTML = "Model";
			td.appendChild(label);
			tr.appendChild(td);
			flag = true;
		}
		if (displayFeatures == 0) {
			var td = document.createElement("td");
			td.style.width = '200px';
			var label = document.createElement('LABEL');
			label.setAttribute("value", "Display Features");
			label.innerHTML = "Display Features";
			td.appendChild(label);
			tr.appendChild(td);
			flag = true;
		}
		if (displayArea == 0) {
			var td = document.createElement("td");
			td.style.width = '200px';
			var label = document.createElement('LABEL');
			label.setAttribute("value", "Display Area");
			label.innerHTML = "Display Area";
			td.appendChild(label);
			tr.appendChild(td);
			flag = true;
		}
		if (items == 0) {
			var td = document.createElement("td");
			td.style.width = '200px';
			var label = document.createElement('LABEL');
			if (product == 0) {
				label.setAttribute("value", "Product");
				label.innerHTML = "Product";
			} else if (model == 0) {
				label.setAttribute("value", "Parts");
				label.innerHTML = "Parts";
			} else if (displayArea == 0) {
				label.setAttribute("value", "Promo");
				label.innerHTML = "Promo";
			}

			td.appendChild(label);
			tr.appendChild(td);
			var td1 = document.createElement("td");
			td1.style.width = '200px';
			var label1 = document.createElement('LABEL');
			label1.setAttribute("value", "Title");
			label1.innerHTML = "Title";

			td1.appendChild(label1);
			tr.appendChild(td1);
			flag = true;
		}

		
		table.appendChild(tr);
		var td2 = document.createElement("td");
		if (flag == true) {
			var element = document.createElement("input");
			// Assign different attributes to the element.
			element.type = 'button';
			element.value = "Add More..."; // Really? You want the default
											// value to be the type string?
			element.name = "AddMoreButton"; // And the name too?
			// element.setAttribute("onclick",populateDropDownValues(platform,product,title,
			// model, displayFeatures, displayArea, items));
			element.onclick = function() {
				populateDropDownValues(platform, product, title, model,
						displayFeatures, displayArea, items,0);
			};
			td2.appendChild(element);
			tr.appendChild(td2);
		}

		subtemplates.appendChild(table);
	}

	$('#loaderdiv').hide();
}

function getDetails() {
	$.ajax({
		type : "GET",
		dataType : 'json',
		data : "requestType=getContent",
		async : false,
		url : "../CreateSurveyServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if (data.msg == "Session Expired") {
				document.location.href = "./SessionExpiredLogout.html";
			}
			platforms = data.msg.platforms;
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			$('#loaderdiv').hide();
			// //
		}
	});
}

function getPlatFormList(select, counter,platformValue) {
	var dropDownType = 'platform' + counter;
	for ( var i = 0; i < platforms.length; i++) {
		var option = document.createElement("OPTION");
		option.setAttribute("value", platforms[i].platform);
		option.innerHTML = platforms[i].platform;
		option.setAttribute("id","platform"+platforms[i].platform) ;
		if(platformValue != null && platformValue == platforms[i].platform)
			{
				option.setAttribute("selected","selected") ;
			}
		select.appendChild(option);
	}
	/*$(document.getElementById(dropDownType)).multipleSelect({
		filter : true,
		selectAll : false,
		allSelected : false,
		maxHeight : 250,
		single : true,
		placeholder : dropDownType,
		position : {
			my : 'center',
			at : 'center'

		// only include the "of" property if you want to position
		// the menu against an element other than the button.
		// multiselect automatically sets "of" unless you explictly
		// pass in a value.
		}
	});
	$(document.getElementById(dropDownType)).multipleSelect('uncheckAll');
	$(".ms-search").css("width", "100%");*/
}

function productClicked(counter, select,itemValue) {
	document.getElementById('items' + counter).innerHTML = "";
	if (select.options[select.selectedIndex] != undefined) {
		var element = '#product' + counter;
		var selectedPlatFormOption = document.getElementById('platform'
				+ counter).options[document
				.getElementById('platform' + counter).selectedIndex].value;
		var dropDownType = 'items' + counter;
		var elm = document.getElementById(dropDownType);
		$(elm).empty();
		elm.innerHTML = "";
		var options = [];
		var incrementer = 0;
		for ( var i = 0; i < platforms.length; i++) {
			if (platforms[i].platform == selectedPlatFormOption) {
				for ( var j = 0; j < platforms[i].typeArray.length; j++) {
					var type = platforms[i].typeArray[j].type;
					var selectedValues = $(element)
							.multipleSelect("getSelects");
					if (selectedValues != null && selectedValues != "") {
						selectedValues = selectedValues.toString();
						var splitValue = selectedValues.split(",");
						for ( var splitcounter = 0; splitcounter < splitValue.length; splitcounter++) {
							if (type == splitValue[splitcounter]) {
								for ( var k = 0; k < platforms[i].typeArray[j].itemList.length; k++) {
									var item = platforms[i].typeArray[j].itemList[k].item;
									if (item != undefined) {
										var option = document
												.createElement("OPTION");
										option.setAttribute("value", item);
										option.innerHTML = item;
										elm.appendChild(option);
										if(itemValue != null)
										{
											var splitValue = itemValue
											.split(",");
											for ( var splitcounter = 0; splitcounter < splitValue.length; splitcounter++) {
												if (item == splitValue[splitcounter])
													{
														options[incrementer] =  item;
														incrementer++;
														break;
													}
											}
										}
									}

								}
							}
						}
					}
				}
			}
		}
		$(document.getElementById(dropDownType)).multipleSelect({
			filter : true,
			selectAll : false,
			allSelected : false,
			maxHeight : 250,
			single : false,
			placeholder : 'Select',
			position : {
				my : 'center',
				at : 'center'

			// only include the "of" property if you want to position
			// the menu against an element other than the button.
			// multiselect automatically sets "of" unless you explictly
			// pass in a value.
			}
		});
		$(document.getElementById(dropDownType)).multipleSelect("setSelects", options);
		if(itemValue == null)
			$(document.getElementById(dropDownType)).multipleSelect('uncheckAll');
		$(".ms-drop").css("width", "300px");
		$(".ms-search").css("width", "100%");
	}

}

function displayAreaClicked(counter, select, itemValue) {
	if (select.options[select.selectedIndex] != undefined) {
		document.getElementById('items' + counter).innerHTML = "";
		var selectedPlatFormOption = document.getElementById('platform'
				+ counter).options[document
				.getElementById('platform' + counter).selectedIndex].value;
		var itemDropDown = document.getElementById('items' + counter);
		itemDropDown.innerHTML = "";
		var options = [];
		var incrementer = 0;
		for ( var i = 0; i < platforms.length; i++) {
			if (platforms[i].platform == selectedPlatFormOption) {
				for ( var j = 0; j < platforms[i].displayArray.length; j++) {
					var display = platforms[i].displayArray[j].display;
					var element1 = '#displayArea' + counter;
					var selectedValues1 = $(element1).multipleSelect(
							"getSelects");
					if (selectedValues1 != null && selectedValues1 != "") {
						selectedValues1 = selectedValues1.toString();
						var splitValue1 = selectedValues1.split(",");
						for ( var splitcounter1 = 0; splitcounter1 < splitValue1.length; splitcounter1++) {
							if (splitValue1[splitcounter1] == display) {
								for ( var k = 0; k < platforms[i].displayArray[j].itemList.length; k++) {
									var item = platforms[i].displayArray[j].itemList[k].item;
									if (item != undefined) {
										var option = document
												.createElement("OPTION");
										option.setAttribute("value", item);
										option.innerHTML = item;
										itemDropDown.appendChild(option);
										if(itemValue != null)
										{
											var splitValue = itemValue
											.split(",");
											for ( var splitcounter = 0; splitcounter < splitValue.length; splitcounter++) {
												if (item == splitValue[splitcounter])
													{
														options[incrementer] =  item;
														incrementer++;
														break;
													}
											}
											 
											
										}
									}

								}

							}
						}
					}
				}

			}
		}
		var dropDownType = 'items' + counter;
		$(document.getElementById(dropDownType)).multipleSelect({
			filter : true,
			selectAll : false,
			allSelected : false,
			maxHeight : 250,
			single : false,
			placeholder : 'Select',
			position : {
				my : 'center',
				at : 'center'

			// only include the "of" property if you want to position
			// the menu against an element other than the button.
			// multiselect automatically sets "of" unless you explictly
			// pass in a value.
			}
		});
		$(document.getElementById(dropDownType)).multipleSelect("setSelects", options);
		if(itemValue == null)
			$(document.getElementById(dropDownType)).multipleSelect('uncheckAll');
		$(".ms-drop").css("width", "300px");
		$(".ms-search").css("width", "100%");

	}

}

function modelClicked(counter, select,displayFeaturesValue) {

	if (select.options[select.selectedIndex] != undefined) {
		var element = '#model' + counter;
		var options = [];
		var incrementer = 0;
		document.getElementById('displayFeature' + counter).innerHTML = "";
		document.getElementById('items' + counter).innerHTML = "";
		var selectedPlatFormOption = document.getElementById('platform'
				+ counter).options[document
				.getElementById('platform' + counter).selectedIndex].value;
		var displayFeatureDropDown = document.getElementById('displayFeature'
				+ counter);

		displayFeatureDropDown.innerHTML = "";

		for ( var i = 0; i < platforms.length; i++) {
			if (platforms[i].platform == selectedPlatFormOption) {
				for ( var j = 0; j < platforms[i].interactiveArray.length; j++) {
					var display = platforms[i].interactiveArray[j].interactive;

					var selectedValues = $(element)
							.multipleSelect("getSelects");
					if (selectedValues != null && selectedValues != "") {
						selectedValues = selectedValues.toString();
						var splitValue = selectedValues.split(",");
						for ( var splitcounter = 0; splitcounter < splitValue.length; splitcounter++) {
							if (display == splitValue[splitcounter]) {
								for ( var k = 0; k < platforms[i].interactiveArray[j].displayFeatureList.length; k++) {
									var displayFeature = platforms[i].interactiveArray[j].displayFeatureList[k].displayFeature;
									if (displayFeature != undefined) {
										var option = document
												.createElement("OPTION");
										option.setAttribute("value",
												displayFeature);
										option.innerHTML = displayFeature;
										displayFeatureDropDown
												.appendChild(option);
										if(displayFeaturesValue != null)
										{
											var splitValue = displayFeaturesValue
											.split(",");
											for ( var splitcounter = 0; splitcounter < splitValue.length; splitcounter++) {
												if (displayFeature == splitValue[splitcounter])
													{
														options[incrementer] =  displayFeature;
														incrementer++;
														break;
													}
											}
										}
									}
								}

							}
						}
					}
				}
			}
		}

		var dropDownType = 'displayFeature' + counter;
		$(document.getElementById(dropDownType)).multipleSelect({
			filter : true,
			selectAll : false,
			allSelected : false,
			single : false,
			placeholder : 'Select',
			position : {
				my : 'center',
				at : 'center'

			// only include the "of" property if you want to position
			// the menu against an element other than the button.
			// multiselect automatically sets "of" unless you explictly
			// pass in a value.
			}
		});
		$(document.getElementById(dropDownType)).multipleSelect("setSelects", options);
		if(displayFeaturesValue == null)
			$(document.getElementById(dropDownType)).multipleSelect('uncheckAll');
		$(".ms-drop").css("width", "300px");
		$(".ms-search").css("width", "100%");

	}

}

function displayFeatureClicked(counter, select,itemValue) {
	if (select.options[select.selectedIndex] != undefined) {
		document.getElementById('items' + counter).innerHTML = "";
		var selectedPlatFormOption = document.getElementById('platform'
				+ counter).options[document
				.getElementById('platform' + counter).selectedIndex].value;
		var itemDropDown = document.getElementById('items' + counter);
		itemDropDown.innerHTML = "";
		var options = [];
		var incrementer = 0;
		for ( var i = 0; i < platforms.length; i++) {
			if (platforms[i].platform == selectedPlatFormOption) {
				for ( var j = 0; j < platforms[i].interactiveArray.length; j++) {
					var display = platforms[i].interactiveArray[j].interactive;
					var element = '#model' + counter;
					var selectedValues = $(element)
							.multipleSelect("getSelects");
					if (selectedValues != null && selectedValues != "") {
						selectedValues = selectedValues.toString();
						var splitValue = selectedValues.split(",");
						for ( var splitcounter = 0; splitcounter < splitValue.length; splitcounter++) {
							if (display == splitValue[splitcounter]) {
								for ( var k = 0; k < platforms[i].interactiveArray[j].displayFeatureList.length; k++) {
									var displayFeature = platforms[i].interactiveArray[j].displayFeatureList[k].displayFeature;
									var element1 = '#displayFeature' + counter;
									var selectedValues1 = $(element1)
											.multipleSelect("getSelects");
									if (selectedValues1 != null
											&& selectedValues1 != "") {
										selectedValues1 = selectedValues1
												.toString();
										var splitValue1 = selectedValues1
												.split(",");
										for ( var splitcounter1 = 0; splitcounter1 < splitValue1.length; splitcounter1++) {
											if (splitValue1[splitcounter1] == displayFeature) {

												for ( var l = 0; l < platforms[i].interactiveArray[j].displayFeatureList[k].itemList.length; l++) {
													var item = platforms[i].interactiveArray[j].displayFeatureList[k].itemList[l].item;
													if (item != undefined) {
														var option = document
																.createElement("OPTION");
														option.setAttribute(
																"value", item);
														option.innerHTML = item;
														itemDropDown
																.appendChild(option);
														if(itemValue != null)
														{
															var splitValue = itemValue
															.split(",");
															for ( var splitcounter = 0; splitcounter < splitValue.length; splitcounter++) {
																if (item == splitValue[splitcounter])
																	{
																		options[incrementer] =  item;
																		incrementer++;
																		break;
																	}
															}
														}
													}

												}

											}
										}
									}
								}
							}
						}
					}
				}

			}
		}

		var dropDownType = 'items' + counter;
		$(document.getElementById(dropDownType)).multipleSelect({
			filter : true,
			selectAll : false,
			allSelected : false,
			maxHeight : 250,
			single : false,
			placeholder : 'Select',
			position : {
				my : 'center',
				at : 'center'

			// only include the "of" property if you want to position
			// the menu against an element other than the button.
			// multiselect automatically sets "of" unless you explictly
			// pass in a value.
			}
		});
		$(document.getElementById(dropDownType)).multipleSelect("setSelects", options);
		if(itemValue == null)
			$(document.getElementById(dropDownType)).multipleSelect('uncheckAll');
		$(".ms-drop").css("width", "300px");
		$(".ms-search").css("width", "100%");
	}

}

function platFormClicked(counter, select,productTypeValue,modelValue, displayAreaValue) {
	var selectedOption = select.value;

	loadProductTypes(counter, selectedOption,productTypeValue);
	loadInterActive(counter, selectedOption,modelValue);
	loadDisplay(counter, selectedOption,displayAreaValue);
}

function loadInterActive(counter, selectedOption,modelValue) {
	var model = document.getElementById('model' + counter);
	var options = [];
	var incrementer = 0;
	if (model != null) {
		document.getElementById('model' + counter).innerHTML = "";
		document.getElementById('displayFeature' + counter).innerHTML = "";
		document.getElementById('items' + counter).innerHTML = "";
		for ( var i = 0; i < platforms.length; i++) {
			if (platforms[i].platform == selectedOption) {
				model.innerHTML = "";

				for ( var j = 0; j < platforms[i].interactiveArray.length; j++) {
					var interactive = platforms[i].interactiveArray[j].interactive;
					if (interactive != undefined) {
						var option = document.createElement("OPTION");
						option.setAttribute("value", interactive);
						option.innerHTML = interactive;
						model.appendChild(option);
						if(modelValue != null)
						{
							var splitValue = modelValue
							.split(",");
							for ( var splitcounter = 0; splitcounter < splitValue.length; splitcounter++) {
								if (interactive == splitValue[splitcounter])
									{
										options[incrementer] =  interactive;
										incrementer++;
										break;
									}
							}
							 
							
						}
					}

				}

			}
		}
		var dropDownType = 'model' + counter;
		$(document.getElementById(dropDownType)).multipleSelect({
			filter : true,
			selectAll : false,
			allSelected : false,
			maxHeight : 250,
			single : false,
			placeholder : 'Select',
			position : {
				my : 'center',
				at : 'center'

			// only include the "of" property if you want to position
			// the menu against an element other than the button.
			// multiselect automatically sets "of" unless you explictly
			// pass in a value.
			}
		});
		$(document.getElementById(dropDownType)).multipleSelect("setSelects", options);
		if(model == null)
			$(document.getElementById(dropDownType)).multipleSelect('uncheckAll');
		$(".ms-drop").css("width", "300px");
		$(".ms-search").css("width", "100%");

	}

}

function loadDisplay(counter, selectedOption,displayAreaValue) {
	var displayArea = document.getElementById('displayArea' + counter);
	var options = [];
	var incrementer = 0;
	if (displayArea != null) {
		document.getElementById('displayArea' + counter).innerHTML = "";
		document.getElementById('items' + counter).innerHTML = "";
		for ( var i = 0; i < platforms.length; i++) {
			if (platforms[i].platform == selectedOption) {
				displayArea.innerHTML = "";
				for ( var j = 0; j < platforms[i].displayArray.length; j++) {
					var display = platforms[i].displayArray[j].display;

					if (display != undefined) {
						var option = document.createElement("OPTION");
						option.setAttribute("value", display);
						option.innerHTML = display;
						displayArea.appendChild(option);
						if(displayAreaValue != null)
						{
							var splitValue = displayAreaValue
							.split(",");
							for ( var splitcounter = 0; splitcounter < splitValue.length; splitcounter++) {
								if (display == splitValue[splitcounter])
									{
										options[incrementer] =  display;
										incrementer++;
										break;
									}
							}
						}
					}

				}

			}
		}
		var dropDownType = 'displayArea' + counter;
		$(document.getElementById(dropDownType)).multipleSelect({
			filter : true,
			selectAll : false,
			allSelected : false,
			maxHeight : 250,
			single : false,
			placeholder : 'Select',
			position : {
				my : 'center',
				at : 'center'

			// only include the "of" property if you want to position
			// the menu against an element other than the button.
			// multiselect automatically sets "of" unless you explictly
			// pass in a value.
			}
		});
		$(document.getElementById(dropDownType)).multipleSelect("setSelects", options);
		if(displayAreaValue == null)
			$(document.getElementById(dropDownType)).multipleSelect('uncheckAll');
		$(".ms-drop").css("width", "300px");
		$(".ms-search").css("width", "100%");
	}

}

function loadProductTypes(counter, selectedOption,productTypeValue) {

	var product = document.getElementById('product' + counter);
	var options = [];
	var incrementer = 0;
	
	if (product != null) {
		var dropDownType = 'product' + counter;
		document.getElementById('product' + counter).innerHTML = "";
		document.getElementById('items' + counter).innerHTML = "";

		var elm = document.getElementById(dropDownType);
		$(elm).empty();
		var selectOption = document.createElement("OPTION");
		selectOption.setAttribute("value", "");
		selectOption.innerHTML = "All";
		elm.appendChild(selectOption);
		for ( var i = 0; i < platforms.length; i++) {
			if (platforms[i].platform == selectedOption) {
				elm.innerHTML = "";
				for ( var j = 0; j < platforms[i].typeArray.length; j++) {
					var type = platforms[i].typeArray[j].type;
					if (type != undefined) {
						var option = document.createElement("OPTION");
						option.setAttribute("value", type);
						option.setAttribute("id", counter+type+j);
						option.innerHTML = type;
						elm.appendChild(option);
						if(productTypeValue != null)
							{
								var splitValue = productTypeValue
								.split(",");
								for ( var splitcounter = 0; splitcounter < splitValue.length; splitcounter++) {
									if (type == splitValue[splitcounter])
										{
											options[incrementer] =  type;
											incrementer++;
											break;
										}
								}
								 
								
							}
					}

				}

			}
		}
		$(document.getElementById(dropDownType)).multipleSelect({
			filter : true,
			selectAll : false,
			allSelected : false,
			maxHeight : 250,
			single : false,
			placeholder : 'Select',
			position : {
				my : 'center',
				at : 'center'

			// only include the "of" property if you want to position
			// the menu against an element other than the button.
			// multiselect automatically sets "of" unless you explictly
			// pass in a value.
			}
		});
		
		$(document.getElementById(dropDownType)).multipleSelect("setSelects", options);
		/*for(var k =0; k < options.length;k++)
			{
				document.getElementById(options[k]).setAttribute("selected","selected") ;
			}*/
		if(productTypeValue == null)
			$(document.getElementById(dropDownType)).multipleSelect('uncheckAll');
		$(".ms-drop").css("width", "300px");
		$(".ms-search").css("width", "100%");
	}

	/*
	 * var product = document.getElementById('product'+counter); if(product
	 * !=null ) { document.getElementById('product'+counter).innerHTML = "";
	 * document.getElementById('items'+counter).innerHTML = ""; for(var i =0; i<
	 * platforms.length; i++) { if(platforms[i].platform == selectedOption) {
	 * product.innerHTML=""; for(var j = 0; j< platforms[i].typeArray.length;
	 * j++) { var type = platforms[i].typeArray[j].type; var option =
	 * document.createElement("OPTION"); option.setAttribute("value", type);
	 * option.innerHTML = type; product.appendChild(option); }
	 *  } } }
	 */
}

function populateDropDownValues(platform, product, title, model,
		displayFeatures, displayArea, items,definedCounter) {
	var counter = "";
	if(definedCounter == 0)
		counter = Date.now();
	else
		counter = definedCounter;
	var counters = document.getElementById('counters').value;

	if (counters == null || counters == "")
		document.getElementById('counters').value = counter;
	else
		document.getElementById('counters').value = counters + "," + counter;
	var table = document.getElementById("dynamicTable");

	var tr = document.createElement("tr");
	tr.setAttribute("height", "50px");
	tr.setAttribute("valign", "middle");
	tr.setAttribute("id", "tr" + counter);
	if (platform == 0) {
		var td = document.createElement("td");
		td.style.width = '150px';
		var select = document.createElement('select');
		getPlatFormList(select, counter,null);
		select.setAttribute("id", "platform" + counter);
		td.setAttribute("id", "platformtd" + counter);
		select.setAttribute("style", "width:90%");
		select.onchange = function() {
			platFormClicked(counter, this,null,null,null);
		};
		$('#loaderdiv').hide();
		td.appendChild(select);
		tr.appendChild(td);
		$(select).multipleSelect({
			filter : true,
			single : true,
			placeholder : "Select",
			position : {
				my : 'center',
				at : 'center'

			// only include the "of" property if you want to position
			// the menu against an element other than the button.
			// multiselect automatically sets "of" unless you explictly
			// pass in a value.
			},
			onOpen:function() {
				$(".ms-drop").css("width", "300px");
				$(".ms-search").css("width", "100%");
				
            }
		});
		
		$(select).multipleSelect('uncheckAll');
		$(".ms-drop").css("width", "300px");
		$(".ms-search").css("width", "100%");
		
	}
	if (product == 0) {
		var td = document.createElement("td");
		td.style.width = '150px';
		var select = document.createElement('select');
		select.setAttribute("style", "width:90%");
		select.setAttribute("id", "product" + counter);
		td.setAttribute("id", "producttd" + counter);
		select.onchange = function() {
			productClicked(counter, this,null);
		};
		td.appendChild(select);
		tr.appendChild(td);
		$(select).multipleSelect({
			filter : true,
			single : false,
			placeholder : "Select",
			position : {
				my : 'center',
				at : 'center'

			// only include the "of" property if you want to position
			// the menu against an element other than the button.
			// multiselect automatically sets "of" unless you explictly
			// pass in a value.
			}
		});
		//$(select).multipleSelect('uncheckAll');
		$(".ms-drop").css("width", "300px");
		$(".ms-search").css("width", "100%");
	}
	if (title == 0) {
		var td = document.createElement("td");
		td.style.width = '200px';
		var select = document.createElement('select');
		select.setAttribute("style", "width:90%");
		select.setAttribute("id", "title" + counter);
		td.setAttribute("id", "titletd" + counter);
		td.appendChild(select);
		tr.appendChild(td);
		$(select).multipleSelect({
			filter : true,
			single : false,
			placeholder : "Select",
			position : {
				my : 'center',
				at : 'center'

			// only include the "of" property if you want to position
			// the menu against an element other than the button.
			// multiselect automatically sets "of" unless you explictly
			// pass in a value.
			}
		});
		//$(select).multipleSelect('uncheckAll');
		$(".ms-drop").css("width", "300px");
		$(".ms-search").css("width", "100%");
	}
	if (model == 0) {
		var td = document.createElement("td");
		td.style.width = '200px';
		var select = document.createElement('select');
		select.setAttribute("style", "width:90%");
		select.onchange = function() {
			modelClicked(counter, this,null);
		};
		select.setAttribute("id", "model" + counter);
		td.setAttribute("id", "modeltd" + counter);
		td.appendChild(select);
		tr.appendChild(td);
		$(select).multipleSelect({
			filter : true,
			single : false,
			placeholder : "Select",
			position : {
				my : 'center',
				at : 'center'

			// only include the "of" property if you want to position
			// the menu against an element other than the button.
			// multiselect automatically sets "of" unless you explictly
			// pass in a value.
			}
		});
		//$(select).multipleSelect('uncheckAll');
		$(".ms-drop").css("width", "300px");
		$(".ms-search").css("width", "100%");
	}
	if (displayFeatures == 0) {
		var td = document.createElement("td");
		td.style.width = '200px';
		var select = document.createElement('select');
		select.setAttribute("style", "width:90%");
		select.setAttribute("id", "displayFeature" + counter);
		td.setAttribute("id", "displayFeaturetd" + counter);
		select.onchange = function() {
			displayFeatureClicked(counter, this,null);
		};
		td.appendChild(select);
		tr.appendChild(td);
		$(select).multipleSelect({
			filter : true,
			single : false,
			placeholder : "Select",
			position : {
				my : 'center',
				at : 'center'

			// only include the "of" property if you want to position
			// the menu against an element other than the button.
			// multiselect automatically sets "of" unless you explictly
			// pass in a value.
			}
		});
		//$(select).multipleSelect('uncheckAll');
		$(".ms-drop").css("width", "300px");
		$(".ms-search").css("width", "100%");
	}
	if (displayArea == 0) {
		var td = document.createElement("td");
		td.style.width = '200px';
		var select = document.createElement('select');
		select.setAttribute("style", "width:90%");
		select.setAttribute("id", "displayArea" + counter);
		td.setAttribute("id", "displayAreatd" + counter);
		select.onchange = function() {
			displayAreaClicked(counter, this,null);
		};
		td.appendChild(select);
		tr.appendChild(td);
		$(select).multipleSelect({
			filter : true,
			single : false,
			placeholder : "Select",
			position : {
				my : 'center',
				at : 'center'

			// only include the "of" property if you want to position
			// the menu against an element other than the button.
			// multiselect automatically sets "of" unless you explictly
			// pass in a value.
			}
		});
		//$(select).multipleSelect('uncheckAll');
		$(".ms-drop").css("width", "300px");
		$(".ms-search").css("width", "100%");
	}
	if (items == 0) {
		var td = document.createElement("td");
		td.style.width = '200px';
		var select = document.createElement('select');
		select.setAttribute("style", "width:90%");
		select.setAttribute("id", "items" + counter);
		select.onchange = function() {
			itemClicked(counter, this,null,product, model,displayArea);
		};
		td.setAttribute("id", "itemstd" + counter);
		td.appendChild(select);
		tr.appendChild(td);
		
		$(select).multipleSelect({
			filter : true,
			single : false,
			placeholder : "Select",
			position : {
				my : 'center',
				at : 'center'

			// only include the "of" property if you want to position
			// the menu against an element other than the button.
			// multiselect automatically sets "of" unless you explictly
			// pass in a value.
			}
		});
		
		var td1 = document.createElement("td");
		td1.style.width = '200px';
		var select1 = document.createElement('select');
		select1.setAttribute("style", "width:90%");
		select1.setAttribute("id", "title" + counter);
		
		td1.setAttribute("id", "titletd" + counter);
		td1.appendChild(select1);
		tr.appendChild(td1);
		$(select1).multipleSelect({
			filter : true,
			single : false,
			placeholder : "Select",
			position : {
				my : 'center',
				at : 'center'

			// only include the "of" property if you want to position
			// the menu against an element other than the button.
			// multiselect automatically sets "of" unless you explictly
			// pass in a value.
			}
		});
		//$(select1).multipleSelect('uncheckAll');
		$(".ms-drop").css("width", "300px");
		$(".ms-search").css("width", "100%");
	}

	var td = document.createElement("td");
	td.style.width = '150px';
	var element = document.createElement("input");
	// Assign different attributes to the element.
	element.type = 'image';
	element.src = "../images/projects/trash_tble.png"; // Really? You want the default
									// value to be the type string?
//	element.name = "AddMoreButton"; // And the name too?
	// element.setAttribute("onclick",populateDropDownValues(platform,product,title,
	// model, displayFeatures, displayArea, items));
	element.onclick = function() {
		deleterow(counter,this);
	};
	td.appendChild(element);
	tr.appendChild(td);
	table.appendChild(tr);
	// subtemplates.appendChild(table);
}



function createSurvyeBackDropDownValues(platform, product, title, model,
		displayFeatures, displayArea, items,definedCounter, platformValue,productTypeValue, itemValue, modelValue, 
		displayFeatureValue, displayAreaValue, titleValue) {
	var counter = "";
	if(definedCounter == 0)
		counter = Date.now();
	else
		counter = definedCounter;
	var counters = document.getElementById('counters').value;

	if (counters == null || counters == "")
		document.getElementById('counters').value = counter;
	else
		document.getElementById('counters').value = counters + "," + counter;
	var table = document.getElementById("dynamicTable");

	var tr = document.createElement("tr");
	tr.setAttribute("height", "50px");
	tr.setAttribute("valign", "middle");
	tr.setAttribute("id", "tr" + counter);
	var flag = false;
	if (platform == 0) {
		var td = document.createElement("td");
		td.style.width = '150px';
		var select = document.createElement('select');
		getPlatFormList(select, counter,platformValue);
		select.setAttribute("id", "platform" + counter);
		select.multiple = true;
		td.setAttribute("id", "platformtd" + counter);
		select.setAttribute("style", "width:90%");
		select.onchange = function() {
			platFormClicked(counter, this,null,null,null);
		};
		$('#loaderdiv').hide();
		td.appendChild(select);
		tr.appendChild(td);
		$(select).multipleSelect({
			filter : true,
			single : true,
			placeholder : "Platfrom",
			position : {
				my : 'center',
				at : 'center'

			// only include the "of" property if you want to position
			// the menu against an element other than the button.
			// multiselect automatically sets "of" unless you explictly
			// pass in a value.
			}
		
		});
		flag = true;
		//$(select).multipleSelect('uncheckAll');
		$(".ms-search").css("width", "100%");
	}
	if (product == 0) {
		var td = document.createElement("td");
		td.style.width = '150px';
		var select = document.createElement('select');
		select.setAttribute("style", "width:90%");
		select.setAttribute("id", "product" + counter);
		td.setAttribute("id", "producttd" + counter);
		select.onchange = function() {
			productClicked(counter, this,null);
		};
		td.appendChild(select);
		tr.appendChild(td);
		flag = true;flag = true;
	}
	if (title == 0) {
		var td = document.createElement("td");
		td.style.width = '200px';
		var select = document.createElement('select');
		select.setAttribute("style", "width:90%");
		select.setAttribute("id", "title" + counter);
		td.setAttribute("id", "titletd" + counter);
		td.appendChild(select);
		tr.appendChild(td);
		flag = true;
	}
	if (model == 0) {
		var td = document.createElement("td");
		td.style.width = '200px';
		var select = document.createElement('select');
		select.setAttribute("style", "width:90%");
		select.onchange = function() {
			modelClicked(counter, this,null);
		};
		select.setAttribute("id", "model" + counter);
		td.setAttribute("id", "modeltd" + counter);
		td.appendChild(select);
		tr.appendChild(td);
		flag = true;
	}
	if (displayFeatures == 0) {
		var td = document.createElement("td");
		td.style.width = '200px';
		var select = document.createElement('select');
		select.setAttribute("style", "width:90%");
		select.setAttribute("id", "displayFeature" + counter);
		td.setAttribute("id", "displayFeaturetd" + counter);
		select.onchange = function() {
			displayFeatureClicked(counter, this,null);
		};
		td.appendChild(select);
		tr.appendChild(td);
		flag = true;
	}
	if (displayArea == 0) {
		var td = document.createElement("td");
		td.style.width = '200px';
		var select = document.createElement('select');
		select.setAttribute("style", "width:90%");
		select.setAttribute("id", "displayArea" + counter);
		td.setAttribute("id", "displayAreatd" + counter);
		select.onchange = function() {
			displayAreaClicked(counter, this,null);
		};
		td.appendChild(select);
		tr.appendChild(td);
		flag = true;
	}
	if (items == 0) {
		var td = document.createElement("td");
		td.style.width = '200px';
		var select = document.createElement('select');
		select.setAttribute("style", "width:90%");
		select.setAttribute("id", "items" + counter);
		select.onchange = function() {
			itemClicked(counter, this,null,product, model,displayArea);
		};
		td.setAttribute("id", "itemstd" + counter);
		td.appendChild(select);
		tr.appendChild(td);
		
		var td1 = document.createElement("td");
		td1.style.width = '200px';
		var select1 = document.createElement('select');
		select1.setAttribute("style", "width:90%");
		select1.setAttribute("id", "title" + counter);
		td1.setAttribute("id", "titletd" + counter);
		td1.appendChild(select1);
		tr.appendChild(td1);
		flag = true;
	}
	if(flag)
		{
			var td = document.createElement("td");
			td.style.width = '150px';
			var element = document.createElement("input");
			// Assign different attributes to the element.
			element.type = 'image';
			element.src = "../images/projects/trash_tble.png"; // Really? You want the default
											// value to be the type string?
	//		element.name = "AddMoreButton"; // And the name too?
			// element.setAttribute("onclick",populateDropDownValues(platform,product,title,
			// model, displayFeatures, displayArea, items));
			element.onclick = function() {
				deleterow(counter,this);
			};
			td.appendChild(element);
			tr.appendChild(td);
			table.appendChild(tr);
			platFormClicked(counter, document.getElementById("platform" + counter),productTypeValue,modelValue,displayAreaValue);
			if(product == 0)
				{
					productClicked(counter, document.getElementById("product" + counter), itemValue);
					itemClicked(counter, document.getElementById("items" + counter), itemValue, product, model, displayArea, titleValue);
				}
			if(model == 0)
				{
					modelClicked(counter, document.getElementById("model" + counter),displayFeatureValue);
					displayFeatureClicked(counter, document.getElementById("displayFeature" + counter),itemValue);
					itemClicked(counter, document.getElementById("items" + counter), itemValue, product, model, displayArea, titleValue);
				}
			if(displayArea == 0)
				{
					displayAreaClicked(counter, document.getElementById("displayArea" + counter), itemValue);
					itemClicked(counter, document.getElementById("items" + counter), itemValue, product, model, displayArea, titleValue);
				}
		}
	
	
	// subtemplates.appendChild(table);
}

function deletedropdown(type,counter)
{
	var select = document.getElementById(type+counter);
	if(select!=null)
		{
			/*for (var i=0;i<select.length;  i++) {
				 select.remove(i);
			}
*/		select.setAttribute("style", "display:none");
		//document.getElementById(type+"td"+counter).setAttribute("style", "display:none");
		}
	
}
function deleterow(counter,select)
	{
		deletedropdown('platform',counter);
		deletedropdown('product',counter);
		deletedropdown('title',counter);
		deletedropdown('model',counter);
		deletedropdown('displayFeature',counter);
		deletedropdown('displayArea',counter);
		deletedropdown('items',counter);
		select.setAttribute("style", "display:none");
		document.getElementById("tr"+counter).setAttribute("style", "display:none");
	}

function deleteQuestion(questionId) 
{
	$('#loaderdiv').show();
	jConfirm('Are you sure you want to delete the question ' +questionId +' ?', 'Confirm Question Delete', function(r) 
	{
		if(r == true) 
		{
			$.ajax({
				type : "POST",
				dataType : 'json',
				data : {
					"requestType" : "deleteQuestion",
					"id" : questionId,
					"uncommitids" : uncommitids
				},

				url : "../CreateSurveyServlet",
				headers : {
					"cache-control" : "no-cache"
				},
				success : function(data, textStatus) {
					if (data.msg == "Session Expired") {
						document.location.href = "./SessionExpiredLogout.html";
					}
					$('#loaderdiv').hide();
					questionList = data.msg.questionList;
					populateSurveyQuestionTable(questionList);
					// $('#loaderdiv').hide();
				},
				error : function(xhr, textStatus, errorThrown) {
					save = "false";
					errorMessage = "Unable to save Dashboard";
					$('#loaderdiv').hide();
					//
				}
			});
		}
		$('#loaderdiv').hide();
	});	
	
}

function deleteAllQuestion() {
	if (editFlag == true) {
		uncommitids = "";
		$('#loaderdiv').hide();
		surveyList();
		return;
	}
	$('#loaderdiv').show();
	editFlag = "";
	$.ajax({
		type : "POST",
		dataType : 'json',
		data : {
			"requestType" : "deleteAllQuestions",
			"uncommitids" : uncommitids
		},

		url : "../CreateSurveyServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			/*
			 * if(data.msg == "Session Expired"){
			 * document.location.href="./SessionExpiredLogout.html"; }
			 */
			uncommitids = "";
			surveyList();
			$('#loaderdiv').hide();
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			uncommitids = "";
			surveyList();
			$('#loaderdiv').hide();
			//
		}
	});

}

function getQuestionDetails(questionId, usedFlag) {
	$('#loaderdiv').show();
	$.ajax({
		type : "POST",
		dataType : 'json',
		data : {
			"requestType" : "getQuestionDetails",
			"questionId" : questionId
		},

		url : "../CreateTemplateServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if (data.msg == "Session Expired") {
				document.location.href = "./SessionExpiredLogout.html";
			}
			var questionDTO = data.msg;
			populatQuestionDetails(questionDTO);
			$('#loaderdiv').hide();
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			$('#loaderdiv').hide();

		}
	});
}

function populatQuestionDetails(questionDTO) {

	if(statusPublishedFlag == 1)
		{
			//document.getElementById('question').disabled = true;
			//document.getElementById('reportingTags').disabled = true;
			//document.getElementById('responseType').disabled = true;
			//document.getElementById('lov').disabled = true;
			//document.getElementById('rad1').disabled = true;
			//document.getElementById('rad2').disabled = true;
		}
	document.getElementById('question').value = questionDTO.question;
	var mandatories = document.getElementsByName('ismandatory');
	document.getElementById('lov').value = questionDTO.lov;
	questionId = questionDTO.questionId;
	document.getElementById('lovdisplay').setAttribute("style", "display:none");
	document.getElementById('help').setAttribute("style", "display:none");
	document.getElementById('maxAllowedImages').setAttribute("style", "display:none");
	//document.getElementById('allowedImages').value = questionDTO.allowedImages;
	 document.getElementById('resolution').setAttribute("style", "display:none");
	if (questionDTO.responseType == "SINGLE")
		{
			if(questionDTO.lov == "No;Yes")
			{
				document.getElementById('YESNO').selected = true;
			}else
			{
				document.getElementById('SINGLE').selected = true;		
			}
			//document.getElementById('SINGLE').selected = true;
			document.getElementById('lovdisplay').setAttribute("style", "display:inline");
			document.getElementById('help').setAttribute("style", "display:inline");
		}
	else if (questionDTO.responseType == "MULTIPLE")
		{
			document.getElementById('MULTIPLE').selected = true;
			document.getElementById('lovdisplay').setAttribute("style", "display:inline");
			document.getElementById('help').setAttribute("style", "display:inline");
		}
	else if (questionDTO.responseType == "FLOAT")
		document.getElementById('FLOAT').selected = true;
	else if (questionDTO.responseType == "NUMBER")
		document.getElementById('NUMBER').selected = true;
	else if (questionDTO.responseType == "EMAIL")
		document.getElementById('EMAIL').selected = true;
	else if (questionDTO.responseType == "TEXT")
		document.getElementById('TEXT').selected = true;
	else if (questionDTO.responseType == "TEXTCONTROL")
		document.getElementById('TEXTCONTROL').selected = true;
	else if (questionDTO.responseType == "CAMERA")
		{
		document.getElementById('CAMERA').selected = true;
	    document.getElementById('maxAllowedImages').setAttribute("style", "display:inline");
	    document.getElementById('resolution').setAttribute("style", "display:inline");
		}
	else if (questionDTO.responseType == "DATE")
		document.getElementById('DATE').selected = true;
	
	loadListOfResolution();
	if (questionDTO.resolutionType == "High" ) {
		document.getElementById('High').selected = true;
	} 
	else if (questionDTO.resolutionType == "Low" )
	{
		document.getElementById('Low').selected = true;
	}
	
	loadListOfNoOfPictures();
	if (questionDTO.allowedImages == "1" ) {
		document.getElementById('1').selected = true;
	} 
	else if (questionDTO.allowedImages == "2" )
	{
		document.getElementById('2').selected = true;
	}
	else if (questionDTO.allowedImages == "3" )
	{
		document.getElementById('3').selected = true;
	}
	else if (questionDTO.allowedImages == "4" )
	{
		document.getElementById('4').selected = true;
	}
	else if (questionDTO.allowedImages == "5" )
	{
		document.getElementById('5').selected = true;
	}
	
	if (questionDTO.isMandatory == "0" || questionDTO.isMandatory == 0) {
		mandatories[0].checked = true;
		mandatories[1].checked = false;
	} else {
		mandatories[1].checked = true;
		mandatories[0].checked = false;
	}

	var visiblities = document.getElementsByName('visiblity');
	if (questionDTO.visiblity == "0" || questionDTO.visiblity == 0) {
		visiblities[0].checked = true;
		visiblities[1].checked = false;
		visiblities[2].checked = false;
	}

	else if (questionDTO.visiblity == "1" || questionDTO.visiblity == 1) {
		visiblities[0].checked = false;
		visiblities[1].checked = true;
		visiblities[2].checked = false;
	} else {
		visiblities[0].checked = false;
		visiblities[1].checked = false;
		visiblities[2].checked = true;
	}
	
	loadListOfOperationNames();
	if (questionDTO.operationName == "equal")
		document.getElementById('equal').selected = true;
	else if (questionDTO.operationName == "greaterorequal")
		document.getElementById('greaterorequal').selected = true;
	else if (questionDTO.operationName == "greater")
		document.getElementById('greater').selected = true;
	else if (questionDTO.operationName == "lessorequal")
		document.getElementById('lessorequal').selected = true;
	else if (questionDTO.operationName == "less")
		document.getElementById('less').selected = true;
	else if (questionDTO.operationName == "in")
		document.getElementById('in').selected = true;
	else if (questionDTO.operationName == "notin")
		document.getElementById('notin').selected = true;
	
	document.getElementById('parentquestion').innerHTML = "";
	//document.getElementById('parentquesvalue').innerHTML = "";
	for ( var i = 0; i < questionList.length; i++) {
		if (questionList[i].questionId != questionId && (questionList[i].responseType == "SINGLE" || questionList[i].responseType == "MULTIPLE" || questionList[i].responseType == "NUMBER" || questionList[i].responseType == "FLOAT" || questionList[i].responseType == "TEXT" || questionList[i].responseType == "DATE") ) {
			var option1 = document.createElement("OPTION");
			option1.setAttribute("value", questionList[i].questionId);
			option1.setAttribute("id", questionList[i].questionId);
			option1.innerHTML = questionList[i].questionId;
			document.getElementById('parentquestion').appendChild(option1);

		}

	}
	if (questionDTO.parentQuestion != "") {
		if (document.getElementById(questionDTO.parentQuestion) != null
				&& document.getElementById(questionDTO.parentQuestion) != undefined)
			document.getElementById(questionDTO.parentQuestion).selected = true;
	}
	populateanswer();
	/*if (questionDTO.parentQuestionValue != "") {
		document.getElementById('parentquesvalue').value = questionDTO.parentQuestionValue;
	} else {
		document.getElementById('parentquesvalue').value = "";
	}*/
	if(questionDTO.parentQuestionValue != null && questionDTO.parentQuestionValue!= "")
		{
			var splitValue = questionDTO.parentQuestionValue.split(";");
			if (selectedQuestionResponseType == "SINGLE" || selectedQuestionResponseType == "MULTIPLE"){
				$(document.getElementById('parentquesvalue')).multipleSelect("setSelects", splitValue);
			}else
			document.getElementById('parentquesvalueTextBox').value = questionDTO.parentQuestionValue ;			
		}
	
	if(questionDTO.reportingTag != null && !questionDTO.reportingTag == "" ){
		$(document.getElementById('reportingTags')).multipleSelect("setSelects", [questionDTO.reportingTag]);
	}
	else{
		$(document.getElementById('reportingTags')).multipleSelect('uncheckAll');
	}
	if(questionDTO.productTag != null && !questionDTO.productTag == ""){
		$(document.getElementById('productTags')).multipleSelect("setSelects", [questionDTO.productTag]);
	}
	else{
		$(document.getElementById('productTags')).multipleSelect('uncheckAll');
	}
		
	
	/*
	 * var option2 = document.createElement("OPTION");
	 * option2.setAttribute("value","");
	 * 
	 * option2.innerHTML = ""; //option2.setAttribute("selected",selected);
	 * document.getElementById('parentquestion').appendChild(option2);
	 */
	$('#loaderdiv').hide();
}

function saveQuestion(type) {
	updateQuestion(type);

}

function updateQuestion(type) {
	$('#loaderdiv').show();
	var requestType = "";
	if (questionId == "") {
		requestType = "insertQuestion";
	} else {
		requestType = "updateQuestion";
	}
	var question = document.getElementById('question').value;
	var mandatories = document.getElementsByName('ismandatory');
	var isMandatory = "";
	for ( var i = 0, length = mandatories.length; i < length; i++) {
		if (mandatories[i].checked) {
			// do whatever you want with the checked radio
			isMandatory = mandatories[i].value;

			// only one radio can be logically checked, don't check the rest
			break;
		}
	}

	var visiblities = document.getElementsByName('visiblity');
	var visiblity = "";
	for ( var i = 0, length = visiblities.length; i < length; i++) {
		if (visiblities[i].checked) {
			// do whatever you want with the checked radio
			visiblity = visiblities[i].value;

			// only one radio can be logically checked, don't check the rest
			break;
		}
	}

	var parentQuestion = document.getElementById('parentquestion').value;
	var parentQuestionValue = "";
	if ( selectedQuestionResponseType == "SINGLE" || selectedQuestionResponseType == "MULTIPLE" || selectedQuestionResponseType == "YESNO"){
    parentQuestionValue = document.getElementById('parentquesvalue').value;
	parentQuestionValue = $('#parentquesvalue').multipleSelect("getSelects").toString();
	}else
	parentQuestionValue = document.getElementById('parentquesvalueTextBox').value;	
	// tags
	var reportingTag = document.getElementById('reportingTags').value;
	var productTag = document.getElementById('productTags').value;
	
	var responseType = document.getElementById('responseType').value;
	var lov = "";
	var allowedImages = "";
	var resolutionType = "";
	if (responseType == "SINGLE" || responseType == "MULTIPLE" || responseType == "YESNO") {
		lov = document.getElementById('lov').value;
		
		if(responseType ==  "YESNO")
			responseType = "SINGLE";
	}
	if (responseType == "CAMERA"){
		allowedImages = document.getElementById('allowedImages').value;
		resolutionType = document.getElementById('resolutionType').value;
	}
	if (question == "") {
		jAlert('Please Enter Question Name ', 'Warning');
		$('#loaderdiv').hide();
		return;
	}
	if (responseType == "") {
		jAlert('Please Select Response Type', 'Warning');
		$('#loaderdiv').hide();
		return;
	}
	if(type == 0)
		surveyId = "";
	else
		templateId = "";
	
	/*if(requestType == "insertQuestion" && statusPublishedFlag == 1)
		{
			jAlert('Cannot modify a published Survey', 'Warning');
			$('#loaderdiv').hide();
			return;
		}*/
	
	if(uncommitids != null && undefined != uncommitids && uncommitids != "")
	{
		var ids = "";		
		uncommitids = uncommitids.toString().replace(/&/g, ':`:');		
		var IdsArray = uncommitids.split(",");
		for (var i = 0; i < IdsArray.length; i++)
		{
			var id = IdsArray[i].toString();
			if(id.indexOf(":`:") > -1) {
				id = IdsArray[i].substring(0, IdsArray[i].indexOf(":`:")); 
			}
			
			if(ids == "") {
				ids = id;
			} else {
				ids = ids+','+id;
			}
		}
		uncommitids = ids;	
	}	
	
	var operationName = document.getElementById('operationName').value;
	
	$.ajax({
		type : "POST",
		dataType : 'json',
		data : {
			"requestType" : requestType,
			"question" : question,
			"ismandatory" : isMandatory,
			"visiblity" : visiblity,
			"parentquestion" : parentQuestion,
			"parentquesvalue" : parentQuestionValue,
			"responseType" : responseType,
			"lov" : lov,
			"allowedImages" : allowedImages,
			"resolutionType" : resolutionType,
			"uncommitids" : uncommitids,
			"questionId" : questionId,
			"surveyId" : surveyId,
			"templateId" : templateId,

			"operationName" : operationName,
			"productTag" : productTag,
			"reportingTag" : reportingTag
		},
		url : "../CreateSurveyServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if (data.msg == "Session Expired") {
				document.location.href = "./SessionExpiredLogout.html";
			}
			$(document.getElementById('reportingTags')).multipleSelect('uncheckAll');
			$(document.getElementById('productTags')).multipleSelect('uncheckAll');
			questionList = data.msg.questionList;
			populateSurveyQuestionTable(questionList);
			// $('#loaderdiv').hide();

		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			$('#loaderdiv').hide();

		}
	});

}

function clearQuestion() {
	$(document.getElementById('reportingTags')).multipleSelect('uncheckAll');
	
	document.getElementById('question').value = "";
	questionId = "";
	var mandatories = document.getElementsByName('ismandatory');
	document.getElementById('lov').value = "";
	questionId = "";
	if(document.getElementById('Select') !=null )
		document.getElementById('Select').selected = true;
	document.getElementById('lovdisplay').setAttribute("style", "display:none");
	document.getElementById('help').setAttribute("style", "display:none");
	document.getElementById('maxAllowedImages').setAttribute("style", "display:none");
	document.getElementById('allowedImages').value = "";
	document.getElementById('resolution').setAttribute("style", "display:none");
	//$(document.getElementById('resolution')).multipleSelect('uncheckAll');
	
	mandatories[0].checked = true;
	mandatories[1].checked = false;

	var visiblities = document.getElementsByName('visiblity');
	visiblities[0].checked = true;
	visiblities[1].checked = false;
	visiblities[2].checked = false;

	document.getElementById('parentquestion').innerHTML = "";
	document.getElementById('parentquesvalue').innerHTML = "";
	document.getElementById('parentquesvalueTextBox').value = "";
	document.getElementById('operationName').value = "in";
	for ( var i = 0; i < questionList.length; i++) {

		{
			if( questionList[i].responseType == "SINGLE" ||  questionList[i].responseType == "MULTIPLE" || questionList[i].responseType == "YESNO" || questionList[i].responseType == "FLOAT" || questionList[i].responseType == "NUMBER" || questionList[i].responseType == "TEXT" || questionList[i].responseType == "DATE"){
				var option1 = document.createElement("OPTION");
				option1.setAttribute("value", questionList[i].questionId);
				option1.setAttribute("id", questionList[i].questionId);
				option1.innerHTML = questionList[i].questionId;
				document.getElementById('parentquestion').appendChild(option1);
			}

		}
	}
	populateanswer();
	//document.getElementById('parentquesvalue').value = "";
	//document.getElementById('reportingTags').value = "";

	/*document.getElementById('placement').checked = false;
	document.getElementById('engaged').checked = false;
	document.getElementById('content').checked = false;
	document.getElementById('funded').checked = false;
	document.getElementById('trained').checked = false;
	document.getElementById('demos').checked = false;
	document.getElementById('items').checked = false;*/
	
	
}

function updateSurvey(statusFlag) {
	//editFlag = false;
	if(statusFlag == 1)

		$('#loaderdiv').show();	

	
	if(uncommitids != null && undefined != uncommitids && uncommitids != "")
	{
		var ids = "";		
		uncommitids = uncommitids.toString().replace(/&/g, ':`:');		
		var IdsArray = uncommitids.split(",");
		for (var i = 0; i < IdsArray.length; i++)
		{
			var id = IdsArray[i].toString();
			if(id.indexOf(":`:") > -1) {
				id = IdsArray[i].substring(0, IdsArray[i].indexOf(":`:")); 
			}
			
			if(ids == "") {
				ids = id;
			} else {
				ids = ids+','+id;
			}
		}
		uncommitids = ids;	
	}		
	
	if(questionOrder != null && undefined != questionOrder && questionOrder != "")
	{
		var ids = "";
		questionOrder = questionOrder.toString().replace(/&/g, ':`:');		
		var IdsArray = questionOrder.split(",");
		for (var i = 0; i < IdsArray.length; i++)
		{
			var id = IdsArray[i].toString();
			if(id.indexOf(":`:") > -1) {				
				id = IdsArray[i].substring(0, IdsArray[i].indexOf(":`:"))+IdsArray[i].substring(IdsArray[i].lastIndexOf("_"));				
			}
			
			if(ids == "") {
				ids = id;
			} else {
				ids = ids+','+id;
			}
		}		
		questionOrder = ids;	
	}
	

	$.ajax({
		type : "POST",
		dataType : 'json',
		data : {
			"requestType" : "updateSurvey",
			"surveyName" : surveyName,
			"startDate" : startDate,
			"endDate" : endDate,
			"comments" : comments,
			"uncommitids" : uncommitids,
			"surveyId" : surveyId,
			"questionOrder" : questionOrder,
			"statusFlag" : statusFlag,
			"dmCheck" : dmCheck
		},

		url : "../CreateSurveyServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if (data.msg == "Session Expired") {
				document.location.href = "./SessionExpiredLogout.html";
			}
			//$('#loaderdiv').hide();
			if (statusFlag == 1) {
				jAlert('Survey Saved Successfully', 'Warning');
				surveyList();
				$('#loaderdiv').hide();
			}
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			$('#loaderdiv').hide();
			jAlert('Survey Updation Failed', 'Warning');
			surveyList();

		}
	});
}

function saveSurvey(statusFlag) {
	$('#loaderdiv').show();
	questionId = "";
	if (editFlag == true) {
		updateSurvey();
		editFlag = true;
		return;
	}
	$.ajax({
		type : "POST",
		dataType : 'json',
		data : {
			"requestType" : "saveSurvey",
			"surveyName" : surveyName,
			"startDate" : startDate,
			"endDate" : endDate,
			"comments" : comments,
			"uncommitids" : uncommitids,
			"templateId" : templateId,
			"questionOrder" : questionOrder,
			"statusFlag" : statusFlag,
			"dmCheck" : dmCheck
		},

		url : "../CreateSurveyServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if (data.msg == "Session Expired") {
				document.location.href = "./SessionExpiredLogout.html";
			}
			surveyId = data.msg.surveyId;
			$('#loaderdiv').hide();
			if (statusFlag == 1) {
				jAlert('Survey Saved Successfully', 'Warning');
				surveyList();
			}
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			$('#loaderdiv').hide();
			jAlert('Unable to Save Survey', 'Warning');
			surveyList();

		}
	});

}

function createSurveyPreview() {
	$('#loaderdiv').hide();
	if(editFlag == true )
		showDBAndPageTitleOnTopOfReports("Surveys","Edit Survey","");
	else
		showDBAndPageTitleOnTopOfReports("Surveys","Create New Survey","");
	$("#data")
			.load(
					"create_Survey_Step_3.html",
					function() {
						var survey = document.getElementById('survey');
						var label = document.createElement("LABEL");
						label.setAttribute("value", surveyName);
						label.innerHTML = surveyName;
						document.getElementById('surveyName')
								.appendChild(label);
						 label = document.createElement("LABEL");
						label.setAttribute("value", startDate);
						label.innerHTML = startDate;
						document.getElementById('startDate')
								.appendChild(label);
						
						 label = document.createElement("LABEL");
							label.setAttribute("value", endDate);
							label.innerHTML = endDate;
							document.getElementById('endDate')
									.appendChild(label);
						var label1 = document.createElement("LABEL");
						label1.setAttribute("value", comments);
						label1.innerHTML = comments;
						document.getElementById('comments').appendChild(label1);
						var table = document.createElement('table');
						table.setAttribute("style", " width :100%");
						
						for ( var i = 0; i < questionList.length; i++) {
							var tr = document.createElement('tr');

							//tr.setAttribute("style","margin-bottom:10px;");
							tr.setAttribute("height","30px;");
							var td = document.createElement('td');
							td.setAttribute("colspan","2");
							//td.setAttribute("style","margin-bottom:10px; width :60%");
							var div = document.createElement("div"); 
							//div.setAttribute("style","margin-bottom:20px; width :60%");
							var label = document.createElement('label');
							label.setAttribute("value",
									questionList[i].question);
							label.innerHTML = questionList[i].question;
							label.setAttribute("style",
									"font-style: normal; font-weight: bold;");
							div.appendChild(label);
							
							var hiddenIndicatorImg = "";
							
							if(questionList[i].visibility == 1) {
								hiddenIndicatorImg	=	"&nbsp;&nbsp;&nbsp;<img title='Hidden' src='../images/home/hidden_icon.png' width='32px' height='32px' />";
							}
							else if(questionList[i].visibility == 2) {
								hiddenIndicatorImg	=	"&nbsp;&nbsp;&nbsp;<img title='Conditional Hidden' src='../images/home/hidden_icon_condition.png' width='32px' height='32px' />";
							}
							
							var span = document.createElement("span");
							span.innerHTML	=	hiddenIndicatorImg;
							div.appendChild(span);
							
							td.appendChild(div);
							tr.appendChild(td);
							
							var isMandatory = "";
                            //var divMandatory = document.createElement("div");
							
							if(questionList[i].isMandatory == 0 || questionList[i].isMandatory =="0") {
								isMandatory	=	"&nbsp;&nbsp;&nbsp;<img title='Mandatory' src='../images/projects/Check_Icon_16p.png' width='15px' height='15px' />";
							}
							else  {
								isMandatory	=	"&nbsp;&nbsp;&nbsp;<img title='Not Mandatory' src='../images/projects/cancel_1.png' width='15px' height='15px' />";
							}

							var span1 = document.createElement("span");
							span1.innerHTML	=	isMandatory;
							div.appendChild(span1);
							td.appendChild(div);
							tr.appendChild(td);
							
							var tr1 = document.createElement("tr");
							tr1.setAttribute("height","40px;");
							tr1.setAttribute("valign","top");
							if (questionList[i].responseType == "MULTIPLE") {
								
								if (questionList[i].lov != undefined
										&& questionList[i].lov != "") {
									
									var td2 = document.createElement("td");
									td2.setAttribute("style","padding-left:5px");
									var ids = questionList[i].lov.split(";");
									
									for ( var k = 0; k < ids.length; k++) {
										
										var div = document.createElement("div");
										if(k%2 ==0)
										div.setAttribute("style","min-width:150px;float:left");
										else
										div.setAttribute("style","min-width:150px;");
										
										
										var label = document.createElement('label');
										label.setAttribute("value", ids[k]);
										label.innerHTML = ids[k];
										label.setAttribute("style", "padding:5px; font-weight: normal;");
										 var input = document.createElement('input');
									        input.type = 'checkbox';
									        input.value = ids[k];
									        input.setAttribute("style", "padding:5px;");
										/*var option = document
												.createElement('option');
										option.setAttribute("value", ids[k]);
										option.innerHTML = ids[k];*/
										div.appendChild(input);
										div.appendChild(label);
										td2.appendChild(div);
										tr1.appendChild(td2);
									}
									
									//div.appendChild(select);
									//div.setAttribute("style", "float: left;margin-right:5px;");
									
								
								}
								
								
								table.appendChild(tr);
								table.appendChild(tr1);
							} 
							else if (questionList[i].responseType == "SINGLE") {
							if (questionList[i].lov != undefined
									&& questionList[i].lov != "") {
								var ids = questionList[i].lov.split(";");
								var td2 = document.createElement("td");
								td2.setAttribute("style","padding-left:5px");
								for ( var k = 0; k < ids.length; k++) {
									
									var divnew = document.createElement("div");
									if(k%2 ==0)
									divnew.setAttribute("style","min-width:150px;float:left");
									else
									divnew.setAttribute("style","min-width:150px;");
									
									var label = document
											.createElement('label');
									label.setAttribute("value", ids[k]);
									label.innerHTML = ids[k];
									label.setAttribute("style","font-style: normal; font-weight: normal;padding:5px;");
									var checkbox = document.createElement('input');
									checkbox.type = "radio"; 
									checkbox.setAttribute('name', questionList[i].lov);
									checkbox.setAttribute("style","padding:5px;");
									divnew.appendChild(checkbox);
									divnew.appendChild(label);
									
									td2.appendChild(divnew);
									
									
									
								}
								//tr1.appendChild(td2);
								tr1.appendChild(td2);
								table.appendChild(tr);
								table.appendChild(tr1);
								
							}
						}
							else if (questionList[i].responseType == "TEXT"
									|| questionList[i].responseType == "FLOAT"
									|| questionList[i].responseType == "NUMBER"
									|| questionList[i].responseType == "EMAIL"
									) {

								var td2 = document.createElement("td");
								td2.setAttribute("style","padding-left:5px");
								var select = document.createElement('input');
								select.type = 'text';
								select.setAttribute("style","width: 165px;background-color: white");
								var div = document.createElement("div");
								/*div
										.setAttribute("style",
												"margin-bottom:20px;");*/
								div.appendChild(select);
								td2.appendChild(div);
								tr1.appendChild(td2);
								table.appendChild(tr);
								table.appendChild(tr1);

							} else if (questionList[i].responseType == "DATE") {

								var td2 = document.createElement("td");
								td2.setAttribute("style","padding-left:5px");
								var select = document.createElement('input');
								select.setAttribute("class", "wbDatePicker");
								select.setAttribute("style","width: 165px;background-color: white");
								var div = document.createElement("div");
								/*div
										.setAttribute("style",
												"margin-bottom:20px;");*/
								div.appendChild(select);
								td2.appendChild(div);
								tr1.appendChild(td2);
								table.appendChild(tr);
								table.appendChild(tr1);

							} else if (questionList[i].responseType == "CAMERA") {

								var td2 = document.createElement("td");
								td2.setAttribute("style","padding-left:3px");
								var select = document.createElement('input');
								select.setAttribute("type", "file");
								select.setAttribute("style", "height: 30px;padding-bottom: 10px;padding-top:0px;");
								var div = document.createElement("div");
								div.appendChild(select);
								td2.appendChild(div);
								tr1.appendChild(td2);
								table.appendChild(tr);
								table.appendChild(tr1);

							}else {

								var td2 = document.createElement("td");
								td2.setAttribute("style","padding-left:5px");
								var select = document.createElement('textarea');
								// select.type = 'textarea';
								var div = document.createElement("div");
								/*div
										.setAttribute("style",
												"margin-bottom:20px;");*/
								div.appendChild(select);
								td2.appendChild(div);
								tr1.appendChild(td2);
								table.appendChild(tr);
								table.appendChild(tr1);
								
								

							}

							// table.appendChild(tr1);
							// table.appendChild(tr2);
                           
						}

						document.getElementById('survey').appendChild(table);

						$('.wbDatePicker').datepickerWB({
							autoclose : true
						});

					});
}

function clearQuestions() {

	$.ajax({
		type : "POST",
		dataType : 'json',
		data : {
			"requestType" : "clear",
			"uncommitids" : uncommitids
		},

		url : "../CreateTemplateServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if (data.msg == "Session Expired") {
				document.location.href = "./SessionExpiredLogout.html";
			}

		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";

		}
	});
}

function saveTemplate(flag) {
	$('#loaderdiv').show();
	var requestType = "updateTemplate";
	var deleteQids = "";
	var templateId = 0;
	if (flag == 0) {
		requestType = "addTemplate";

	} else {
		templateId = document.getElementById('templateId').value;
		if (document.getElementById("deleteQids") != null)
			deleteQids = document.getElementById("deleteQids").value;

	}
	var templateName = document.getElementById('name').value;
	if (templateName == null || templateName == "") {
		jAlert('Please enter template name', 'Warning');
		$('#loaderdiv').hide();
		return;
	}
	var ProductType = false;
	var Model = false;
	var DisplayFeature = false;
	var DisplayArea = false;
	var Platform = false;
	var Item = false;
	var Title = false;

	if (document.getElementById('producthirearchy').value == "Product") {
		Platform = true;
		ProductType = true;
		Item = true;
	} else if (document.getElementById('producthirearchy').value == "Display") {
		Platform = true;
		DisplayArea = true;
		Item = true;
	} else {
		Platform = true;
		Model = true;
		DisplayFeature = true;
		Item = true;
	}
	$.ajax({
		type : "GET",
		dataType : 'json',
		data : {
			"requestType" : requestType,
			"templateName" : templateName,
			"Platform" : Platform,
			"Item" : Item,
			"Title" : Title,
			"ProductType" : ProductType,
			"Model" : Model,
			"DisplayFeature" : DisplayFeature,
			"DisplayArea" : DisplayArea,
			"templateId" : templateId,
			"uncommitids" : uncommitids,
			"deleteQids" : deleteQids,
			"questionOrder" : questionOrder
		},
		url : "../CreateTemplateServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if (data.msg == "Session Expired") {
				document.location.href = "./SessionExpiredLogout.html";
			}
			$('#loaderdiv').hide();
			if (flag == 0) {
				jAlert('Template Created Successfully', 'Warning');
				document.getElementById("uncommitids").value = "";
			} else
				jAlert('Template Update Successfully', 'Warning');
			
			renderTemplateList();
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";

		}
	});
}

function onEditTemplateCancel() {
	$('#loaderdiv').show();
	$.ajax({
		type : "POST",
		dataType : 'json',
		data : {
			"requestType" : "deleteUnSavedQuestion",
			"id" : uncommitids,
			"templateId" : document.getElementById('templateId').value
		},

		url : "../CreateTemplateServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if (data.msg == "Session Expired") {
				document.location.href = "./SessionExpiredLogout.html";
			}
			renderTemplateList();
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";

		}
	});
}

function selectOptions() {
	var value = document.getElementById('producthirearchy').options[document
			.getElementById('producthirearchy').selectedIndex].value;
	if (value == "Interactive") {
		document.getElementById('keywords').setAttribute("value",
				"Keywords :platform, :model, :displayFeature, :parts, :title");
		document.getElementById('keywords').innerHTML = "Keywords :platform, :model, :displayFeature, :parts, :title";
	} else if (value == "Product") {
		document.getElementById('keywords').setAttribute("value",
				"Keywords :platform, :productType, :product, :title");
		document.getElementById('keywords').innerHTML = "Keywords :platform, :productType,:product, :title";
	} else {
		document.getElementById('keywords').setAttribute("value",
				"Keywords :platform, :displayArea, :promo, :title");
		document.getElementById('keywords').innerHTML = "Keywords :platform, :displayArea, :promo, :title";
	}
}

function clearSurveyFilters() {
	sessionStorage.setItem("nameSearch", "");
	sessionStorage.setItem("questionlikeSearch", "");
	sessionStorage.setItem("startCreationSearch", "");
	sessionStorage.setItem("endCreationSearch","");
	
	document.getElementById('created').checked = true;
	document.getElementById('closed').checked = false;
	document.getElementById('name').value = "";
	document.getElementById('questionlike').value = "";
	//document.getElementById('startActive').value = "";
	//document.getElementById('endActive').value = "";
	document.getElementById('startCreation').value = "";
	document.getElementById('endCreation').value = "";
	//onSearchSurveyList();

}

function copySurveyPopup()
{
	 $( "#dialog" ).dialog({
		 resizable: false,
		 height:500,
		 width:800,
		 modal: true,
		 open: function(event, ui) { $(".ui-dialog-titlebar-close").hide();
		 $(document.getElementById('copysurveyDropDown')).multipleSelect('uncheckAll');},
		 buttons: [
		           {
		               text: "Cancel",
		               "class": 'btn',
		               "style": 'background-color:#FFFFFF;height:35px;color:#000000;font-family: helvetica;font-weight: bold;text-decoration:underline;border:0px;outline: 0px;',
		               click: function() {
		            	   $( this ).dialog( "close" );
		               }
		           },
		           {
		               text: "Copy Survey",
		               "class": 'btn',
		               "style": 'background-color:#0770FF;height:35px;color:#FFFFFF;font-family: helvetica;font-weight: bold;',
		               click: function() {
		            	   surveyCopy();
		            	  // $( this ).dialog( "close" );
		            	   $("#dialog").dialog('destroy').remove();
		               }
		           }
		       ]
		 });
}

function surveyCopy()
{
	//var copySurveyId =  $("select").multipleSelect("getSelects")[0];
	var copySurveyId =  $(document.getElementById('copysurveyDropDown')).multipleSelect("getSelects")[0];
	//var copySurveyId = document.getElementById('copysurveyDropDown').value;
	if(copySurveyId != null && copySurveyId !="" && copySurveyId!= undefined)
		{

			$('#loaderdiv').show();
			$.ajax({
				type : "POST",
				dataType : 'json',
				async : true,
				url : "../SurveyServlet",
				headers : {
					"cache-control" : "no-cache"
				},
				 data: {
					   "surveyId" : copySurveyId,
					   "requestType" : "copySurvey"
					  },
				success : function(data, textStatus) 
				{
					//assignStoresLoading(data.projectId.projectId);
					/*projectId = data.projectId;
					document.getElementById('projectIdHidden').value = data.projectId;
					assignStores();*/
					 //$( "#dialog" ).dialog( "close" );
					$("#dialog").dialog('destroy').remove()
					 if(data.surveyId == 0 )
						 {
						 	jAlert('Copy Survey Failed', 'Warning');
						 	surveyList();
						 }
					 else
						 {
						 	
						 	editSurvey(data.msg.surveyId);
						 }
					//$('#loaderdiv').hide();
				},
				error : function(xhr, textStatus, errorThrown) {
					//save = "false";
					//errorMessage = "<table style='width:100%; height:100%;background-color:#fff; border-radius:15px;'><tr><td styel='width:100%; height:100%;' align='center' valign='center'><span style='color:red'>Sorry, Requested action cannot be performed.</span></td></tr></table>";
					alert("fail...");
					//document.getElementById('data').innerHTML = errorMessage;
					//displayMsg();
				}
			});
		
	
	
		}
	else
	{
		jAlert('Please select a survey to copy', 'Warning');
	}
}


function loadDropDownListForCopySurvey(listValues)
{
	var dropDownType = 'copysurveyDropDown';
	var elm = document.getElementById(dropDownType);
	$(elm).empty();
	var selectOption = document.createElement("OPTION");
	selectOption.setAttribute("value", "");
	selectOption.innerHTML = "All";
	/*if(selectedOperator == '' || selectedOperator == null){
		selectOption.setAttribute("selected", "yes");
	}*/
	//elm.appendChild(selectOption);
	//elm.onchange = function (){saveColumnActionConditionProperty(this, "OPERATION_NAME", conditionId);};
	
	//var valueArr = conditionalFmtOperators.split(',');		

	for(var i=0;i<listValues.length;i++){
		var option = document.createElement("OPTION");
		
		option.setAttribute("value", listValues[i].id);
		option.innerHTML = listValues[i].name;
		elm.appendChild(option);
	}

	
	$(document.getElementById(dropDownType)).multipleSelect({
        filter: true,
        selectAll: false,
        allSelected: false,
        maxHeight: 250,
        single: true,
        placeholder:  'Select Survey',
        position: {
            my: 'center',
            at: 'center'
            
           // only include the "of" property if you want to position
           // the menu against an element other than the button.
           // multiselect automatically sets "of" unless you explictly
           // pass in a value.
         }
    });
	firstTime = false;
	$(document.getElementById(dropDownType)).multipleSelect('uncheckAll');
	$(".ms-search").css("width","100%"); 
	
}


function getAllQuestion() {
	$('#loaderdiv').show();
	editFlag = "";
	$.ajax({
		type : "POST",
		dataType : 'json',
		data : {
			"requestType" : "getAllQuestions",
			"uncommitids" : uncommitids
		},

		url : "../CreateSurveyServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			/*
			 * if(data.msg == "Session Expired"){
			 * document.location.href="./SessionExpiredLogout.html"; }
			 */
			uncommitids = "";
			surveyList();
			$('#loaderdiv').hide();
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			uncommitids = "";
			surveyList();
			$('#loaderdiv').hide();
			//
		}
	});

}

function previewBack()
{
	$('#loaderdiv').show();
	$("#data").load("create_Survey_Step_2.html", function() {
		$('.wbDatePicker').datepickerWB({
			autoclose : true,
			format : 'dd-M-yyyy'
		});
		loadList();
		loadDropDownListTags(formatSurvey);
		loadDropDownProductTags(productTags);	//For Product Tags
		populateSurveyQuestionTable(questionList);
		loadListOfOperationNames();
		$('#loaderdiv').hide();
		// $('#loaderdiv').hide();
		// createDynamiceContent();

		// loadProjectTypes();
	});
	}

function itemClicked(counter, select,itemValue,productType1, model1, display1, titleValue)
{
	if(productType1 == 0)
		itemProductClicked(counter, select, titleValue);
	else if (model1 == 0)
		itemModelClicked(counter, select, titleValue);
	else if (display1 == 0)
		itemDisplayClicked(counter, select, titleValue);
}

function itemProductClicked(counter, select,titleValue) {
	document.getElementById('title' + counter).innerHTML = "";
	if (select.options[select.selectedIndex] != undefined) {
		var element = '#product' + counter;
		var selectedPlatFormOption = document.getElementById('platform'
				+ counter).options[document
				.getElementById('platform' + counter).selectedIndex].value;
		var titleDropDownType = 'title' + counter;
		var elm1 = document.getElementById(titleDropDownType);
		$(elm1).empty();
		elm1.innerHTML = "";
		var options = [];
		var incrementer = 0;
		var stoppageCounter = 0;
		var selectedItemsValues = $('#items' + counter).multipleSelect("getSelects");
		
		for ( var i = 0; i < platforms.length; i++) {
			if (platforms[i].platform == selectedPlatFormOption && selectedItemsValues != null && selectedItemsValues != "") {
				selectedItemsValues = selectedItemsValues.toString();
				for ( var j = 0; j < platforms[i].typeArray.length; j++) {
					var type = platforms[i].typeArray[j].type;
					var selectedValues = $(element)
							.multipleSelect("getSelects");
					if (selectedValues != null && selectedValues != "") {
						selectedValues = selectedValues.toString();
						var splitValue = selectedValues.split(",");
						for ( var splitcounter = 0; splitcounter < splitValue.length; splitcounter++) {
							if (type == splitValue[splitcounter] && stoppageCounter != selectedItemsValues.split(",").length) {
								var splitItemValue = selectedItemsValues.split(",");
								
								for ( var splitItemcounter = 0; splitItemcounter < splitItemValue.length; splitItemcounter++){
									for ( var k = 0; k < platforms[i].typeArray[j].itemList.length; k++) {
										var item = platforms[i].typeArray[j].itemList[k].item;
										if( splitItemValue[splitItemcounter] == item)
											{
												if(platforms[i].typeArray[j].itemList[k].title != null && platforms[i].typeArray[j].itemList[k].title != "")
												{
													var option1 = document.createElement("OPTION");
													option1.setAttribute("value", platforms[i].typeArray[j].itemList[k].title);
													option1.innerHTML = platforms[i].typeArray[j].itemList[k].title;
													elm1.appendChild(option1);
													if(titleValue != null)
													{
														var splitValue = titleValue
														.split(",");
														for ( var splitcounter = 0; splitcounter < splitValue.length; splitcounter++) {
															if (platforms[i].typeArray[j].itemList[k].title == splitValue[splitcounter])
																{
																	options[incrementer] =  platforms[i].typeArray[j].itemList[k].title;
																	incrementer++;
																	break;
																}
														}
													}
												}
												stoppageCounter++;
												break;
											}
										
									}
								
								}
							}
						}
					}
				}
			}
		}
		$(document.getElementById(titleDropDownType)).multipleSelect({
			filter : true,
			selectAll : false,
			allSelected : false,
			maxHeight : 250,
			single : false,
			placeholder : titleDropDownType,
			position : {
				my : 'center',
				at : 'center'

			// only include the "of" property if you want to position
			// the menu against an element other than the button.
			// multiselect automatically sets "of" unless you explictly
			// pass in a value.
			}
		});
		$(document.getElementById(titleDropDownType)).multipleSelect("setSelects", options);
		if(titleValue == null)
			$(document.getElementById(titleDropDownType)).multipleSelect('uncheckAll');
		$(".ms-search").css("width", "100%");
	}

}


function itemModelClicked(counter, select,titleValue) {
	if (select.options[select.selectedIndex] != undefined) {
		var selectedPlatFormOption = document.getElementById('platform'
				+ counter).options[document
				.getElementById('platform' + counter).selectedIndex].value;
		var options = [];
		var titleDropDownType = 'title' + counter;
		var elm1 = document.getElementById(titleDropDownType);
		$(elm1).empty();
		elm1.innerHTML = "";
		var incrementer = 0;
		var stoppageCounter = 0;
		var selectedItemsValues = $('#items' + counter).multipleSelect("getSelects");
		
		for ( var i = 0; i < platforms.length; i++) {
			if (platforms[i].platform == selectedPlatFormOption && selectedItemsValues != null && selectedItemsValues != "") {
				selectedItemsValues = selectedItemsValues.toString();
				
				for ( var j = 0; j < platforms[i].interactiveArray.length; j++) {
					var display = platforms[i].interactiveArray[j].interactive;
					var element = '#model' + counter;
					var selectedValues = $(element)
							.multipleSelect("getSelects");
					if (selectedValues != null && selectedValues != "") {
						selectedValues = selectedValues.toString();
						var splitValue = selectedValues.split(",");
						for ( var splitcounter = 0; splitcounter < splitValue.length; splitcounter++) {
							if (display == splitValue[splitcounter]) {
								for ( var k = 0; k < platforms[i].interactiveArray[j].displayFeatureList.length; k++) {
									var displayFeature = platforms[i].interactiveArray[j].displayFeatureList[k].displayFeature;
									var element1 = '#displayFeature' + counter;
									var selectedValues1 = $(element1)
											.multipleSelect("getSelects");
									if (selectedValues1 != null
											&& selectedValues1 != "") {
										selectedValues1 = selectedValues1
												.toString();
										var splitValue1 = selectedValues1
												.split(",");
										for ( var splitcounter1 = 0; splitcounter1 < splitValue1.length; splitcounter1++) {
											if (splitValue1[splitcounter1] == displayFeature && stoppageCounter != selectedItemsValues.split(",").length) {


												var splitItemValue = selectedItemsValues.split(",");
												for ( var splitItemcounter = 0; splitItemcounter < splitItemValue.length; splitItemcounter++) {
													for ( var l = 0; l < platforms[i].interactiveArray[j].displayFeatureList[k].itemList.length; l++) {
														var item = platforms[i].interactiveArray[j].displayFeatureList[k].itemList[l].item;
														if( splitItemValue[splitItemcounter] == item)
															{
																if(platforms[i].interactiveArray[j].displayFeatureList[k].itemList[l].title != null && platforms[i].interactiveArray[j].displayFeatureList[k].itemList[l].title != "")
																{
																	var option1 = document.createElement("OPTION");
																	option1.setAttribute("value", platforms[i].interactiveArray[j].displayFeatureList[k].itemList[l].title);
																	option1.innerHTML = platforms[i].interactiveArray[j].displayFeatureList[k].itemList[l].title;
																	elm1.appendChild(option1);
																	if(titleValue != null)
																	{
																		var splitValue = titleValue
																		.split(",");
																		for ( var splitcounter = 0; splitcounter < splitValue.length; splitcounter++) {
																			if (platforms[i].interactiveArray[j].displayFeatureList[k].itemList[l].title == splitValue[splitcounter])
																				{
																					options[incrementer] =  platforms[i].interactiveArray[j].displayFeatureList[k].itemList[l].title;
																					incrementer++;
																					break;
																				}
																		}
																	}
																}
																stoppageCounter++;
																break;
															}
														
														
													}
												
												}

											}
										}
									}
								}
							}
						}
					}
				}

			}
		}

		var dropDownType = 'title' + counter;
		$(document.getElementById(dropDownType)).multipleSelect({
			filter : true,
			selectAll : false,
			allSelected : false,
			maxHeight : 250,
			single : false,
			placeholder : 'Select',
			position : {
				my : 'center',
				at : 'center'

			// only include the "of" property if you want to position
			// the menu against an element other than the button.
			// multiselect automatically sets "of" unless you explictly
			// pass in a value.
			}
		});
		$(document.getElementById(dropDownType)).multipleSelect("setSelects", options);
		if(titleValue == null)
			$(document.getElementById(dropDownType)).multipleSelect('uncheckAll');
		$(".ms-drop").css("width", "300px");
		$(".ms-search").css("width", "100%");
	}

}

function itemDisplayClicked(counter, select, titleValue) {
	if (select.options[select.selectedIndex] != undefined) {
		var selectedPlatFormOption = document.getElementById('platform'
				+ counter).options[document
				.getElementById('platform' + counter).selectedIndex].value;
		var options = [];
		var titleDropDownType = 'title' + counter;
		var elm1 = document.getElementById(titleDropDownType);
		$(elm1).empty();
		elm1.innerHTML = "";
		var incrementer = 0;
		var stoppageCounter = 0;
		var selectedItemsValues = $('#items' + counter).multipleSelect("getSelects");
		for ( var i = 0; i < platforms.length; i++) {
			if (platforms[i].platform == selectedPlatFormOption && selectedItemsValues != null && selectedItemsValues != "") {
				selectedItemsValues = selectedItemsValues.toString();
				for ( var j = 0; j < platforms[i].displayArray.length; j++) {
					var display = platforms[i].displayArray[j].display;
					var element1 = '#displayArea' + counter;
					var selectedValues1 = $(element1).multipleSelect(
							"getSelects");
					if (selectedValues1 != null && selectedValues1 != "") {
						selectedValues1 = selectedValues1.toString();
						var splitValue1 = selectedValues1.split(",");
						for ( var splitcounter1 = 0; splitcounter1 < splitValue1.length; splitcounter1++) {
							if (splitValue1[splitcounter1] == display && stoppageCounter != selectedItemsValues.split(",").length) {
								
								var splitItemValue = selectedItemsValues.split(",");
								for ( var splitItemcounter = 0; splitItemcounter < splitItemValue.length; splitItemcounter++) {
									for ( var k = 0; k < platforms[i].displayArray[j].itemList.length; k++) {
										var item = platforms[i].displayArray[j].itemList[k].item;
										if( splitItemValue[splitItemcounter] == item)
										{
											if(platforms[i].displayArray[j].itemList[k].title != null && platforms[i].displayArray[j].itemList[k].title != "")
											{
												var option1 = document.createElement("OPTION");
												option1.setAttribute("value", platforms[i].displayArray[j].itemList[k].title);
												option1.innerHTML = platforms[i].displayArray[j].itemList[k].title;
												elm1.appendChild(option1);
												if(titleValue != null)
												{
													var splitValue = titleValue
													.split(",");
													for ( var splitcounter = 0; splitcounter < splitValue.length; splitcounter++) {
														if (platforms[i].displayArray[j].itemList[k].title == splitValue[splitcounter])
															{
																options[incrementer] =  platforms[i].displayArray[j].itemList[k].title;
																incrementer++;
																break;
															}
													}
												}
											}
											stoppageCounter ++;
											break;
										}
										
									}
								}
							

							}
						}
					}
				}
				break;
			}
		}
		var dropDownType = 'title' + counter;
		$(document.getElementById(dropDownType)).multipleSelect({
			filter : true,
			selectAll : false,
			allSelected : false,
			maxHeight : 250,
			single : false,
			placeholder : 'Select',
			position : {
				my : 'center',
				at : 'center'

			// only include the "of" property if you want to position
			// the menu against an element other than the button.
			// multiselect automatically sets "of" unless you explictly
			// pass in a value.
			}
		});
		$(document.getElementById(dropDownType)).multipleSelect("setSelects", options);
		if(titleValue == null)
			$(document.getElementById(dropDownType)).multipleSelect('uncheckAll');
		$(".ms-drop").css("width", "300px");
		$(".ms-search").css("width", "100%");

	}

}

function populateanswer()
{
	if(document.getElementById('parentquestion').options !=null && document.getElementById('parentquestion').options != undefined
			&& document.getElementById('parentquestion').options[document.getElementById('parentquestion').selectedIndex] !=null &&
			document.getElementById('parentquestion').options[document.getElementById('parentquestion').selectedIndex] != undefined)
	{
		$('#loaderdiv').show();
		$.ajax({
			type : "POST",
			dataType : 'json',
			async : false,
			data : {
				"requestType" : "getQuestionDetails",
				"questionId" : document.getElementById('parentquestion').options[document.getElementById('parentquestion').selectedIndex].id
			},

			url : "../CreateTemplateServlet",
			headers : {
				"cache-control" : "no-cache"
			},
			success : function(data, textStatus) {
				if (data.msg == "Session Expired") {
					document.location.href = "./SessionExpiredLogout.html";
				}
				var questionDTO = data.msg;

				/*var option = document.createElement("OPTION");
				option.setAttribute("value", "Select");
				option.innerHTML = "Select";
				document.getElementById('parentquesvalue').appendChild(option);
				 */
				var responseType = questionDTO.responseType;
				selectedQuestionResponseType = responseType;
				document.getElementById('parentquesvalue').innerHTML = "";
				document.getElementById('parentquesvalueTextBox').value = "";

				if(responseType == 'TEXT' || responseType == 'FLOAT' || responseType == 'NUMBER' || responseType == 'DATE'){
					document.getElementById('parentquesvalueid').setAttribute("style", "display:none");
					document.getElementById('parentquesvalueTextBox').setAttribute("style", "display:inline;");

					if(responseType == 'DATE'){
						document.getElementById('parentquesvalueTextBox').readOnly=true;
						document.getElementById('parentquesvalueTextBox').setAttribute("class", "wbDatePicker");
						document.getElementById('parentquesvalueTextBox').setAttribute("style","width: 130px");
						$(document.getElementById('parentquesvalueTextBox')).datepickerWB({
							autoclose: true,
							format:"dd-mm-yyyy",
							todayHighlight:true,
							clearBtn: true
						});						
					}else{
						document.getElementById('parentquesvalueTextBox').readOnly=false;
						$(document.getElementById('parentquesvalueTextBox')).datepickerWB("remove");
						document.getElementById('parentquesvalueTextBox').setAttribute("class", "");
					}
				}else{
					var splitValue ="";
					document.getElementById('parentquesvalueid').setAttribute("style", "display:inline");
					document.getElementById('parentquesvalueTextBox').setAttribute("style", "display:none");
					if(questionDTO.lov != undefined)
						splitValue = questionDTO.lov.split(";");
					 for ( var splitcounter = 0; splitcounter < splitValue.length; splitcounter++) {
						var option = document.createElement("OPTION");
						option.setAttribute("value", splitValue[splitcounter]);
						option.innerHTML = splitValue[splitcounter];

						document.getElementById('parentquesvalue').appendChild(option);
					}
					$(document.getElementById('parentquesvalue')).multipleSelect({
						filter : true,
						selectAll : false,
						allSelected : false,
						maxHeight : 250,
						single : false,
						placeholder : 'parentquesvalue',
						position : {
							my : 'center',
							at : 'center'

								// only include the "of" property if you want to position
								// the menu against an element other than the button.
								// multiselect automatically sets "of" unless you explictly
								// pass in a value.
						}
					});
					//$(document.getElementById('parentquesvalue')).multipleSelect("setSelects", options);
					$(document.getElementById('parentquesvalue')).multipleSelect('uncheckAll');
					$(".ms-search").css("width", "100%");
				}
				$('#loaderdiv').hide();
			},
			error : function(xhr, textStatus, errorThrown) {
				save = "false";
				errorMessage = "Unable to save Dashboard";
				$('#loaderdiv').hide();

			}
		});
	}
	populateconditionforanswer();
}

function populateconditionforanswer()
{
	document.getElementById('conditionforanswerinput').setAttribute("style", "display:none");
	if(document.getElementById('operationName').value == "in" || document.getElementById('operationName').value == "notin"){
		if (selectedQuestionResponseType == 'TEXT' || selectedQuestionResponseType == "NUMBER" || selectedQuestionResponseType == "FLOAT"){
			document.getElementById('conditionforanswerinput').setAttribute("style", "display:inline");
		}
	}
}