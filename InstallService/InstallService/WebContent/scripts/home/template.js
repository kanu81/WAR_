//Page Metadata Webservice hit logic will go here...metadata response(success / failure) also will be caught here
var questionList = new Array()
var formatSurvey ;
var productTags;
function renderTemplateList() {
	showDBAndPageTitleOnTopOfReports("Template List","","");
	$("#data").load("templateList.html",function(){
		$('.wbDatePicker').datepickerWB({
			autoclose: true,
			format: 'mm/dd/yy'
		});
		 callTemplateList();	
		});
}

function editTemplate(templateId,templateName1, platform,productType,title,model,displayFeature,displayArea,item,usedInSurvey) {
	statusPublishedFlag = statusPublishedFlag;
	showDBAndPageTitleOnTopOfReports("Edit Template","","");
	//usedInSurvey = 1;
	var templateName = templateName1.id;
	responses = 0;
	templateName = templateName.replace(new RegExp(":`:", 'g'), " ");
	
	$('#loaderdiv').show();
	$("#data").load("editTemplate.html",function(){
		$('.wbDatePicker').datepickerWB({
			autoclose: true
		});
		loadList();
		
		getTemplateDetails(templateId,templateName,platform,productType,title,model,displayFeature,displayArea,item,usedInSurvey);
		 
		});
}

function getTemplateDetails(templateId1,templateName,platform,productType,title,model,displayFeature,displayArea,item,usedInSurvey)
{
	$.ajax({
		type : "POST",
		dataType : 'json',
		data: {
			"requestType" : "getTemplateDetails",
			"templateId" : templateId1
		},
		   
		url : "../CreateTemplateServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if(data.msg == "Session Expired"){
				document.location.href="./SessionExpiredLogout.html";
			}
			templateId = templateId1;
			document.getElementById('isUsed').value = usedInSurvey;
			populateTemplateDetails(templateId1,templateName, platform,productType,title,model,displayFeature,displayArea,item,usedInSurvey);
			//populateQuestionDetails(data.msg.questionList, usedInSurvey,templateId);
			populateSurveyQuestionTable(data.msg.questionList);
			$('#loaderdiv').hide();
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			$('#loaderdiv').hide();
			
		}
	});
	
}

function getQuestionDetails11(questionId,usedFlag)
{
	$('#loaderdiv').show();
	var isUsed ;
	if(usedFlag ==0)
		isUsed = "N";
	else
		isUsed = "Y";
	$.ajax({
		type : "POST",
		dataType : 'json',
		data: {
			"requestType" : "getQuestionDetails",
			"questionId" :questionId
		},
		   
		url : "../CreateTemplateServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if(data.msg == "Session Expired"){
				document.location.href="./SessionExpiredLogout.html";
			}
			var questionDTO = data.msg;
			populatQuestionDetails(questionDTO,isUsed);
			$('#loaderdiv').hide();
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			$('#loaderdiv').hide();
			
		}
	});
}

function populatQuestionDetails(questionDTO, isUsed)
{

	document.getElementById('question').value = questionDTO.question;
	var mandatories = document.getElementsByName('ismandatory');
	//$("#regenerate").prop("checked", 'checked');
	

	if(questionDTO.responseType == "SINGLE")
		if(questionDTO.lov == "No;Yes")
		{
			document.getElementById('YESNO').selected = true;
		}else
		{
			document.getElementById('SINGLE').selected = true;		
		}
	else if(questionDTO.responseType == "MULTIPLE")
		document.getElementById('MULTIPLE').selected = true;
	else if(questionDTO.responseType == "FLOAT")
		document.getElementById('FLOAT').selected = true;
	else if(questionDTO.responseType == "NUMBER")
		document.getElementById('NUMBER').selected = true;
	else if(questionDTO.responseType == "EMAIL")
		document.getElementById('EMAIL').selected = true;
	else if(questionDTO.responseType == "TEXT")
		document.getElementById('TEXT').selected = true;
	else if(questionDTO.responseType == "TEXTCONTROL")
		document.getElementById('TEXTCONTROL').selected = true;
	else if(questionDTO.responseType == "CAMERA")
		document.getElementById('CAMERA').selected = true;
	else if(questionDTO.responseType == "DATE")
		document.getElementById('DATE').selected = true;
	if(questionDTO.isMandatory == "0" || questionDTO.isMandatory == 0)
		{
			mandatories[0].checked = true;
			mandatories[1].checked = false;
		}
	else
		{
			mandatories[1].checked = true;
			mandatories[0].checked = false;
		}
		
	if(isUsed == "Y")
		{
			/*document.getElementById('question').setAttribute('readonly', 'readonly');
			document.getElementById('parentquesvalue').setAttribute('readonly', 'readonly');
			document.getElementById('Model').setAttribute('disabled', 'disabled');
			document.getElementById('placement').setAttribute('disabled', 'disabled');
			document.getElementById('engaged').setAttribute('disabled', 'disabled');
			document.getElementById('content').setAttribute('disabled', 'disabled');
			document.getElementById('funded').setAttribute('disabled', 'disabled');
			document.getElementById('trained').setAttribute('disabled', 'disabled');
			document.getElementById('demos').setAttribute('disabled', 'disabled');
			document.getElementById('items').setAttribute('disabled', 'disabled');*/
			//document.getElementsByName('ismandatory').setAttribute('disabled ', 'true');
		}
	
	var visiblities = document.getElementsByName('visiblity');
	if(questionDTO.visiblity == "0" || questionDTO.visiblity == 0)
		{
			visiblities[0].checked = true;
			visiblities[1].checked = false;
			visiblities[2].checked = false;
		}
	
	else if(questionDTO.visiblity == "1" || questionDTO.visiblity == 1)
		{
			visiblities[0].checked = false;
			visiblities[1].checked = true;
			visiblities[2].checked = false;
		}
	else
		{
			visiblities[0].checked = false;
			visiblities[1].checked = false;
			visiblities[2].checked = true;
		}
	if(questionDTO.parentQuestion != "")
	{
		ques = questionDTO.parentQuestion;
	}
	if(questionDTO.parentQuestionValue != "")
	{
		document.getElementById('parentquesvalue').value = questionDTO.parentQuestionValue;
	}
	else
		{
			document.getElementById('parentquesvalue').value = "";
		}
	document.getElementById('reportingTags').value = "";
	if (questionDTO.placement == "0" || questionDTO.placement == 0) {
		document.getElementById('reportingTags').value = "placement";
	} 
	if (questionDTO.engaged == "0" || questionDTO.engaged == 0)
	{
		document.getElementById('reportingTags').value = "engaged";
	}
	if (questionDTO.content == "0" || questionDTO.content == 0)
	{
		document.getElementById('reportingTags').value = "content";
	}
	if (questionDTO.funded == "0" || questionDTO.funded == 0)
	{
		document.getElementById('reportingTags').value = "funded";
	}
	if (questionDTO.trained == "0" || questionDTO.trained == 0)
	{	
		document.getElementById('reportingTags').value = "trained";
	}
	if (questionDTO.demos == "0" || questionDTO.demos == 0){
		document.getElementById('reportingTags').value = "demos";
	}
	if (questionDTO.items == "0" || questionDTO.items == 0)
	{
		document.getElementById('reportingTags').value = "items";
	}
	
	
	var option2 = document.createElement("OPTION");
	option2.setAttribute("value","");
	 
	option2.innerHTML = "";
	//option2.setAttribute("selected",selected);
	document.getElementById('parentquestion').appendChild(option2);
	
	count = 2;


}

