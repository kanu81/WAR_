var projectTypeList;
var projectInfo;
var selectedSurveys;

function assignSurveys(){
	
	$('#loaderdiv').show();
	$("#data").empty();
	$("#data").load("create_Project_Step_3.html",function()
	{
		//projectId = 13113;
		$('.content').hide();
		$('.content2').hide();
		$('.wbDatePicker').datepickerWB({
					autoclose: true,
					format: 'mm/dd/yy'
				});
		 if(action == 'edit')
		 {
			 showDBAndPageTitleOnTopOfReports("Project List","Edit Project","projectListLoad()");
		 }else
		 {
			 showDBAndPageTitleOnTopOfReports("Project List","Create New Project","projectListLoad()");
		 }
		//$( "#tabs" ).tabs();
		$('#table_id').dataTable().fnDestroy();
		loadTabs();
		//loadSurveyList();
		 $('#table_id').DataTable({
			    responsive: true,
			    "bFilter": false,
			    "iDisplayLength":25,
			    "fnDrawCallback": function () {
			    	$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
			    }
			    
		 });
		 
		loadAssignedSurveyList();
		loadSurveyList('assignSurvey');
		//$('#loaderdiv').hide();
		
		
		});
	}




function loadSurveyList(flag)
{
	//alert(flag);
	$('#loaderdiv').show();
	var draft = '';
	/*if($("#draft").prop('checked') == true){
		draft = '1';
	}*/
	var published = 2;
	/*if($("#published").prop('checked') == true){
		published = '2';
	}*/
	
	
	var closed = '';
	/*if($("#closedBox").prop('checked') == true){
		closed = '3';
	}*/
	
	$.ajax({
		type : "GET",
		dataType : 'json',
		data: "installId=2&status1="+draft+"&status2="+published+"&status3="+closed+"&currentlyUsed=&surveyName="+document.getElementById('surveyName').value+
		"&questionLike=&activeStartDate=&activeEndDate=&createdStartDate="
		+document.getElementById('startCreation').value+"&createdEndDate="+document.getElementById('endCreation').value+"&projectId="+projectId+"&flag="+flag,
		   
		url : "../SurveyServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if(data.msg == "Session Expired"){
				document.location.href="./SessionExpiredLogout.html";
			}
			var surveyList = data.msg.surveyList;
			//alert(JSON.stringify(surveyList));
			 $('#table_id').dataTable().fnDestroy();
			 var elm = document.getElementById('tableBody');
			 $(elm).empty();
			 if(surveyList != null)
			 {
				 loadSurveysTable(surveyList,'tableBody');
			 }
			 
			 $('#table_id').DataTable({
				    responsive: true,
				    "bFilter": false,
				    "iDisplayLength":25,
				    "fnDrawCallback": function () {
				    	$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
				    }
				    
			 });
			 
			 $("#table_id_wrapper").css({"width":"100%","margin":"5px"});
			 //$("#table_id_length").css({"width":"50%","margin":"5px"});
			 //$("#table_id_info").css({"width":"50%"});
			 //$("#table_id_paginate").css({"width":"50%"});
			 $( "table.reference th" ).addClass( "tableHeader" );
			 $(".dataTables_scroll").css({"width":"100%"});
			 $(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
			 $("a .current").css({"background-color":"#0770FF"});
			// $(".dbListLeft").height($(".data").height()+20);
			 //$("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
			 $(".gradeX td").css({"fongt-size":"16px"});
			 
			$('#loaderdiv').hide();
			
			//populateSurveyTable(surveyList);
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			////alert("fail...");
		}
	});
	
	
}

function onClearOnSurveyList()
{
	
	/*$("#draft").prop("checked", true);
	$("#published").prop("checked", true);
	$("#closedBox").prop("checked", true);*/
	document.getElementById('surveyName').value = "";
	//document.getElementById('startCreation').value = "";
	//document.getElementById('endCreation').value="";
	document.getElementById('startCreation').value="";
	document.getElementById('endCreation').value="";
	loadSurveyList('');
}




function loadAssignedSurveyList()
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
			
			 $('#assigned_store_table').dataTable().fnDestroy();
			 var elm = document.getElementById('tableBody1');
			 $(elm).empty();
			 var assignedSurveys = data.msg.surveyList;
			 if(assignedSurveys != null)
			 {
				 loadAssignedSurveysTable(assignedSurveys,'tableBody1');	 
			 }
			 
			 $('#assigned_store_table').DataTable({
				    responsive: true,
				    "bFilter": false,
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
			jAlert('Unable to load data', 'Error');
			//document.getElementById('data').innerHTML = errorMessage;
			//displayMsg();
		}
	});
	
	
}

function handleSelectAll(ele)
{
	 //$("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
	 var oTable = $('#table_id').dataTable();
     var nNodes = oTable.fnGetNodes();
     $email_box=$('.checkbox',nNodes);
    
     
	if ($(ele).is(":checked"))
	{
		$email_box.attr("checked", "checked");
	
	}else
	{
		 $email_box.removeAttr("checked");
	
	}
}

function onSelectOrUnselect(ele)
{
	 //$("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
	if ($(ele).is(":checked"))
	{
		
	}else
	{
		$("#selectAll").prop("checked", false);
	}
}

function handleAssignSelectAll(ele)
{
	 //$("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
	 var oTable = $('#assigned_store_table').dataTable();
     var nNodes = oTable.fnGetNodes();
     $email_box=$('.checkbox1',nNodes);
    
     
	if ($(ele).is(":checked"))
	{
		$email_box.attr("checked", "checked");
	
	}else
	{
		 $email_box.removeAttr("checked");
	
	}
	
	
}

