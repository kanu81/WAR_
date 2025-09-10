var id = "";

function storeView(storeId){
	//alert("storeView");
	$('#loaderdiv').show();
	$("#data").empty();
	$("#data").load("storeView.html",function()
	{
		$('.wbDatePicker').datepickerWB({
			autoclose: true,
			format: 'mm/dd/yy',
		});
		showDBAndPageTitleOnTopOfReports("Stores","View Stores Activity","showStoreList()");
		//$("#endDate").datepicker.regional[""].dateFormat = 'dd-M-yyyy';
		$("#endDate").datepickerWB("setDate", new Date());
		var today = new Date();
		var targetDate= new Date();
		targetDate.setDate(today.getDate()- 90);
		$("#startDate").datepickerWB("setDate", targetDate);
		
			id = storeId;
			//alert(id);
			loadView();
		
		
		$('#loaderdiv').hide();
		
		
		});
	}

function loadView(){
	$('#loaderdiv').show();
	 loadStoreInfo(id);
	 loadInteractiveForStoresTable(id);
	// loadStoreTraits(id);
	 loadStoreCommentsList(id);
	 loadCompletedStoreVisits(id);
	 loadUpcomingVisits(id);
	 loadStoreProjectsList(id);
	 $('#loaderdiv').hide();
}

function loadStoreInfo(storeId){
	$('#loaderdiv').show();
	$.ajax({
		type : "POST",
		dataType : 'json',
		url : "../CreateStoreServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "getstoreInfo",
			   "storeId" : storeId
			  },
		success : function(data, textStatus) 
		{
			//alert("view");
			//alert("data----- " + JSON.stringify(data));
			 var storeViewObj = data.storeViewList.storeViewList[0];
			//alert("storeViewObj---- "+ JSON.stringify(storeViewObj.storeName))
			 document.getElementById('storeName').innerHTML=storeViewObj.storeName;
			 document.getElementById('storeZip').innerHTML=storeViewObj.storeZipCode;
			 document.getElementById('storeAddress').innerHTML=storeViewObj.storeAddress;
			 document.getElementById('storePhone').innerHTML=storeViewObj.storePhone;
			 document.getElementById('storeStateProv').innerHTML=storeViewObj.storeState;
			 document.getElementById('storeCity').innerHTML=storeViewObj.storeCity;
			 document.getElementById('storeMerchant').innerHTML=storeViewObj.storeMerchant;
             document.getElementById('storeType').innerHTML=storeViewObj.storeType;
			 
			$('#loaderdiv').hide();
			
		},
		error : function(xhr, textStatus, errorThrown) {
			jAlert('Unable to load data', 'Error');
			$('#loaderdiv').hide();
			
		}
	});
}


function loadCompletedStoreVisits(storeId){
	//alert("In loadCompletedStoreVisits");
	var startDate = document.getElementById('startDate').value;
	var endDate = document.getElementById('endDate').value;
	$('#loaderdiv').show();
	$.ajax({
		type : "POST",
		dataType : 'json',
		url : "../CreateStoreServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "getstorecompletedvisitInfo",
			   "storeId" : storeId,
			   "startDate" : startDate,
			   "endDate" : endDate
 			  
			  },
		success : function(data, textStatus) 
		{
			
			 $('#completed_visits_table').dataTable().fnDestroy();
			 var elm = document.getElementById('tableBody1');
			 $(elm).empty();
			 if(data.completedVistsStoreList != null)
			 {
				 loadCompletedVisitsInStoreView(data.completedVistsStoreList.completedVistsStoreList,'tableBodyCompletedVisits');
			 }
			 
			 $('#completed_visits_table').DataTable({
				    responsive: true,
				    "bFilter": false,
				    "scrollX": true,
				    "iDisplayLength":25,
				    "fnDrawCallback": function () {
				    	$(".dataTables_scrollBody table").find('#thead1').css({"height":"0px"});
				    }
			 });
			 
			 $("#completed_visits_table").css({"width":"100%","margin":"5px"});
			 $(".dataTables_scrollHeadInner").css({"padding-right":"100%","margin":"0px"});
			 
			$("#completed_visits_table").css({"margin":"0px"});
			$( "table.reference th" ).addClass( "tableHeader" );
			$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
			$("a .current").css({"background-color":"#0770FF"});
			$(".gradeX td").css({"fongt-size":"16px"});
			 
			$('#loaderdiv').hide();
		},
		
		error : function(xhr, textStatus, errorThrown) {
			jAlert('Unable to load data', 'Error');
		$('#loaderdiv').hide();
			
		}
	});
}