function deleteQuestionFromDB(questionId, templateId)
{
	$('#loaderdiv').show();
	$.ajax({
		type : "POST",
		dataType : 'json',
		data: {
			"requestType" : "deleteQuestionFromDB",
			"id" : questionId,
			"templateId" : templateId
		},
		   
		url : "../CreateTemplateServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if(data.msg == "Session Expired"){
				document.location.href="./SessionExpiredLogout.html";
			}
			var templateDTO = data.msg;
			//populateTemplateDetails(templateDTO);
			populateQuestionDetails(data.msg.questionList, templateDTO.usedInSurvey,templateDTO.templateId);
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

function updateTemplate()
{
	

}




function populateQuestionDetails(questionList, isUsed, templateId)
{
	$('#table_id').dataTable().fnDestroy();
	var elm = document.getElementById('dynamictable');
	 $(elm).empty();
	 var count = 1;
	 var ques = "";
	 var matched = "";
	for(var i =0;i<questionList.length;i++)
		{
			var qid = questionList[i].questionId;
			var usedFlag;
			if(isUsed > 0)
				usedFlag = 0;
			else
				usedFlag = 1;
			var row = "<tr class='odd gradeX' style='width:100%'><td>"+qid+"</td><td style='cursor: pointer' onclick ='getQuestionDetails("+qid+","+usedFlag+")'>:question</td>";
			var endingTag1 = "<td align='center'><img id="+qid+" alt='Edit' src='../images/projects/delete_icon.png' height='28px' width='28px' style='cursor:pointer' onclick='deleteQuestionFromDB("+qid+","+templateId+")'></td></tr>";
			var  endingTag2 = "</tr>";
			if(isUsed == 0)
				{
					row = row +endingTag1;
				}
			else
				{
				row = row +endingTag2;
				}
			row = row.replace(":question", questionList[i].question);
			$("#dynamictable").append(row);
			if(count == 1)
				{
					document.getElementById('question').value = questionList[i].question;
					var mandatories = document.getElementsByName('ismandatory');
					
					 if(questionList[i].responseType == "SINGLE")
						document.getElementById('SINGLE').selected = true;
					else if(questionList[i].responseType == "MULTIPLE")
						document.getElementById('MULTIPLE').selected = true;
					else if(questionList[i].responseType == "FLOAT")
						document.getElementById('FLOAT').selected = true;
					else if(questionList[i].responseType == "NUMBER")
						document.getElementById('NUMBER').selected = true;
					else if(questionList[i].responseType == "EMAIL")
						document.getElementById('EMAIL').selected = true;
					else if(questionList[i].responseType == "TEXT")
						document.getElementById('TEXT').selected = true;
					else if(questionList[i].responseType == "TEXTCONTROL")
						document.getElementById('TEXTCONTROL').selected = true;
					else if(questionList[i].responseType == "CAMERA")
						document.getElementById('CAMERA').selected = true;
					else if(questionList[i].responseType == "DATE")
						document.getElementById('DATE').selected = true;
					//$("#regenerate").prop("checked", 'checked');
					if(questionList[i].isMandatory == "0" || questionList[i].isMandatory == 0)
						{
							mandatories[0].checked = true;
							mandatories[1].checked = false;
						}
					else
						{
							mandatories[1].checked = true;
							mandatories[0].checked = false;
						}
						
					if(isUsed > 0)
						{
							//document.getElementById('question').setAttribute('readonly', 'readonly');
							/*document.getElementById('parentquesvalue').setAttribute('readonly', 'readonly');
							document.getElementById('Model').setAttribute('disabled', 'disabled');
							document.getElementById('placement').setAttribute('disabled', 'disabled');
							document.getElementById('engaged').setAttribute('disabled', 'disabled');
							document.getElementById('content').setAttribute('disabled', 'disabled');
							document.getElementById('funded').setAttribute('disabled', 'disabled');
							document.getElementById('trained').setAttribute('disabled', 'disabled');
							document.getElementById('demos').setAttribute('disabled', 'disabled');
							document.getElementById('items').setAttribute('disabled', 'disabled');*/
							//document.getElementsByName('ismandatory').setAttribute('disabled ', 'true');
						}
					
					var visiblities = document.getElementsByName('visiblity');
					if(questionList[i].visiblity == "0" || questionList[i].visiblity == 0)
						{
							visiblities[0].checked = true;
							visiblities[1].checked = false;
							visiblities[2].checked = false;
						}
					
					else if(questionList[i].visiblity == "1" || questionList[i].visiblity == 1)
						{
							visiblities[0].checked = false;
							visiblities[1].checked = true;
							visiblities[2].checked = false;
						}
					else
						{
							visiblities[0].checked = false;
							visiblities[1].checked = false;
							visiblities[2].checked = true;
						}
					if(questionList[i].parentQuestion != "")
					{
						ques = questionList[i].parentQuestion;
					}
					if(questionList[i].parentQuestionValue != "")
					{
						document.getElementById('parentquesvalue').value = questionList[i].parentQuestionValue;
					}
					
					/*if(questionList[i].placement == "0" || questionList[i].placement == 0)
						{
							document.getElementById('placement').checked=true;
						}
					if(questionList[i].engaged == "0" || questionList[i].engaged == 0)
						document.getElementById('engaged').checked=true;
					if(questionList[i].engaged == "0" || questionList[i].engaged == 0)
						document.getElementById('content').checked=true;
					if(questionList[i].engaged == "0" || questionList[i].engaged == 0)
						document.getElementById('funded').checked=true;
					if(questionList[i].engaged == "0" || questionList[i].engaged == 0)
						document.getElementById('trained').checked=true;
					if(questionList[i].engaged == "0" || questionList[i].engaged == 0)
						document.getElementById('demos').checked=true;
					if(questionList[i].engaged == "0" || questionList[i].engaged == 0)
						document.getElementById('items').checked=true;*/
					document.getElementById('reportingTags').value ="";
					if (questionDTO.placement == "0" || questionDTO.placement == 0) {
						document.getElementById('reportingTags').value = "placement";
					} 
					if (questionDTO.engaged == "0" || questionDTO.engaged == 0)
					{
						document.getElementById('reportingTags').value = "engaged";
					}
					if (questionDTO.content == "0" || questionDTO.content == 0)
					{
						document.getElementById('reportingTags').value = "content";
					}
					if (questionDTO.funded == "0" || questionDTO.funded == 0)
					{
						document.getElementById('reportingTags').value = "funded";
					}
					if (questionDTO.trained == "0" || questionDTO.trained == 0)
					{	
						document.getElementById('reportingTags').value = "trained";
					}
					if (questionDTO.demos == "0" || questionDTO.demos == 0){
						document.getElementById('reportingTags').value = "demos";
					}
					if (questionDTO.items == "0" || questionDTO.items == 0)
					{
						document.getElementById('reportingTags').value = "items";
					}
					
					var option2 = document.createElement("OPTION");
					option2.setAttribute("value","");
					 
					option2.innerHTML = "";
					//option2.setAttribute("selected",selected);
					document.getElementById('parentquestion').appendChild(option2);
					
					count = 2;
				}
			else
				{
				var option1 = document.createElement("OPTION");
				option1.setAttribute("value",questionList[i].questionId);
				option1.setAttribute("id",questionList[i].questionId); 
				option1.innerHTML = questionList[i].id;
				if(questionList[i].questionId == ques)
					{
					//option1.setAttribute("disabled ","false");
					matched = false;
					}
				document.getElementById('parentquestion').appendChild(option1);
				
				
				}
		}
	

}


function populateTemplateDetails(templateId,templateName, platform,productType,title,model,displayFeature,displayArea,item,usedInSurvey)
{
	document.getElementById('name').value=templateName;
	if(usedInSurvey > 0)
		document.getElementById('name').setAttribute('readonly', 'readonly');
	document.getElementById('templateId').value = templateId;
	
	var option1 = document.createElement("OPTION");
	option1.setAttribute("value","Product");
	option1.setAttribute("id","ProductHier");
	option1.innerHTML = "Product";
	document.getElementById('producthirearchy').appendChild(option1);
	var option3 = document.createElement("OPTION");
	option3.setAttribute("value","Interactive");
	option3.setAttribute("id","Interactive");
	option3.innerHTML = "Interactive";
	document.getElementById('producthirearchy').appendChild(option3);
	var option2 = document.createElement("OPTION");
	option2.setAttribute("value","Display");
	option2.setAttribute("id","Display");
	option2.innerHTML = "Display";
	document.getElementById('producthirearchy').appendChild(option2);
	
	if(productType == 0)
		{
			document.getElementById("ProductHier").selected = true;
		}
	
	else if(model == 0 || displayFeature == 0)
	{
		document.getElementById("Interactive").selected = true;
	}
	
	else if(displayArea == 0)
	{
		document.getElementById("Display").selected = true;
	}
	else
		{
		document.getElementById("ProductHier").selected = true;
		}
	
	if(platform == 0)
		{
			document.getElementById('Platform').checked=true;
			if(usedInSurvey > 0 )
				document.getElementById('Platform').setAttribute('disabled', 'disabled');
		}
	if(title == 0)
	{
		document.getElementById('Title').checked=true;
		if(usedInSurvey > 0 )
			document.getElementById('Title').setAttribute('disabled', 'disabled');
	}
	if(item == 0)
	{
		document.getElementById('Item').checked=true;
		if(usedInSurvey > 0 )
			document.getElementById('Item').setAttribute('disabled', 'disabled');
	}
	
	selectOptions();
}

function createTemplate()
{
	statusPublishedFlag= 0;
	uncommitids = "";
	clearQuestions();
	responses = 0;
	showDBAndPageTitleOnTopOfReports("Create Template","","");
	$('#loaderdiv').hide();
	$("#data").load("createTemplate.html",function(){
		loadList();
		loadQuestion();
		$('.wbDatePicker').datepickerWB({
			autoclose: true,
			format: 'mm/dd/yy'
		});
		callQuestionList();	
		});
}



function createSurvey1()
{
	clearQuestions();
	showDBAndPageTitleOnTopOfReports("Create Survey");
	$('#loaderdiv').hide();
	$("#data").load("createSurvey.html",function(){
		//loadList();
		$('.wbDatePicker').datepickerWB({
			autoclose: true,
			format: 'mm/dd/yy'
		});
		loadTemplateList();	
		});
}

function loadTemplateList()
{
	$.ajax({
		type : "GET",
		dataType : 'json',
		data: "templateName=",
		   
		url : "../TemplateServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if(data.msg == "Session Expired"){
				document.location.href="./SessionExpiredLogout.html";
			}
			var templateList = data.msg.templateList;
			populateTemplateList(templateList);
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			//
		}
	});
}