function onSelectOrUnselectAssignSurveys(ele)
{
	 //$("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
	if ($(ele).is(":checked"))
	{
		
	}else
	{
		$("#assignedSelectAll").prop("checked", false);
	}
}

function assignSurveysBtn()
{
	$('#loaderdiv').show();
	var oTable = $('#table_id').dataTable();
	var checkedVals = $('input:checked', oTable.fnGetNodes()).map(function() {
	    return this.id;
	}).get();
	
	if(checkedVals == '')
	{
		jAlert('Please select a survey','Warning');
		$('#loaderdiv').hide();
	}else
	{
		$.ajax({
			type : "POST",
			dataType : 'json',
			async : true,
			url : "../AssignSurveyServlet",
			headers : {
				"cache-control" : "no-cache"
			},
			 data: {
				   "action" : "assignSurveys",
				   "Surveys" : encodeURIComponent(checkedVals.join(",")),
				   //"projectId" : document.getElementById('projectId').value
				   "projectId" : projectId
				  },
			success : function(data, textStatus) 
			{
				loadAssignedSurveyList();
				loadSurveyList('assignSurvey2');
				//$('#loaderdiv').hide();
			},
			error : function(xhr, textStatus, errorThrown) {
				//save = "false";
				//errorMessage = "<table style='width:100%; height:100%;background-color:#fff; border-radius:15px;'><tr><td styel='width:100%; height:100%;' align='center' valign='center'><span style='color:red'>Sorry, Requested action cannot be performed.</span></td></tr></table>";
				jAlert('Unable to load data', 'Error');
				$('#loaderdiv').hide();
				//document.getElementById('data').innerHTML = errorMessage;
				//displayMsg();
			}
		});
	}
	
}


function removeAssignSurveysBtn()
{
	$('#loaderdiv').show();
	 var oTable = $('#assigned_store_table').dataTable();
		var checkedVals = $('input:checked', oTable.fnGetNodes()).map(function() {
		    return this.id;
		}).get();
	
	if(checkedVals == '')
	{
		jAlert('Please select a store');
		$('#loaderdiv').hide();
	}else
	{
		$.ajax({
			type : "POST",
			dataType : 'json',
			async : true,
			url : "../AssignSurveyServlet",
			headers : {
				"cache-control" : "no-cache"
			},
			 data: {
				   "action" : "removeAssignSurveys",
				   "Surveys" : encodeURIComponent(checkedVals.join(",")),
				   //"projectId" : document.getElementById('projectId').value
				   "projectId" : projectId
				  },
			success : function(data, textStatus) 
			{
				loadAssignedSurveyList();
				$('#loaderdiv').hide();
			},
			error : function(xhr, textStatus, errorThrown) {
				//save = "false";
				//errorMessage = "<table style='width:100%; height:100%;background-color:#fff; border-radius:15px;'><tr><td styel='width:100%; height:100%;' align='center' valign='center'><span style='color:red'>Sorry, Requested action cannot be performed.</span></td></tr></table>";
				jAlert('Unable to load data', 'Error');
				$('#loaderdiv').hide();
				//document.getElementById('data').innerHTML = errorMessage;
				//displayMsg();
			}
		});
	}
	
}


function loadSurveysTable(SurveysList,tbody)
{
	var elm = document.getElementById(tbody);
	$(elm).empty();
	if(SurveysList != null)
	{
		for(var i = 0; SurveysList.length && SurveysList[i]; i++)
		{
			var value = '';
			if(SurveysList[i].status == '1')
			{
				value = 'Draft';
			}else if(SurveysList[i].status == '2')
			{
				value = 'Active';
			}else if(SurveysList[i].status == '3')
			{
				value = 'Closed';
			}
			$(elm).append("<tr class='odd gradeX tblTr' style='width:100%'><td><input type='checkbox' class='checkbox' id="+SurveysList[i].id+" onchange='onSelectOrUnselect(this)'/></td> <td class='tblTd'>"+SurveysList[i].name+"</td>  <td class='tblTd'>"+value+"</td> </tr>");
		}
	}
	
}
 

function loadAssignedSurveysTable(SurveysList,tbody)
{
	var elm = document.getElementById(tbody);
	$(elm).empty();
	
	if(SurveysList != null)
	{
		for(var i = 0; SurveysList.length && SurveysList[i]; i++)
		{
			var value = '';
			if(SurveysList[i].status == '1')
			{
				value = 'Draft';
			}else if(SurveysList[i].status == '2')
			{
				value = 'Active';
			}else if(SurveysList[i].status == '3')
			{
				value = 'Closed';
			}
			for(var i = 0; SurveysList.length && SurveysList[i]; i++)
			{
				$(elm).append("<tr class='odd gradeX tblTr' style='width:100%'><td><input type='checkbox' class='checkbox1' id="+SurveysList[i].id+" onchange='onSelectOrUnselectAssignSurveys(this)'/></td> <td class='tblTd'>"+SurveysList[i].name+"</td> </tr>");
				if((SurveysList[i].responses == '1' || SurveysList[i].responses == 1))
				{
					document.getElementById(SurveysList[i].id).disabled = true;
					$(document.getElementById(SurveysList[i].id)).removeClass( "checkbox1" );
					
			        
			        /*$(document.getElementById(SurveysList[i].id)).hover(function(e) {
			          $('#pop-up').show();
			      
			        }, function() {
			          $('#pop-up').hide();
			        });
			        
			        $(document.getElementById(SurveysList[i].id)).mousemove(function(e) {
			          $("#pop-up").css('top', e.pageY + moveDown).css('left', e.pageX + moveLeft);
			        });*/
					
				}
			}
			
			
		}
	}
	
}