function loadCompletedVisitsInStoreView(storesList,tbody)
{
	$('#loaderdiv').show();
	//alert("loadCompletedVisitsInStoreView-- " + JSON.stringify(storesList));
	var elm = document.getElementById(tbody);
	$(elm).empty();
	if(storesList != null)
	{
		for(var i = 0; storesList.length && storesList[i]; i++)
		{
			$(elm).append("<tr class='odd gradeX tblTr' style='width:100%'><td >"+storesList[i].visitDate+"</td> <td >"+storesList[i].repName+"</td></tr>");
		}
	}
	$('#loaderdiv').hide();
}


function loadInteractiveTableInStoreView(storesList,tbody)
{
	$('#loaderdiv').show();
	var elm = document.getElementById(tbody);
	$(elm).empty();
	if(storesList != null)
	{
		for(var i = 0; storesList.length && storesList[i]; i++)
		{
			$(elm).append("<tr class='odd gradeX tblTr' style='width:100%'><td class='tblTd'>"+storesList[i].interName+"</td> <td class='tblTd'>"+storesList[i].interType+"</td></tr>");
		}
	}
	$('#loaderdiv').hide();
}

function loadInteractiveForStoresTable(storeId){
	//alert("In loadInteractiveTable");
	$('#loaderdiv').show();
	$.ajax({
		type : "POST",
		dataType : 'json',
		url : "../CreateStoreServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "getstoreInteractiveInfo",
			   "storeId" : storeId
			  
			  },
		success : function(data, textStatus) 
		{
			
			 $('#interactive_table').dataTable().fnDestroy();
			 var elm = document.getElementById('tableBodyInteractives');
			 $(elm).empty();
			 if(data.interactiveStoreList != null)
			 {
				 loadInteractiveTableInStoreView(data.interactiveStoreList.interactiveStoreList,'tableBodyInteractives');
			 }
			 
			 $('#interactive_table').DataTable({
				    responsive: true,
				    "bFilter": false,
				    "scrollX": true,
				    "iDisplayLength":5,
				    "fnDrawCallback": function () {
				    	$(".dataTables_scrollBody table").find('#thead1').css({"height":"0px"});
				    }
			 });
			 
			 $("#assigned_store_table").css({"width":"100%","margin":"5px"});
			 $(".dataTables_scrollHeadInner").css({"padding-right":"100%","margin":"0px"});
			 
			$("#interactive_table").css({"margin":"0px"});
			$( "table.reference th" ).addClass( "tableHeader" );
			$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
			$("a .current").css({"background-color":"#0770FF"});
			$(".gradeX td").css({"fongt-size":"16px"});
			 
			$('#loaderdiv').hide();
		},
		error : function(xhr, textStatus, errorThrown) {
			jAlert('Unable to load data', 'Error');
			$('#loaderdiv').hide();
			
		}
	});
}

function loadInteractiveTableInStoreView(storesList,tbody)
{
	$('#loaderdiv').show();
	var elm = document.getElementById(tbody);
	$(elm).empty();
	if(storesList != null)
	{
		for(var i = 0; storesList.length && storesList[i]; i++)
		{
			$(elm).append("<tr class='odd gradeX tblTr' style='width:100%'><td class='tblTd'>"+storesList[i].interName+"</td> <td class='tblTd'>"+storesList[i].interType+"</td></tr>");
		}
	}
	$('#loaderdiv').hide();
}


function loadStoreTraits(storeId){
	//alert("In loadStoreTraits");
	$('#loaderdiv').show();
	$.ajax({
		type : "POST",
		dataType : 'json',
		url : "../CreateStoreServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "getstoreTraitsInfo",
			   "storeId" : storeId
			  
			  },
		success : function(data, textStatus) 
		{
			
			 $('#storeTraits_table').dataTable().fnDestroy();
			 var elm = document.getElementById('tableBody1');
			 $(elm).empty();
			 if(data.traitsStoreList != null)
			 {
				 loadStoreTraitsTableInStoreView(data.traitsStoreList.traitsStoreList,'divStoreTraits');
			 }
			 
			/* $('#storeTraits_table').DataTable({
				    responsive: true,
				    "bFilter": false,
				    "scrollX": true,
				    "iDisplayLength":25,
				    "fnDrawCallback": function () {
				    	$(".dataTables_scrollBody table").find('#thead1').css({"height":"0px"});
				    }
			 });*/
			 
		/*	 $("#storeTraits_table").css({"width":"100%","margin":"5px"});
			 $(".dataTables_scrollHeadInner").css({"padding-right":"100%","margin":"0px"});
			 
			$("#storeTraits_table").css({"margin":"0px"});
			$( "table.reference th" ).addClass( "tableHeader" );
			$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
			$("a .current").css({"background-color":"#0770FF"});
			$(".gradeX td").css({"fongt-size":"16px"});*/
			 
			$('#loaderdiv').hide();
		},
		error : function(xhr, textStatus, errorThrown) {
			jAlert('Unable to load data', 'Error');
			$('#loaderdiv').hide();
			
		}
	});
}