function surveyList(){
	$('#loaderdiv').show();
	showDBAndPageTitleOnTopOfReports("Surveys","Survey List","surveyList()");
	$("#data").load("surveyList.html",function(){
		$('.wbDatePicker').datepickerWB({
			autoclose: true,
			format: 'mm/dd/yy'
		});
		if(window.sessionStorage.length > 0){
			document.getElementById('name').value = sessionStorage.getItem('nameSearch');
			document.getElementById('questionlike').value= sessionStorage.getItem('questionlikeSearch');
			document.getElementById('startCreation').value= sessionStorage.getItem('startCreationSearch');
			document.getElementById('endCreation').value = sessionStorage.getItem('endCreationSearch');
				}
		callSurveyList();
		populateTag();
		// $('#loaderdiv').hide();
		});
}




function setSearchParamSurvey(){
	sessionStorage.setItem("nameSearch", document.getElementById('name').value);
	sessionStorage.setItem("questionlikeSearch", document.getElementById('questionlike').value);
	sessionStorage.setItem("startCreationSearch", document.getElementById('startCreation').value);
	sessionStorage.setItem("endCreationSearch",document.getElementById('endCreation').value);
	
}

function onSearchSurveyList(){
	setSearchParamSurvey();
	callSurveyList();
}
//Methods added to get only draft and published Surveys

function onDraft(){
 document.getElementById('draft').checked = true;
 document.getElementById('created').checked = false; //Making it to false to bypass the published check box under the tab i.e in search inner html
 callSurveyList();
}

function onPublished(){
 document.getElementById('draft').checked = false;  //Making it to false to bypass the draft Check box under the tab i.e in search inner html box
 document.getElementById('created').checked = true;
 callSurveyList();
}

function callSurveyList()
{
	$('#loaderdiv').show();
	var status1 = document.getElementById('draft').checked;
	if(status1==false)
		status1 = "";
	else
		status1 = "1";
	var status2 = document.getElementById('created').checked;
	if(status2==false)
		status2 = "";
	else
		status2 = "2";
	var status3 = document.getElementById('closed').checked;
	
	if(status3==false)
		status3 = "";
	else
		status3 = "3";
	
	var name = document.getElementById('name').value;
	var questionLike = document.getElementById('questionlike').value;
	//var activeStartdate = document.getElementById('startActive').value;
	//var activeEnddate = document.getElementById('endActive').value;
	var activeStartdate = "";
	var activeEnddate = "";
	var createdStartdate = document.getElementById('startCreation').value;
	var createdEnddate = document.getElementById('endCreation').value;
	
	var radios = document.getElementsByName('sex');
	var usedprojects = "";
	for (var i = 0, length = radios.length; i < length; i++) {
	    if (radios[i].checked) {
	        // do whatever you want with the checked radio
	    	usedprojects = radios[i].value;

	        // only one radio can be logically checked, don't check the rest
	        break;
	    }
	}
	getSurveyList('1', status1,status2,status3, usedprojects, name, questionLike, activeStartdate, activeEnddate, createdStartdate, createdEnddate);
}

function populateTag(){
	//$('#loaderdiv').show();	
	$.ajax({
		type : "POST",
		dataType : 'json',
		url : "../PeopleServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "requestType" : "getUIFormats"
			  
			  },
		success : function(data, textStatus) 
		{
		
			formatSurvey = data.uiPropertiesList.uiPropertiesList[0].reportingTags;
			productTags = data.uiPropertiesList.uiPropertiesList[0].productTags;
		//	$('#loaderdiv').hide();
		},
		error : function(xhr, textStatus, errorThrown) {
			jAlert('Unable to load data', 'Error');
		//	$('#loaderdiv').hide();
			
		}
	});
	//$('#loaderdiv').hide();
	
	
}





function getSurveyList(installId, status1,status2,status3, currentlyUsed, surveyName, questionLike, activeStartDate, activeEndDate, createdStartDate, createdEndDate)
{
	$('#loaderdiv').show();
	if(window.sessionStorage.length > 0 ){
	//alert(sessionStorage.getItem('nameSearch'));
	$.ajax({
		type : "POST",
		dataType : 'json',
		data: {
			"installId" : installId,
			"status1" : status1,
			"status2" : status2,
			"status3": status3,
			"currentlyUsed" :currentlyUsed,
			"surveyName" : sessionStorage.getItem('nameSearch'),
			"questionLike": sessionStorage.getItem('questionlikeSearch'),
			"activeStartDate" : activeStartDate,
			"activeEndDate" : activeEndDate,
			"createdStartDate" : sessionStorage.getItem('startCreationSearch'),
			"createdEndDate" : sessionStorage.getItem('endCreationSearch')
		},
		url : "../SurveyServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if(data.msg == "Session Expired"){
				document.location.href="./SessionExpiredLogout.html";
			}
			var surveyList = data.msg.surveyList;
			populateSurveyTable(surveyList);
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			//
		}
	});
	}else{	
	$.ajax({
		type : "POST",
		dataType : 'json',
		data: {
			"installId" : installId,
			"status1" : status1,
			"status2" : status2,
			"status3": status3,
			"currentlyUsed" :currentlyUsed,
			"surveyName" : surveyName,
			"questionLike": questionLike,
			"activeStartDate" : activeStartDate,
			"activeEndDate" : activeEndDate,
			"createdStartDate" : createdStartDate,
			"createdEndDate" : createdEndDate
		},
		url : "../SurveyServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if(data.msg == "Session Expired"){
				document.location.href="./SessionExpiredLogout.html";
			}
			var surveyList = data.msg.surveyList;
			populateSurveyTable(surveyList);
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			//
		}
	});
	}
	//$('#loaderdiv').hide();
}

