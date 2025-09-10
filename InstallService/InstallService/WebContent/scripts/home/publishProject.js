var projectTypeList;
var projectInfo;
var selectedSurveys;
var boxUrl;
var isBoxPublicUrl;
function publishProject(){
	$('#loaderdiv').show();
	$("#data").empty();
	$("#data").load("publishProject.html",function()
	{
		//projectId = 13111;
		if(viewFromProjectList)
		{
			 showDBAndPageTitleOnTopOfReports("Project List","Preview Project","projectListLoad()");
			 document.getElementById('publishBtn').value = "Close";
			 document.getElementById('publishBtn').onClick="projectListLoad()";
		}else if(action == 'edit')
		 {
			 showDBAndPageTitleOnTopOfReports("Project List","Edit Project","projectListLoad()");
			 document.getElementById('publishBtn').value = "Close";
			 document.getElementById('publishBtn').onClick="projectListLoad()";
		 }else
		 {
			 showDBAndPageTitleOnTopOfReports("Project List","Create New Project","projectListLoad()");
		 }
		//$( "#tabs" ).tabs();
		 loadProjectInfoInPublish();
		 loadAssignedStoreListInPublish();
		 loadAssignedSurveyListInPublish();
		 loadFilesAndFoldersFromBox();
		 $('#table_id').dataTable().fnDestroy();

		//$('#loaderdiv').hide();
		
		
		});
	}