function loadStoreTraitsTableInStoreView(storesList,body)
{
	//alert("loadStoreTraitsTableInStoreView---- " + JSON.stringify(storesList));
	$('#loaderdiv').show();
	var elm = document.getElementById(body);
	$(elm).empty();
	if(storesList != null)
	{
		for(var i = 0; storesList.length && storesList[i]; i++)
		{
			$(elm).append("<label>"+storesList[i].traitName+"</label>&nbsp;<label>:</label>&nbsp;&nbsp;<label>"+storesList[i].traitType+"</label><br><br>");
		}
	}
	$('#loaderdiv').hide();
}

function loadUpcomingVisits(storeId){
	//alert("In loadUpcomingVisits");
	$('#loaderdiv').show();
	var startDate = document.getElementById('startDate').value;
	var endDate = document.getElementById('endDate').value;
	$('#loaderdiv').show();
	$.ajax({
		type : "POST",
		dataType : 'json',
		url : "../CreateStoreServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "getupcomingvisitInfo",
			   "storeId" : storeId,
			   "startDate" : startDate,
			   "endDate" : endDate
 			  
			  },
		success : function(data, textStatus) 
		{
		//	alert("UPCOMING---- " + JSON.stringify(data));
			 $('#completed_visits_table').dataTable().fnDestroy();
			 var elm = document.getElementById('tableBody1');
			 $(elm).empty();
			 if(data.upcomingVistsStoreList != null)
			 {
				 loadUpcomingVisitsInStoreView(data.upcomingVistsStoreList.upcomingVistsStoreList,'upcomingVisitsTable');
			 }
			 
			/* $('#completed_visits_table').DataTable({
				    responsive: true,
				    "bFilter": false,
				    "scrollX": true,
				    "iDisplayLength":5,
				    "fnDrawCallback": function () {
				    	$(".dataTables_scrollBody table").find('#thead1').css({"height":"0px"});
				    }
			 });
			 
			 $("#completed_visits_table").css({"width":"100%","margin":"5px"});
			 $(".dataTables_scrollHeadInner").css({"padding-right":"100%","margin":"0px"});
			 
			$("#completed_visits_table").css({"margin":"0px"});
			$( "table.reference th" ).addClass( "tableHeader" );
			$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
			$("a .current").css({"background-color":"#0770FF"});
			$(".gradeX td").css({"fongt-size":"16px"});*/
			 
			$('#loaderdiv').hide();
		},
		
		error : function(xhr, textStatus, errorThrown) {
			jAlert('Unable to load data', 'Error');
			$('#loaderdiv').hide();
			
		}
	});
}

function loadUpcomingVisitsInStoreView(storesList,body)
{
	$('#loaderdiv').show();
	//alert("loadUpcomingVisitsInStoreView---- " + JSON.stringify(storesList));
	var elm = document.getElementById(body);
	$(elm).empty();
	if(storesList != null)
	{
		for(var i = 0; storesList.length && storesList[i]; i++)
		{
			$(elm).append("<td style='padding-left: 20px;'><label  style='border: thin groove grey; margin: 10px;'><label style='font-weight: normal;background-color: #ffff99; font-size: 40px;'>"+storesList[i].visitDate+"</label><br><label style='font-weight: normal;'>PlayStation Rep : </label><label>"+storesList[i].repName+"</label><br><label style='font-weight: normal;'>Comments : </label><br><label style='font-weight: normal;'>"+storesList[i].comment+"</label></label></td>");
		}
	}
	$('#loaderdiv').hide();
}




function exportProjectsStore(){
	//alert("exportProjectStore");
	 var oTable = $('#ProjectStoreViewTableid').dataTable();
	 var checkedVals = $('input:checked', oTable.fnGetNodes()).map(function() {
	     return this.id;
	 }).get();
	 if(checkedVals == '')
	 {
	 	//jAlert('	Please select a store');
	 	jAlert('Please select a project', 'Error');
//	 	$('#loaderdiv').hide();
	 }
	 else{
	window.open("../ProjectStoreExportServlet?projectId="+checkedVals+"&storeId="+id,"_blank");
	 }
}