function populateSurveyTable(data)
{
	$('#loaderdiv').show();
	 $('#table_id').dataTable().fnDestroy();
	 var elm = document.getElementById('dynamictable');
	 $(elm).empty();
	var table = document.getElementById('dynamictable');
	table.innerHTML="";
	var surveyPublishCount = "";
	var surveyActiveCount = "";
	for(var i =0;i<data.length;i++)
		{
			var classDef = "checkbox1";
			if(data[i].projectUsedCount != 0)
				classDef = "checkbox";
			//var row = "<tr class='odd gradeX' style='width:100%'></td><td align='center'><input type='checkbox' class="+classDef+" id=checkbox"+i+" /></td><td>:name</td><td>:status</td><td class='center'>:createdon</td><td class='center'>:startedon</td><td>:activeuntil</td><td>:responses</td><td align='center'><img id='edit_'"+data[i].id+" alt='Edit' src='../images/projects/edit_icon_new.png' height='' width='' style='cursor:pointer' onclick='editSurvey("+data[i].id+","+data[i].responses+")'></td></tr>";
			var statusflag = 1;
			if(data[i].status == 'Draft')
				statusflag = 0;
			if(data[i].responses == '')
				data[i].responses = 0;
            var row = "<tr class='odd gradeX' style='width:100%'></td><td align='center'><input type='checkbox' class="+classDef+" id=checkbox"+i+" /></td><td align='center'><img id='edit_'"+data[i].id+" alt='Edit' src='../images/projects/edit_icon_new.png' height='' width='' style='cursor:pointer' onclick='editSurvey("+data[i].id+","+data[i].responses+","+statusflag+")'><img id='view_'"+data[i].id+" alt='View' src='../images/home/arrow.png' height='' width='' style='padding-left:10px;cursor:pointer' onclick='previewSurvey("+data[i].id+")'></td><td id=surveyId"+i+">:surveyId</td><td id=name"+i+">:name</td><td>:status</td><td class='center'>:createdon</td><td>:responses</td><td>:modifiedBy</td></tr>";
			row = row.replace(":name", data[i].name);
			row = row.replace(":status", data[i].status);
			row = row.replace(":createdon", data[i].createdDate);
			row = row.replace(":startedon", data[i].startDate);
			row = row.replace(":activeuntil", data[i].activeUntiDate);
			row = row.replace(":responses", data[i].projectUsedCount);
			row = row.replace(":modifiedBy", data[i].modifiedBy);
            row = row.replace(":surveyId", data[i].id);
			$("#dynamictable").append(row);
			surveyActiveCount = data[i].surveyActiveCount;
			surveyPublishCount = data[i].surveyPublishCount;
			document.getElementById('checkbox'+i).value = data[i].id;
			
			if(data[i].projectUsedCount != 0)
			{
				document.getElementById('checkbox'+i).checked = false;
				document.getElementById('checkbox'+i).disabled = true;
			}
		}
	loadDropDownListForCopySurvey(data);
	document.getElementById('surveypubCount').value = surveyPublishCount;
	document.getElementById('surveypubCount').innerHTML = surveyPublishCount;
	document.getElementById('surveyactiveCount').value = surveyActiveCount;
	document.getElementById('surveyactiveCount').innerHTML = surveyActiveCount;
	 $('#table_id').DataTable({
		 responsive: true,
		    "bFilter": false,
		    "iDisplayLength":25,
		    "bSort": true,
		    "order": [[ 0, "desc" ]],
		    "fnDrawCallback": function () {
		    	$(".dataTables_scrollBody table").find('#thead1').css({"height":"0px"});
		    }
	  });
	  
	  $("#table_id_wrapper").css({"width":"98%","margin":"5px"});
	  $("#table_id_length").css({"width":"50%","margin":"5px"});
	  $("#table_id_info").css({"width":"50%"});
	  $("#table_id_paginate").css({"width":"50%"});
	  $( "table.reference th" ).addClass( "tableHeader" );
	  $(".dataTables_scroll").css({"width":"100%"});
	  $(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
	  $("a .current").css({"background-color":"#0770FF"});
	  //$(".dbListLeft").height($(".data").height()+20);
	  $('#loaderdiv').hide();
}

function populateQuestionDropDown(data)
{
	var parentQuestion = document.getElementById('parentquestion');
	$('#parentquestion')
    .empty();
	for(var i =0;i<data.length;i++)
		{
			if( data[i].responseType == "SINGLE" || data[i].responseType == "MULTIPLE"){
				var option1 = document.createElement("OPTION");
				option1.setAttribute("value", data[i].questionId);
				option1.innerHTML = data[i].questionId;
				parentQuestion.appendChild(option1);
			}
		}
}

function populateQuestionList(data,shouldAddInDB, isUsed)
{
	$('#table_id').dataTable().fnDestroy();
	var elm = document.getElementById('dynamictable');
	 $(elm).empty();
	for(var i =0;i<data.length;i++)
		{
			var qid = 'edit_'+data[i].questionId;
			//var isUsed = data[i].usedInSurvey;
			var row = "<tr class='odd gradeX' style='width:100%'><td>"+data[i].questionId+"</td><td style='cursor: pointer' onclick='getQuestionDetails("+data[i].questionId+",1)'>:question</td>";
			if(isUsed > 0 && data[i].status != "new")
				row = row + "</tr>";
			else
				row = row + "<td align='center'><img id="+qid+" alt='Edit' src='../images/projects/delete_icon.png' height='28px' width='28px' style='cursor:pointer' onclick='deleteQuestion("+data[i].questionId+","+shouldAddInDB+")'></td><tr>";
			
			row = row.replace(":question", data[i].question);
			$("#dynamictable").append(row);
		}
 $('#loaderdiv').hide();
}


function deleteQuestion(questionId,addFlag)
{
	$('#loaderdiv').show();
	var uncommitids;
	var deleteQids;
	var addFlag = 0;
	if(document.getElementById('uncommitids') != null)
		{
			uncommitids = document.getElementById('uncommitids').value;
			addFlag = 1;
		}
	else
		uncommitids = "";
	
	if(document.getElementById('deleteQids') != null)
		deleteQids = document.getElementById('deleteQids').value;
	else
		deleteQids = "";
	//var questionId = subdata.id.split("edit_")[1];
	var templateId = "0"
		if(document.getElementById('templateId')!=null)
			templateId = document.getElementById('templateId').value;
	
	var isUsed = 0;
	
	if(document.getElementById('isUsed')!= null)
		{
			isUsed = document.getElementById('isUsed').value;
		}
	
	$.ajax({
		type : "POST",
		dataType : 'json',
		data: {
			"requestType" : "deleteQuestion",
			"id" : questionId,
			"uncommitids" : uncommitids,
			"templateId" : templateId,
			"flag" : addFlag,
			"deleteQids" : deleteQids
		},
		   
		url : "../CreateTemplateServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if(data.msg == "Session Expired"){
				document.location.href="./SessionExpiredLogout.html";
			}
			var questionList = data.msg.questionList;y
			populateQuestionList(questionList,addFlag, isUsed);
			populateQuestionDropDown(questionList);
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
function handleTemplateSelectUnselect(ele)
{
	// $("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
	 var oTable = $('#table_id').dataTable();
     var nNodes = oTable.fnGetNodes();
     $email_box=$('.checkbox1',nNodes);
    
     
	if ($(ele).is(":checked"))
	{
		$email_box.attr("checked", "checked");
	
	}else
	{
		 $email_box.removeAttr("checked");
	
	}
	return false;
}

function handleSurveySelectUnselect(ele)
{
	// $("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
	 var oTable = $('#table_id').dataTable();
     var nNodes = oTable.fnGetNodes();
     $email_box=$('.checkbox1',nNodes);
    
     
	if ($(ele).is(":checked"))
	{
		$email_box.attr("checked", "checked");
	
	}else
	{
		 $email_box.removeAttr("checked");
	
	}
	return false;
}

function deleteTemplates()
{
	$('#loaderdiv').show();
	var templateIds = "";
	var templateName = "";
	for(var i=0 ;i < 10000; i++)
		{
			if(document.getElementById('checkbox'+i)!= undefined)
				{
				//alert(document.getElementById('name'+i).value);
					if(document.getElementById('checkbox'+i).checked == true)
						{
							if(templateIds == "" && templateName == ""){
								templateIds = document.getElementById('checkbox'+i).value;
								templateName = document.getElementById('name'+i).innerHTML;
							}
							else{
								templateIds = templateIds+","+document.getElementById('checkbox'+i).value;
								templateName = templateName +","+document.getElementById('name'+i).innerHTML;
							}
						}
				}
			/*else
				{
					break;
				}*/
		}
	if(templateIds != "" && templateName != ""){
		
	jConfirm('Are you sure you want to inactivate ' +templateName +' ?', 'Confirm Closure', function(r) {
		  if(r == true){
	$.ajax({
		type : "POST",
		dataType : 'json',
		data: {
			"requestType" : "deleteTemplate",
			"templateIds" :templateIds
		},
		   
		url : "../TemplateServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if(data.msg == "Session Expired"){
				document.location.href="./SessionExpiredLogout.html";
			}
			var templateList = data.msg.templateList;
			populateTemplateTable(templateList);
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
		  else{ 
		  $('#loaderdiv').hide();
		  }
	});
	}else{
		//$('#loaderdiv').show();
		jAlert("Please select atleast one template","Warning");
		$('#loaderdiv').hide();
	}
	document.getElementById('assignedSelectAll').checked= false;
}


function deleteSurveys()
{
	$('#loaderdiv').show();
	var templateIds = "";
	var templateName = "";
	for(var i=0 ;i < 10000; i++)
		{
			if(document.getElementById('checkbox'+i)!= undefined)
				{
				//alert(document.getElementById('name'+i).value);
					if(document.getElementById('checkbox'+i).checked == true)
						{
							if(templateIds == "" && templateName == ""){
								templateIds = document.getElementById('checkbox'+i).value;
								templateName = document.getElementById('name'+i).innerHTML;
							}
							else{
								templateIds = templateIds+","+document.getElementById('checkbox'+i).value;
								templateName = templateName +","+document.getElementById('name'+i).innerHTML;
							}
						}
				}
			/*else
				{
					break;
				}*/
		}
	
	if(templateIds != "" && templateName != ""){
		
	jConfirm('Are you sure you want to inactivate ' +templateName +' ?', 'Confirm Closure', function(r) {
		  if(r == true){
	$.ajax({
		type : "POST",
		dataType : 'json',
		data: {
			"requestType" : "deleteSurvey",
			"surveyIds" :templateIds
		},
		   
		url : "../SurveyServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if(data.msg == "Session Expired"){
				document.location.href="./SessionExpiredLogout.html";
			}
			var surveyList = data.msg.surveyList;
			populateSurveyTable(surveyList);
			//$('#loaderdiv').hide();
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			//$('#loaderdiv').hide();
			//
		}
	});
		  }
		  else{
		  $('#loaderdiv').hide();
		  }
	});
	}else{
		$('#loaderdiv').show();
		jAlert("Please select atleast one survey","Warning");
		$('#loaderdiv').hide();
	}
	//$('#loaderdiv').hide();
	document.getElementById('assignedSelectAll').checked= false;
}

function populateTemplateTable(data)
{
	$('#table_id').dataTable().fnDestroy();
	var table = document.getElementById('dynamictable');
	table.innerHTML="";
	for(var i =0;i<data.length;i++)
		{
			var classDef = "checkbox1";
			if(data[i].usedInSurvey != 0)
				classDef = "checkbox";
			var name = data[i].templateName.replace(new RegExp(" ", 'g'), ":`:");
			var row = "<tr class='odd gradeX' style='width:100%' ><td align='center'><input type='checkbox' class="+classDef+" id=checkbox"+i+" /><td align='center'><img id="+name+" alt='Edit' src='../images/projects/edit_icon_new.png' height='' width='' style='cursor:pointer' onclick='editTemplate("+data[i].id+",this,"+data[i].platform+","+data[i].product+","+data[i].title+","+data[i].model+","+data[i].displayFeature+","+data[i].displayArea+","+data[i].item+","+data[i].usedInSurvey+")'></td></td><td>:templateName</td><td style='cursor: pointer' onclick='showSurveyListPopup("+data[i].id+")' align='right'>:usedInSurvey</td></tr>";
			
			row = row.replace(":templateName", data[i].templateName);
			row = row.replace(":usedInSurvey", data[i].usedInSurvey);
			
			$("#dynamictable").append(row);
			/*var row1 = document.createElement("tr");
			var td = document.createElement("td");
			row1.appendChild(td);
			table.appendChild(row1);*/
			document.getElementById('checkbox'+i).value = data[i].id;
			if(data[i].usedInSurvey != 0)
				{
					document.getElementById('checkbox'+i).checked = false;
					document.getElementById('checkbox'+i).disabled = true;
				}
		}
	 $('#table_id').DataTable({
		 responsive: true,
		    "bFilter": false,
		    "iDisplayLength":25,
		    "bSort": true,
		    "order": [[ 0, "desc" ]],
		    "fnDrawCallback": function () {
		    	$(".dataTables_scrollBody table").find('#thead1').css({"height":"0px"});
		    }
	  });
	  
	  $("#table_id_wrapper").css({"width":"98%","margin":"5px"});
	  $("#table_id_length").css({"width":"50%","margin":"12px"});
	  $("#table_id_info").css({"width":"50%", "padding-left":"10px"});
	  $("#table_id_paginate").css({"width":"50%"});
	  $( "table.reference th" ).addClass( "tableHeader" );
	  $(".dataTables_scroll").css({"width":"100%"});
	  $(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
	  $("a .current").css({"background-color":"#0770FF"});
	  //$(".dbListLeft").height($(".data").height()+20);
	  $('#loaderdiv').hide();
}


function populateTemplateList(data)
{
	var  dropDownType = 'basedontemplate';
	var elm = document.getElementById(dropDownType);
	$(elm).empty();
	if(data){
		for(var i=0;i<data.length;i++){
			var option = document.createElement("OPTION");
			
			option.setAttribute("value", data[i].templateName);
			option.innerHTML = data[i].templateName;
			elm.appendChild(option);
		}
	}
	
	
}
function getTemplateList(templateName)
{
	$('#loaderdiv').show();
	if(window.sessionStorage.length > 0){
		$.ajax({
			type : "POST",
			dataType : 'json',
			data: {
				"templateName" :sessionStorage.getItem('templatenameSearch')
			},
			   
			url : "../TemplateServlet",
			headers : {
				"cache-control" : "no-cache"
			},
			success : function(data, textStatus) {
				if(data.msg == "Session Expired"){
					document.location.href="./SessionExpiredLogout.html";
				}
				var templateList = data.msg.templateList;
				populateTemplateTable(templateList);
			},
			error : function(xhr, textStatus, errorThrown) {
				save = "false";
				errorMessage = "Unable to save Dashboard";
				//
			}
		});
	}else{
	$.ajax({
		type : "POST",
		dataType : 'json',
		data: {
			"templateName" :templateName
		},
		   
		url : "../TemplateServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if(data.msg == "Session Expired"){
				document.location.href="./SessionExpiredLogout.html";
			}
			var templateList = data.msg.templateList;
			populateTemplateTable(templateList);
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			//
		}
	});
	}
}

function callQuestionList()
{
	$('#loaderdiv').show();
	$('#loaderdiv').hide();
}

function callTemplateList()
{
	$('#loaderdiv').show();
	var templateName = document.getElementById('templatename').value;
	sessionStorage.setItem("templatenameSearch",document.getElementById('templatename').value);
	getTemplateList(templateName);
}




function displayPopUp()
{
	loadListOfResolution();
	loadListOfNoOfPictures();
	var option = document.getElementById('responseType');
	if(option.value == "SINGLE" || option.value == "MULTIPLE" || option.value == "YESNO")
		{
			/*var person = prompt("Please enter LOV Values (comma seperated)",document.getElementById("lov").value);
			//
			if (person != null) {
				document.getElementById("lov").setAttribute("value", person);
			    document.getElementById("lov").innerHTML = person;
			    document.getElementById("lov").value = person;
			    document.getElementById("lovdisplay").value = person;
			    document.getElementById("lovdisplay").innerHTML = person;
			    
			}
			else
				{
					document.getElementById("lov").setAttribute("value", "");
				    document.getElementById("lov").innerHTML = "";
				    document.getElementById("lov").value = "";
				}*/
			document.getElementById('lovdisplay').setAttribute("style", "display:inline");
			document.getElementById('help').setAttribute("style", "display:inline");
			if(option.value == "YESNO")
			document.getElementById("lov").value = "Yes;No";
		}
	else
		{
			document.getElementById("lov").setAttribute("value", "");
		    document.getElementById("lov").innerHTML = "";
		    document.getElementById("lov").value = "";
		    document.getElementById('lovdisplay').setAttribute("style", "display:none");
		    document.getElementById('help').setAttribute("style", "display:none");
		}
	if(option.value == "CAMERA")
	{
		document.getElementById('maxAllowedImages').setAttribute("style", "display:inline");
		document.getElementById('resolution').setAttribute("style", "display:inline");
	}
else
	{
		document.getElementById("allowedImages").setAttribute("value", "");
	    document.getElementById("allowedImages").innerHTML = "";
	    document.getElementById("allowedImages").value = "";
	    document.getElementById('maxAllowedImages').setAttribute("style", "display:none");
	    
	    document.getElementById("resolutionType").setAttribute("value", "");
	    document.getElementById("resolutionType").innerHTML = "";
	    document.getElementById("resolutionType").value = "";
	    document.getElementById('resolution').setAttribute("style", "display:none");
	}
}

function loadQuestion()
{
	$.ajax({
		type : "GET",
		dataType : 'json',
		data: "requestType=getQuestionList",
		   
		url : "../CreateTemplateServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if(data.msg == "Session Expired"){
				document.location.href="./SessionExpiredLogout.html";
			}
			var questionList = data.msg.questionList;
			populateQuestionDropDown(questionList);
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			//
		}
	});
}