function loadProjectInfoInPublish()
{
	boxUrl	=	"";
	$('#loaderdiv').show();
	
    $.ajax({
		type : "POST",
		dataType : 'json',
		async : false,
		url : "../CreateProjectServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "getProjectInfoInPublish",
			   "projectId" : projectId
			  },
		success : function(data, textStatus) 
		{
			
			 if(data.projectList != null)
			 {
				 var projObj = data.projectList.projectList[0];
				 
				 document.getElementById('projectName').innerHTML=projObj.projectName;
				 document.getElementById('stores').innerHTML=projObj.noOfStores;
				 document.getElementById('startDate').innerHTML=projObj.startDate;
				 document.getElementById('endDate').innerHTML=projObj.endDate;
				 document.getElementById('status').innerHTML=projObj.status;
				 document.getElementById('instructions').innerHTML=projObj.instructions;
				 if(projObj.boxUrl != '' && projObj.boxUrl != null && projObj.boxUrl != undefined )
				 {
					 document.getElementById("boxUrlInPreview").href = projObj.boxUrl;
				 }
				 isBoxPublicUrl	=	projObj.boxUrlPublicAccess;
			 }
			 
			$('#loaderdiv').hide();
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

function loadFilesAndFoldersFromBox() {
	var boxPublicUrl	=	"";
	var boxFolderId	=	"";
	//boxUrl	=	"https://app.box.com/signup/collablink/d_2656966013/73578239a765e";
	//alert("isBoxPublicUrl: "+ isBoxPublicUrl + ", boxUrl: " + boxUrl);
	var urlChnks	=	boxUrl.split("/");
	
	if(isBoxPublicUrl == "Y") {
		if(urlChnks.length == 7) {
			for(var urlIndex=0; urlIndex<5; urlIndex++) {
				if(urlIndex == 4) {
					boxPublicUrl	+=	urlChnks[urlIndex];
				}
				else {
					boxPublicUrl	+=	urlChnks[urlIndex]	+	"/";
				}
			}
		}
		else {
			jalert("Invalid box url");
			return;
		}
		
		boxFolderId		= 	urlChnks[urlChnks.length - 1];
	}
	else {
		for(chnkIndex in urlChnks){
			var urlChnk	=	urlChnks[chnkIndex];	
			if(urlChnk.contains("d_")) {
				var folderNameChnks	=	urlChnk.split("_");
				boxFolderId	=	folderNameChnks[1];
			}
		}	
	}
	
	//alert("boxPublicUrl: " + boxPublicUrl + ", boxFolderId: " + boxFolderId);
	
	if(boxFolderId != "") {
		fetchBoxFolderFiles(boxFolderId, boxPublicUrl);
	}
	
}

function fetchBoxFolderFiles(boxFolderId, boxPublicUrl) {
$('#loaderdiv').show();
	//alert("boxFolderId:" + boxFolderId);
    $.ajax({
		type : "POST",
		dataType : 'json',
		async : false,
		url : "../BoxFilesServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "boxFolderId" : boxFolderId, 
			   "boxPublicUrl" : boxPublicUrl
			  },
		success : function(data, textStatus) 
		{
			//alert(JSON.stringify(data));
			$('#loaderdiv').hide();
			if(data != null && data.boxResp != null) {
				showBoxFilesAndFoldersInPublishProjectDiv(data.boxResp, boxPublicUrl);	
			}
			else {
				var dataDiv = document.getElementById("boxFiles");
				dataDiv.innerHTML	=	"";
				var errorMessage = "<table style='width:100%; height:80px;background-color:#fff; border-radius:15px;'><tr><td styel='width:100%; height:80px;' align='center' valign='center'><span style='color:red'>Your not authorized to see box.net content for given url (or) There is a problem with box login</span></td></tr></table>";
				dataDiv.innerHTML = errorMessage;
			}
			
			
			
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


function publishProjectInPublish()
{


	$('#loaderdiv').show();
	
    $.ajax({
		type : "POST",
		dataType : 'json',
		async : false,
		url : "../CreateProjectServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "publishProject",
			   "projectId" : projectId
			  },
		success : function(data, textStatus) 
		{
			
			projectListLoad();
			$('#loaderdiv').hide();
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





function loadAssignedSurveyListInPublish()
{
	$('#loaderdiv').show();
	
    $.ajax({
		type : "POST",
		dataType : 'json',
		async : false,
		url : "../AssignSurveyServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "getAssignedSurveys",
			   "projectId" : projectId
			  },
		success : function(data, textStatus) 
		{
			
			 $('#assigned_survey_table').dataTable().fnDestroy();
			 var elm = document.getElementById('tableBody1');
			 $(elm).empty();
			 var surveyList = data.msg.surveyList;
			 if(surveyList != null)
			 {
				 loadAssignedSurveysTableInPublish(surveyList,'tableBody1');	 
			 }
			 
			 $('#assigned_survey_table').DataTable({
				    responsive: true,
				    "bFilter": false,
				    "iDisplayLength":25,
				    "fnDrawCallback": function () {
				    	$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
				    }
				    
			 });
			 
			 $("[name='my-checkbox']").bootstrapSwitch();
			 
			 $('input[name="my-checkbox"]').on('switchChange.bootstrapSwitch', function(event, state) {
				  
				 
				 if(state == true)
				 {
					 state = 0;
				 }else
				 {
					 state = 1;
				 }
				 updateVisibilityOfSurvey(this.id,state);
				  
				});
			 
			 $("#assigned_survey_table").css({"width":"100%","margin":"5px"});
			 $(".dataTables_scrollHeadInner").css({"padding-right":"100%","margin":"0px"});
			 
			$("#assigned_survey_table").css({"margin":"0px"});
			//$("#assigned_store_table_info").css({"width":"50%"});
			//$("#assigned_store_table_paginate").css({"width":"50%"});
			 $( "table.reference th" ).addClass( "tableHeader" );
			// $(".dataTables_scroll").css({"width":"100%"});
			 $(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
			 $("a .current").css({"background-color":"#0770FF"});
			// $(".dbListLeft").height($(".data").height()+20);
			 //$("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
			 $(".gradeX td").css({"fongt-size":"16px"});
			 
			$('#loaderdiv').hide();
		},
		error : function(xhr, textStatus, errorThrown) {
			//save = "false";
			//errorMessage = "<table style='width:100%; height:100%;background-color:#fff; border-radius:15px;'><tr><td styel='width:100%; height:100%;' align='center' valign='center'><span style='color:red'>Sorry, Requested action cannot be performed.</span></td></tr></table>";
			jAlert("Error while getting Assigned Survey List",'Error');
			//document.getElementById('data').innerHTML = errorMessage;
			//displayMsg();
		}
	});
	
	
}


function updateVisibilityOfSurvey(surveyId,value)
{
	  $.ajax({
			type : "POST",
			dataType : 'json',
			async : false,
			url : "../AssignSurveyServlet",
			headers : {
				"cache-control" : "no-cache"
			},
			 data: {
				   "action" : "updateVisibility",
				   "projectId" : projectId,
				   "surveyId" : surveyId,
				   "value" : value
				  },
			success : function(data, textStatus) 
			{
				
			},
			error : function(xhr, textStatus, errorThrown) {
				//save = "false";
				//errorMessage = "<table style='width:100%; height:100%;background-color:#fff; border-radius:15px;'><tr><td styel='width:100%; height:100%;' align='center' valign='center'><span style='color:red'>Sorry, Requested action cannot be performed.</span></td></tr></table>";
				jAlert("Error while updating",'Error');
				//document.getElementById('data').innerHTML = errorMessage;
				//displayMsg();
			}
		});
}

 

function loadAssignedSurveysTableInPublish(SurveysList,tbody)
{
	var elm = document.getElementById(tbody);
	$(elm).empty();
//	alert("SurveysList --- " + JSON.stringify(SurveysList));
	if(SurveysList != null)
	{
		for(var i = 0; SurveysList.length && SurveysList[i]; i++)
		{
			var value = '';
			if(SurveysList[i].status == '' || SurveysList[i].status == '0')
			{
				value = 'checked';
			}
			//for(var i = 0; SurveysList.length && SurveysList[i]; i++)
			//{
				$(elm).append("<tr class='odd gradeX tblTr' style='width:100%'><td align='center'><img id='view_'"+SurveysList[i].id+" alt='View' src='../images/home/arrow.png' height='' width='' style='padding-left:10px;cursor:pointer' onclick='previewAssisgnedSurvey("+SurveysList[i].id+")'></td><td class='tblTd'>"+SurveysList[i].name+"</td> <td class='tblTd' align='center'><input type='checkbox' id='"+SurveysList[i].id+"' name='my-checkbox' data-on-text='YES' data-off-text='NO' onColor='success' offColor='danger' data-size='mini' "+value+"></td></tr>");
			//}
		} 
	}
	
}



function loadAssignedStoreListInPublish()
{
	$('#loaderdiv').show();
	
    $.ajax({
		type : "POST",
		dataType : 'json',
		async : false,
		url : "../AssignStoresServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "getAssignedStores",
			   "assignedMerchant" : "",
			   "assignedTerritory" : "",
			   "city" : "",
			   "name" :"",
			   "number" : "",
			   "dm" :"",
			   "projectId" : projectId
			   
			  },
		success : function(data, textStatus) 
		{
			
			 $('#assigned_store_table').dataTable().fnDestroy();
			 var elm = document.getElementById('tableBody1');
			 $(elm).empty();
			 if(data.assignedStoreList != null)
			 {
				 loadAssignedStoresTableInPublish(data.assignedStoreList.assignStoreList,'tableBody');
			 }
			 
			 $('#assigned_store_table').DataTable({
				    responsive: true,
				    "bFilter": false,
				    "scrollX": true,
				    "iDisplayLength":25,
				    "fnDrawCallback": function () {
				    	$(".dataTables_scrollBody table").find('#thead1').css({"height":"0px"});
				    }
			 });
			 
			 $("#assigned_store_table").css({"width":"100%","margin":"5px"});
			 $(".dataTables_scrollHeadInner").css({"padding-right":"100%","margin":"0px"});
			 
			$("#assigned_store_table").css({"margin":"0px"});
			//$("#assigned_store_table_info").css({"width":"50%"});
			//$("#assigned_store_table_paginate").css({"width":"50%"});
			 $( "table.reference th" ).addClass( "tableHeader" );
			// $(".dataTables_scroll").css({"width":"100%"});
			 $(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
			 $("a .current").css({"background-color":"#0770FF"});
			// $(".dbListLeft").height($(".data").height()+20);
			 //$("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
			 $(".gradeX td").css({"fongt-size":"16px"});
			 
			$('#loaderdiv').hide();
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


function loadAssignedStoresTableInPublish(storesList,tbody)
{
	var elm = document.getElementById(tbody);
	$(elm).empty();
	if(storesList != null)
	{
		for(var i = 0; storesList.length && storesList[i]; i++)
		{
			$(elm).append("<tr class='odd gradeX tblTr' style='width:100%'><td class='tblTd'>"+storesList[i].storeName+"</td> <td class='tblTd'>"+storesList[i].address+"</td> <td class='tblTd'>"+storesList[i].city+"</td> <td class='tblTd'>"+storesList[i].state+"</td> <td class='tblTd' align='right'>"+storesList[i].zip+"</td> <td class='tblTd'>"+storesList[i].territory+"</td>	<td class='tblTd'>"+storesList[i].rep+"</td></tr>");
		}
	}
	
}

function previewAssisgnedSurvey(surveyId){
	previewSurvey(surveyId);
}