function loadStoreCommentsList(storeId)
{
	//alert("loadStoreCommentsList");

	$('#loaderdiv').show();
	/*var startDate = document.getElementById('startDate').value;
	var endDate = document.getElementById('endDate').value;*/
    $.ajax({
		type : "POST",
		dataType : 'json',
		url : "../CreateStoreServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "getCommentView",
			   "storeId" : storeId
			  				  
			  },
		success : function(data, textStatus) 
		{
			//alert("data-----> " + JSON.stringify(data));

			 $('#StoreCommentTableid').dataTable().fnDestroy();
			 var elm = document.getElementById('CommentstableBody');
			 $(elm).empty();
			 if(data.storeCommentList != null)
			 {
				// alert("In if1");
				 loadStoreCommentsTable(data.storeCommentList.storeCommentList,'CommentstableBody');
			 }
			 
			 $('#StoreCommentTableid').DataTable({
				    responsive: true,
				    "bFilter": false,
				    "scrollX": true,
				    "iDisplayLength":10,
				    "fnDrawCallback": function () {
				    	$(".dataTables_scrollBody table").find('#theadC').css({"height":"0px"});
				    }
			 });
			 
			 $("#StoreCommentTableid").css({"width":"100%","margin":"5px"});
			 
			 $( "table.reference th" ).addClass( "tableHeader" );
			 $(".dataTables_scroll").css({"width":"100%"});
			 $(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
			 $("a .current").css({"background-color":"#0770FF"});
			
			 $("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
			 $(".gradeX td").css({"fongt-size":"16px"});
			 
			$('#loaderdiv').hide();
		},
		error : function(xhr, textStatus, errorThrown) {

			jAlert('Unable to load data', 'Error');
			$('#loaderdiv').hide();
			
		}
	});
}

function loadStoreCommentsTable(storeCommentList,tbody)
{
	$('#loaderdiv').show();
	//alert("loadProjectStoreTable----" +JSON.stringify(storesList));
	var elm = document.getElementById(tbody);
	$(elm).empty();
	if(storeCommentList != null)
	{
		//alert("In If2");
		//for(var i = 0; storesList.length && storesList[i]; i++)
		for(var i = 0; storeCommentList.length && storeCommentList[i]; i++)
		{
			
			$(elm).append("<tr class='odd gradeX' style='width:100%' height='30px'><td width='300px'>"+storeCommentList[i].commentDate+"</td><td class='center'>"+storeCommentList[i].comment+"</td></tr>");
	
		}
	}
	$('#loaderdiv').hide();
}

function loadStoreProjectsList(storeId)
{
	$('#loaderdiv').show();
	var startDate = document.getElementById('startDate').value;
	var endDate = document.getElementById('endDate').value;
    $.ajax({
		type : "POST",
		dataType : 'json',
		url : "../CreateStoreServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "getStoreProjectsList",
			   "storeId" : storeId,
			   "startDate" : startDate,
			   "endDate" : endDate
					  
			  },
		success : function(data, textStatus) 
		{
			//alert("data-----> " + JSON.stringify(data));

			 $('#ProjectStoreViewTableid').dataTable().fnDestroy();
			 var elm = document.getElementById('tableBody');
			 $(elm).empty();
			 if(data.compProjectList != null)
			 {
				// alert("In if1");
				 loadStoreProjectsTable(data.compProjectList.compProjectList,'tableBody');
			 }
			 
			 $('#ProjectStoreViewTableid').DataTable({
				    responsive: true,
				    "bFilter": false,
				    "scrollX": true,
				    "iDisplayLength":5,
				    "fnDrawCallback": function () {
				    	$(".dataTables_scrollBody table").find('#theadP').css({"height":"0px"});
				    }
			 });
			 
			 $("#assigned_store_table").css({"width":"100%","margin":"5px"});
			 $(".dataTables_scrollHeadInner").css({"padding-right":"100%","margin":"0px"});
			 
			$("#ProjectStoreViewTableid").css({"margin":"0px"});
			$( "table.reference th" ).addClass( "tableHeader" );
			$(".dataTables_scrollBody table").find('#theadP').css({"height":"0px"});
			$("a .current").css({"background-color":"#0770FF"});
			$(".gradeX td").css({"fongt-size":"16px"});
			 
			$('#loaderdiv').hide();
		},
		error : function(xhr, textStatus, errorThrown) {

			jAlert('Unable to load data', 'Error');
			$('#loaderdiv').hide();
			
		}
	});
}