function loadList()
{
	var dropDownType = 'responseType';
	var elm = document.getElementById(dropDownType);
	$(elm).empty();
	var selectOption = document.createElement("OPTION");
	selectOption.setAttribute("value", "");
	selectOption.innerHTML = "Select";
	selectOption.setAttribute("id", "Select");
	elm.appendChild(selectOption);
	var option = document.createElement("OPTION");
	
	option.setAttribute("value", "SINGLE");
	option.setAttribute("id", "SINGLE");
	option.innerHTML = "Single Select Response";
	elm.appendChild(option);
	
	var option1 = document.createElement("OPTION");
	
	option1.setAttribute("value", "MULTIPLE");
	option1.setAttribute("id", "MULTIPLE");
	option1.innerHTML = "Multi Select Response";
	elm.appendChild(option1);
	
	var option = document.createElement("OPTION");
	
	option.setAttribute("value", "YESNO");
	option.setAttribute("id", "YESNO");
	option.innerHTML = "Yes No Response";
	elm.appendChild(option);
	
	var option2 = document.createElement("OPTION");
	
	option2.setAttribute("value", "FLOAT");
	option2.setAttribute("id", "FLOAT");
	option2.innerHTML = "Number with Float";
	elm.appendChild(option2);

	
	var option3 = document.createElement("OPTION");
	
	option3.setAttribute("value", "NUMBER");
	option3.setAttribute("id", "NUMBER");
	option3.innerHTML = "Number without Float";
	elm.appendChild(option3);

	
	var option4 = document.createElement("OPTION");
	
	option4.setAttribute("value", "EMAIL");
	option4.setAttribute("id", "EMAIL");
	option4.innerHTML = "Email";
	elm.appendChild(option4);
	
	var option5 = document.createElement("OPTION");
	
	option5.setAttribute("value", "TEXT");
	option5.setAttribute("id", "TEXT");
	option5.innerHTML = "Text";
	elm.appendChild(option5);
	
	var option5 = document.createElement("OPTION");
	
	option5.setAttribute("value", "TEXTCONTROL");
	option5.setAttribute("id", "TEXTCONTROL");
	option5.innerHTML = "Text Area";
	elm.appendChild(option5);
	
	
	var option5 = document.createElement("OPTION");
	
	option5.setAttribute("value", "CAMERA");
	option5.setAttribute("id", "CAMERA");
	option5.innerHTML = "Camera";
	elm.appendChild(option5);
	
	
	var option5 = document.createElement("OPTION");
	
	option5.setAttribute("value", "DATE");
	option5.setAttribute("id", "DATE");
	option5.innerHTML = "Date Selector";
	elm.appendChild(option5);

	
	/*$(document.getElementById(dropDownType)).multipleSelect({
        filter: true,
        selectAll: false,
        allSelected: false,
        maxHeight: 250,
        single: true,
        placeholder:  'Select',
        position: {
            my: 'center',
            at: 'center'
            
           // only include the "of" property if you want to position
           // the menu against an element other than the button.
           // multiselect automatically sets "of" unless you explictly
           // pass in a value.
         }
    });
	$(document.getElementById(dropDownType)).multipleSelect('uncheckAll');
	$(".ms-search").css("width","100%");*/
	
}

function loadListOfResolution()
{
	var dropDownType = 'resolutionType';
	var elm = document.getElementById(dropDownType);
	$(elm).empty();
	
	var option1 = document.createElement("OPTION");
	
	option1.setAttribute("value", "Low");
	option1.setAttribute("id", "Low");
	option1.innerHTML = "Low";
	elm.appendChild(option1);
		
	var option2 = document.createElement("OPTION");
	
	option2.setAttribute("value", "High");
	option2.setAttribute("id", "High");
	option2.innerHTML = "High";
	elm.appendChild(option2);
	
}

function loadListOfOperationNames()
{
	var dropDownType = 'operationName';
	var elm = document.getElementById(dropDownType);
	$(elm).empty();
	
    var option7 = document.createElement("OPTION");
		
	option7.setAttribute("value", "in");
	option7.setAttribute("id", "in");
	option7.innerHTML = "in";
	elm.appendChild(option7);
	
	var option1 = document.createElement("OPTION");
	
	option1.setAttribute("value", "equal");
	option1.setAttribute("id", "equal");
	option1.innerHTML = "equal";
	elm.appendChild(option1);
		
	var option2 = document.createElement("OPTION");
	
	option2.setAttribute("value", "greaterorequal");
	option2.setAttribute("id", "greaterorequal");
	option2.innerHTML = "greaterorequal";
	elm.appendChild(option2);
	
    var option3 = document.createElement("OPTION");
	
	option3.setAttribute("value", "greater");
	option3.setAttribute("id", "greater");
	option3.innerHTML = "greater";
	elm.appendChild(option3);
  
	var option4 = document.createElement("OPTION");
	
	option4.setAttribute("value", "lessorequal");
	option4.setAttribute("id", "lessorequal");
	option4.innerHTML = "lessorequal";
	elm.appendChild(option4);
	
    var option5 = document.createElement("OPTION");
	
	option5.setAttribute("value", "less");
	option5.setAttribute("id", "less");
	option5.innerHTML = "less";
	elm.appendChild(option5);
	
    var option8 = document.createElement("OPTION");
	
	option8.setAttribute("value", "notin");
	option8.setAttribute("id", "notin");
	option8.innerHTML = "notin";
	elm.appendChild(option8);
	
}

function loadListOfNoOfPictures()
{
	var dropDownType = 'allowedImages';
	var elm = document.getElementById(dropDownType);
	$(elm).empty();
	
var selectOption = document.createElement("OPTION");
	
	selectOption.setAttribute("value", "");
	selectOption.innerHTML = "Select";
	selectOption.setAttribute("id", "Select");
	elm.appendChild(selectOption);
	
var option1 = document.createElement("OPTION");
	
	option1.setAttribute("value", "1");
	option1.setAttribute("id", "1");
	option1.innerHTML = "1";
	elm.appendChild(option1);
		
var option2 = document.createElement("OPTION");
	
	option2.setAttribute("value", "2");
	option2.setAttribute("id", "2");
	option2.innerHTML = "2";
	elm.appendChild(option2);
	
var option3 = document.createElement("OPTION");
	
	option3.setAttribute("value", "3");
	option3.setAttribute("id", "3");
	option3.innerHTML = "3";
	elm.appendChild(option3);
	
var option4 = document.createElement("OPTION");
	
	option4.setAttribute("value", "4");
	option4.setAttribute("id", "4");
	option4.innerHTML = "4";
	elm.appendChild(option4);
	
var option5 = document.createElement("OPTION");
	
	option5.setAttribute("value", "5");
	option5.setAttribute("id", "5");
	option5.innerHTML = "5";
	elm.appendChild(option5);
	
}
function oncreateTemplateCancel()
{
	deleteAllQuestion();
	renderTemplateList();
}