function loadStoreProjectsTable(compProjectList,tbody)
{
	$('#loaderdiv').show();
	//alert("loadProjectStoreTable----" +JSON.stringify(storesList));
	var elm = document.getElementById(tbody);
	$(elm).empty();
	if(compProjectList != null)
	{
		//alert("In If2");
		//for(var i = 0; storesList.length && storesList[i]; i++)
		for(var i = 0; compProjectList.length && compProjectList[i]; i++)
		{
			
			$(elm).append("<tr class='odd gradeX' style='width:100%' height='30px'><td align='center' ><input type='checkbox' class='checkbox' id="+compProjectList[i].projectId+" onchange='onSelectOrUnselectStore(this)'/></td><td align='center'><img id='view' alt='Edit' src='../images/home/arrow.png' height='' width='20px' style='cursor:pointer;margin-left: 8px;' onclick='surveyView("+compProjectList[i].projectId+")' /></td><td>"+compProjectList[i].projectId+"</td><td width='300px'>"+compProjectList[i].projectName+"</td><td class='center'>"+compProjectList[i].endDate+"</td></tr>");
	
		}
	}
	$('#loaderdiv').hide();
}



function handleSelectAllInStoreView(ele)
{
	 //$("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
	 var oTable = $('#ProjectStoreViewTableid').dataTable();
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


function surveyView(pId){
//	alert("store---"+id+" project---"+pId);

	$('#loaderdiv').show();
	$("#data").empty();
	$("#data").load("storeProjectSurvey.html",function()
	{
		$('.wbDatePicker').datepickerWB({
			autoclose: true,
			format: 'mm/dd/yy',
		});
	//	showDBAndPageTitleOnTopOfReports("View Stores Activity","Completed Project Survey","storeView('"+id+"')");
		showThirdDBAndPageTitleOnTopOfReports("Stores","View Stores Activity","Completed Project Survey","showStoreList()","storeView('"+id+"')");
		  $.ajax({
				type : "POST",
				dataType : 'json',
				url : "../CreateStoreServlet",
				headers : {
					"cache-control" : "no-cache"
				},
				 data: {
					   "action" : "getStoreProjectsSurvey",
					   "storeId" : id,
					   "projectId" : pId
					     
					  },
				success : function(data, textStatus) 
				{
					//alert("data-----> " + JSON.stringify(data));

					 $('#ProjectStoreSurveyTableid').dataTable().fnDestroy();
					 var elm = document.getElementById('tableBody');
					 $(elm).empty();
					 if(data.compProjectSurveyList != null)
					 {
						// alert("In if1");
						 loadStoreProjectSurveyProjectsTable(data.compProjectSurveyList.compProjectSurveyList,'tableBody');
					 }
					 
					 $('#ProjectStoreSurveyTableid').DataTable({
						    responsive: true,
						    "bFilter": false,
						    "scrollX": true,
						    "iDisplayLength":25,
						    "fnDrawCallback": function () {
						    	$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
						    }
					 });
					 
					 $("#table_id_wrapper").css({"width":"100%","margin":"5px"});
					 
					 $( "table.reference th" ).addClass( "tableHeader" );
					 $(".dataTables_scroll").css({"width":"100%"});
					 $(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
					 $("a .current").css({"background-color":"#0770FF"});
					
					 $("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
					 $(".gradeX td").css({"fongt-size":"16px"});
					 
				//	$('#loaderdiv').hide();
				},
				error : function(xhr, textStatus, errorThrown) {

					jAlert('Unable to load data', 'Error');
				//	$('#loaderdiv').hide();
					
				}
			});
		$('#loaderdiv').hide();
		
		
		});
	
}

function loadStoreProjectSurveyProjectsTable(compProjectSurveyList,tbody)
{
	//alert("loadStoreProjectSurveyProjectsTable----" +JSON.stringify(compProjectSurveyList));
	$('#loaderdiv').show();
	var elm = document.getElementById(tbody);
	$(elm).empty();
	if(compProjectSurveyList != null)
	{
		
		for(var i = 0; compProjectSurveyList.length && compProjectSurveyList[i]; i++)
		{
			
			$(elm).append("<tr class='odd gradeX' style='width:100%' height='30px'><td>"+compProjectSurveyList[i].name+"</td><td width='300px'>"+compProjectSurveyList[i].question+"</td><td class='center'>"+compProjectSurveyList[i].answer+"</td><td class='center'>"+compProjectSurveyList[i].createdOn+"</td></tr>");
	
		}
	}
	$('#loaderdiv').hide();	
}