function AddQuestionList(shouldAddInDB, templateId)
{
	$('#loaderdiv').show();
	if(templateId == 2)
		templateId = document.getElementById('templateId').value;

	var question = document.getElementById('question').value;
	var mandatories = document.getElementsByName('ismandatory');
	var isMandatory = "";
	for (var i = 0, length = mandatories.length; i < length; i++) {
	    if (mandatories[i].checked) {
	        // do whatever you want with the checked radio
	    	isMandatory = mandatories[i].value;

	        // only one radio can be logically checked, don't check the rest
	        break;
	    }
	}
	
	var visiblities = document.getElementsByName('visiblity');
	var visiblity = "";
	for (var i = 0, length = visiblities.length; i < length; i++) {
	    if (visiblities[i].checked) {
	        // do whatever you want with the checked radio
	    	visiblity = visiblities[i].value;

	        // only one radio can be logically checked, don't check the rest
	        break;
	    }
	}
	
	var parentQuestion = document.getElementById('parentquestion').value;
	var parentQuestionValue = document.getElementById('parentquesvalue').value;
	var reportingTag = document.getElementById('reportingTags').value;
	
	var placementTag = false;
	var engagedTag = false;
	var contentTag = false;
	var fundedTag = false;
	var trainedTag = false;
	var demosTag = false;
	var itemsTag = false;
	
	
	if(reportingTag != "")
	{
		if(reportingTag == "placement")
		{
			placementTag= true;
			
		}else if(reportingTag == "engaged")
		{
			engagedTag=true;
			
		}else if(reportingTag == "content")
		{
			contentTag = true;
			
		}else if(reportingTag == "funded")
		{
			fundedTag = true;
			
		}else if(reportingTag == "trained")
		{
			trainedTag = true;
		}else if(reportingTag == "demos")
		{
			demosTag = true;
		}else if(reportingTag == "items")
		{
			itemsTag= true;
		}
	}
	
	
	
	var responseType = document.getElementById('responseType').value;
	var lov =""; 
	if(responseType == "SINGLE" || responseType == "MULTIPLE")
	{
		lov = document.getElementById('lov').value;
	}
	if(question == "")
	{
	jAlert('Please Enter Question Name', 'Warning');
	 return;
	}
	if(responseType == "")
		{
		 jAlert('Please Select Response Type', 'Warning');
		 return;
		}
	
	var requestType = "";
	
	if(shouldAddInDB == 1)
		requestType = "addQuestion";
	else
		requestType = "addQuestionToDB";
	var uncommitids = "";
	if(document.getElementById("uncommitids") != null)
		uncommitids = document.getElementById("uncommitids").value;
		
	
	var deleteQids = "";
	if(document.getElementById("deleteQids") != null)
		{
			if(document.getElementById("deleteQids").value != "")
			{
				
				deleteQids = document.getElementById("deleteQids").value;
			}
		
		}
	
	$.ajax({
		type : "POST",
		dataType : 'json',
		data: {
			"requestType" :requestType,
			"question" : question,
			"ismandatory" : isMandatory,
			"visiblity" : visiblity,
			"parentquestion" : parentQuestion,
			"parentquesvalue" : parentQuestionValue,
			"placement" : placementTag,
			"engaged" : engagedTag,
			"content" : contentTag,
			"funded" : fundedTag,
			"trained" : trainedTag,
			"demos" : demosTag,
			"items" : itemsTag,
			"responseType" : responseType,
			"lov" : lov,
			"templateId" : templateId,
			"uncommitids" : uncommitids,
			"deleteQids" : deleteQids,
			"surveyId" : surveyId
		},
		url : "../CreateTemplateServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if(data.msg == "Session Expired"){
				document.location.href="./SessionExpiredLogout.html";
			}
			var questionList = data.msg.questionList;
			var isUsed = 0;
			if(shouldAddInDB == 0)
				{
					isUsed = document.getElementById('isUsed');
				}
			
			populateUnCommitedQuestionIds(questionList, requestType);
			populateQuestionList(questionList, shouldAddInDB, isUsed);
			populateQuestionDropDown(questionList);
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

function populateUnCommitedQuestionIds(data, requestType)
{
	if(requestType != "addQuestionToDB")
		{
		document.getElementById("uncommitids").value = "";
		}
	for(var i =0;i<data.length;i++)
	{
		var qid = data[i].questionId;
		if(requestType == "addQuestionToDB" && data[i].status == "new")
		{
			if(document.getElementById("deleteQids").value == "")
				document.getElementById("deleteQids").value = qid;
			else
				document.getElementById("deleteQids").value = document.getElementById("deleteQids").value+","+ qid;
		}
		else if(requestType == "addQuestion")
		{
			
			if(document.getElementById("uncommitids").value == "")
					document.getElementById("uncommitids").value = qid;
				else
					document.getElementById("uncommitids").value = document.getElementById("uncommitids").value+","+ qid;
		}
		
		
	}
	
}




function moveSelected(){
	direction = "up";
    var arr = jQuery('#table_id tbody tr.row_selected');

    for(var i=0; i<arr.length; i++) {            
        var tr = arr[i];            
        var row = jQuery(tr);               // row to move.

        var prevRow;
    if(direction === "up")
        prevRow = jQuery(tr).prev();
    else
        prevRow = jQuery(tr).next();

    /* already at the top? */
    if(prevRow.length==0){  break; }    

    moveDataUp(row, prevRow);
    moveVisualSelectionUp(row, prevRow);
}   
}


/* the visual stuff that show which rows are selected */
function moveVisualSelectionUp(row, prevRow){
row.removeClass("row_selected");
prevRow.addClass("row_selected");
}

/* move the data in the internal datatable structure */
function moveDataUp(row, prevRow){      
var movedData = _tablePL.fnGetData(row[0]).slice(0);    // copy of row to move.
var prevData = _tablePL.fnGetData(prevRow[0]).slice(0); // copy of old data to be overwritten by above data.

// switch data around :)
_tablePL.fnUpdate(prevData , row[0], 0, false, false);  
_tablePL.fnUpdate(movedData , prevRow[0], 0, true, true);
}    


function moveUpBakup(ele)
{

    var index = $(ele).attr('index');
    if ((index-1) >= 0) {
        var datatable = $('#table_id').dataTable();
        var data = datatable.fnGetData();
        datatable.fnClearTable();
        data.splice((index-1), 0, data.splice(index,1)[0]);
        datatable.fnAddData(data);
      
    }
}


function moveUp(ele)
{

    var index = $(ele).attr('index');
    if ((index-1) >= 0) {
        var datatable = $('#table_id').dataTable();
        var data = datatable.fnGetData();
        //datatable.fnClearTable();
       
        questionList = [];
        var top = "";
        var jsonArr = [];
       
        for(var i = 0; i< data.length;i++)
        	{
        		var responseType = "";
        		var topType = "";
        		if(data[i][3].indexOf('single_select.png') != -1)
        			responseType = "SINGLE";
        		else if(data[i][3].indexOf('multiselect.png')!= -1)
        			responseType = "MULTIPLE";
        		else if(data[i][3].indexOf('yesno_response.png')!= -1)
        			responseType = "YESNO";        		
        		else if(data[i][3].indexOf('numer_float.png')!= -1)
        			responseType = "FLOAT";
        		else if(data[i][3].indexOf('number.png')!= -1)
        			responseType = "NUMBER";
        		else if(data[i][3].indexOf('email.png')!= -1)	
        			responseType = "EMAIL";
        		else if(data[i][3].indexOf('text.png')!= -1)
        			responseType = "TEXT";
        		else if(data[i][3].indexOf('text_area.png')!= -1)
        			responseType = "TEXTCONTROL";
        		else if(data[i][3].indexOf('camera.png')!= -1)
        			responseType = "CAMERA";
        		else if(data[i][3].indexOf('date_selector.png')!= -1)
        			responseType = "DATE";
        		
        		if(top != "" && top[3].indexOf('single_select.png')!= -1)
        			topType = "SINGLE";
        		else if(top != "" && top[3].indexOf('multiselect.png')!= -1)
        			topType = "MULTIPLE";
        		else if(top != "" && top[3].indexOf('yesno_response.png')!= -1)
        			topType = "YESNO";
        		else if(top != "" && top[3].indexOf('numer_float.png')!= -1)
        			topType = "FLOAT";
        		else if(top != "" && top[3].indexOf('number.png')!= -1)
        			topType = "NUMBER";
        		else if(top != "" && top[3].indexOf('email.png')!= -1)
        			topType = "EMAIL";
        		else if(top != "" && top[3].indexOf('text.png')!= -1)
        			topType = "TEXT";
        		else if(top != "" && top[3].indexOf('text_area.png')!= -1)
        			topType = "TEXTCONTROL";
        		else if(top != "" && top[3].indexOf('camera.png')!= -1)
        			topType = "CAMERA";
        		else if(top != "" && top[3].indexOf('date_selector.png')!= -1)
        			topType = "DATE";
        		
        		 var conditionalImg = "";
        		 if(data[i][1].indexOf('hidden_icon.png') != -1)
        			 conditionalImg = 1;
         		else if(data[i][1].indexOf('hidden_icon_condition.png') != -1)
         			conditionalImg = 2;
        		 
        		 var topConditionalImg = "";
     	   		if(top != "" && top[1].indexOf('hidden_icon.png')!= -1)
     	   			topConditionalImg = 1;
     			else if(top != "" && top[1].indexOf('hidden_icon_condition')!= -1)
     				topConditionalImg = 2;
     	   		
        		 //changes for isMandatory column
        		var isMandatory = "";
        	   	if(data[i][4].indexOf('Check_Icon_16p.png') != -1)
        	   			isMandatory = 0;
        	   	else if(data[i][4].indexOf('cancel_1.png') != -1)
        	   			isMandatory = 1;
        	   		
        	   	var topisMandatory = "";
        	   	if(top != "" && top[4].indexOf('Check_Icon_16p.png')!= -1)
        	   			topisMandatory = 0;
        		else if(top != "" && top[4].indexOf('cancel_1.png')!= -1)
        				topisMandatory = 1;  
        		
        		
        		 
        		if(i == index-1)
        			top = data[i];
        		else if (i == index)
        			{
        				jsonArr.push({
	            			questionId: data[i][0],
	            			visibility:conditionalImg,
	            			question: data[i][2],
	            			responseType : responseType,
	            			isMandatory : isMandatory,
	            			reportingTag : data[i][5],
	            			lov : questionIdLovMap[data[i][0]] 
	            		});
	        			jsonArr.push({
	            			questionId: top[0],
	            			visibility:topConditionalImg,
	            			question: top[2],
	            			responseType : topType,
	            			isMandatory : topisMandatory,
	            			reportingTag : top[5],
	            			lov : questionIdLovMap[top[0]]
	            		});
        			}
        		else
        			{
        				jsonArr.push({
	            			questionId: data[i][0],
	            			visibility:conditionalImg,
	            			question: data[i][2],
	            			responseType : responseType,
	            			isMandatory : isMandatory,
	            			reportingTag : data[i][5],
	            			lov : questionIdLovMap[data[i][0]]
	            		});
        			}
        		
    	   	}
        populateSurveyQuestionTable(jsonArr);
        
    }
}

function moveDown1(ele)
{

    var index = $(ele).attr('index');
    var datatable = $('#table_id').dataTable();
    var data = datatable.fnGetData();
    var indexnew = parseInt(index)+1;
    if (indexnew < data.length) {
         questionList = [];
        var top = "";
        var jsonArr = [];
        for(var i = 0; i< data.length;i++)
        	{
        	
        	var responseType = "";
    		var topType = "";
    		if(data[i][3].indexOf('single_select.png') != -1)
    			responseType = "SINGLE";
    		else if(data[i][3].indexOf('multiselect.png')!= -1)
    			responseType = "MULTIPLE";
    		else if(data[i][3].indexOf('yesno_response.png')!= -1)
    			responseType = "YESNO";        		
    		else if(data[i][3].indexOf('numer_float.png')!= -1)
    			responseType = "FLOAT";
    		else if(data[i][3].indexOf('number.png')!= -1)
    			responseType = "NUMBER";
    		else if(data[i][3].indexOf('email.png')!= -1)	
    			responseType = "EMAIL";
    		else if(data[i][3].indexOf('text.png')!= -1)
    			responseType = "TEXT";
    		else if(data[i][3].indexOf('text_area.png')!= -1)
    			responseType = "TEXTCONTROL";
    		else if(data[i][3].indexOf('camera.png')!= -1)
    			responseType = "CAMERA";
    		else if(data[i][3].indexOf('date_selector.png')!= -1)
    			responseType = "DATE";
    		
    		if(top != "" && top[3].indexOf('single_select.png')!= -1)
    			topType = "SINGLE";
    		else if(top != "" && top[3].indexOf('multiselect.png')!= -1)
    			topType = "MULTIPLE";
    		else if(top != "" && top[3].indexOf('yesno_response.png')!= -1)
    			topType = "YESNO";
    		else if(top != "" && top[3].indexOf('numer_float.png')!= -1)
    			topType = "FLOAT";
    		else if(top != "" && top[3].indexOf('number.png')!= -1)
    			topType = "NUMBER";
    		else if(top != "" && top[3].indexOf('email.png')!= -1)
    			topType = "EMAIL";
    		else if(top != "" && top[3].indexOf('text.png')!= -1)
    			topType = "TEXT";
    		else if(top != "" && top[3].indexOf('text_area.png')!= -1)
    			topType = "TEXTCONTROL";
    		else if(top != "" && top[3].indexOf('camera.png')!= -1)
    			topType = "CAMERA";
    		else if(top != "" && top[3].indexOf('date_selector.png')!= -1)
    			topType = "DATE";
    		
    		

   		 var conditionalImg = "";
   		 if(data[i][1].indexOf('hidden_icon.png') != -1)
   			 conditionalImg = 1;
    		else if(data[i][1].indexOf('hidden_icon_condition.png') != -1)
    			conditionalImg = 2;
   		 
   		var topConditionalImg = "";
   		if(top != "" && top[1].indexOf('hidden_icon.png')!= -1)
   			topConditionalImg = 1;
		else if(top != "" && top[1].indexOf('hidden_icon_condition')!= -1)
			topConditionalImg = 2;
   		
   		 //changes for isMandatory column 
   		var isMandatory = "";
   		if(data[i][4].indexOf('Check_Icon_16p.png') != -1)
   			isMandatory = 0;
   		else if(data[i][4].indexOf('cancel_1.png') != -1)
   			isMandatory = 1;
   		
   		var topisMandatory = "";
   		if(top != "" && top[4].indexOf('Check_Icon_16p.png')!= -1)
   			topisMandatory = 0;
		else if(top != "" && top[4].indexOf('cancel_1.png')!= -1)
			topisMandatory = 1;   		
   		
        		if(i == (indexnew-1))
        			top = data[i];
        		else if (i == indexnew)
        			{
        			jsonArr.push({
            			questionId: data[i][0],
            			visibility:conditionalImg,
            			question: data[i][2],
            			responseType : responseType,
            			isMandatory : isMandatory,
            			reportingTag : data[i][5],
            			lov : questionIdLovMap[data[i][0]] 
            		});
        			jsonArr.push({
            			questionId: top[0],
            			visibility:topConditionalImg,
            			question: top[2],
            			responseType : topType,
            			isMandatory : topisMandatory,
            			reportingTag : top[5],
            			lov : questionIdLovMap[top[0]] 
            		});
        		}
        		else
        			{
        				jsonArr.push({
	            			questionId: data[i][0],
	            			visibility:conditionalImg,
	            			question: data[i][2],
	            			responseType : responseType,
	            			isMandatory : isMandatory,
	            			reportingTag : data[i][5],
	            			lov : questionIdLovMap[data[i][0]] 
	            		});
        			}
        	}
        populateSurveyQuestionTable(jsonArr);
        
    }
}

function showSurveyListPopup(templateId)
{
	$('#loaderdiv').show();
	document.getElementById('usedSurveyList').innerHTML="";
	 $( "#dialog" ).dialog({
		 resizable: true,
		 height:300,
		 width:500,
		 modal: true,
		 open: function(event, ui) { $(".ui-dialog-titlebar-close").hide();},
		 buttons: [
		           {
		               text: "Cancel",
		               "class": 'btn',
		               "style": 'background-color:#FFFFFF;height:35px;color:#000000;font-family: helvetica;font-weight: bold;text-decoration:underline;border:0px;outline: 0px;',
		               click: function() {
		            	   $( this ).dialog( "close" );
		               }
		           }
		       ]
		 });
	 var table = document.createElement("table");
	 $.ajax({
			type : "POST",
			dataType : 'json',
			data: {
				"requestType" : "getUsedSurvey",
				"templateId" : templateId
			},
			   
			url : "../CreateTemplateServlet",
			headers : {
				"cache-control" : "no-cache"
			},
			success : function(data, textStatus) {
				if(data.msg == "Session Expired"){
					document.location.href="./SessionExpiredLogout.html";
				}
				
				for(var i=0; i< data.msg.surveyList.length; i++)
					{
						var tr = document.createElement("tr");
						var td = document.createElement("td");
						var label = document.createElement("label");
						label.setAttribute("value", data.msg.surveyList[i].name);
						label.innerHTML = (i+1)+")"+" "+data.msg.surveyList[i].name;
						label.setAttribute("style", "font-size:13px;font-weight:normal");
						td.appendChild(label);
						tr.appendChild(td);
						document.getElementById('usedSurveyList').appendChild(tr);
						//table.appendChild(tr);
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
