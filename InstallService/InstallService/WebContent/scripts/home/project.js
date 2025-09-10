var merchantList;
var merchandiserList;
var projectList;
var firstTime = true;
var searchType;

$( window ).resize(function() {
	//onSearch('initial');
	var Page = document.getElementById('Body');
    var zoom = 100 +'%';
    Page.style.zoom = zoom;
});

function projectListLoad()
{
	showDBAndPageTitleOnTopOfReports("Project List","","projectListLoad()");
	//$('#loaderdiv').show();
	//document.getElementById('data').innerHTML = "IN projectList";
	$("#data").empty();
	
	$("#data").load("createProject.html",function(){
		
		$('.wbDatePicker').datepickerWB({
			autoclose: true,
			format: 'mm/dd/yy',
		});
		$('.content').hide();
		//jAlert('Unable to load data', 'Error');
		$('#table_id').dataTable().fnDestroy();
		firstTime = true;
		onSearch('initial');
		// $("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
		//$('#loaderdiv').hide();
	});
	
}


function loadDropDownList(dropDownType,listValues)
{
	var elm = document.getElementById(dropDownType);
	$(elm).empty();
	var selectOption = document.createElement("OPTION");
	selectOption.setAttribute("value", "");
	selectOption.innerHTML = "All";
	/*if(selectedOperator == '' || selectedOperator == null){
		selectOption.setAttribute("selected", "yes");
	}*/
	elm.appendChild(selectOption);
	//elm.onchange = function (){saveColumnActionConditionProperty(this, "OPERATION_NAME", conditionId);};
	
	//var valueArr = conditionalFmtOperators.split(',');		
	if(listValues){
		for(var i=0;i<listValues.length;i++){
			var option = document.createElement("OPTION");
			
			option.setAttribute("value", listValues[i].value);
			option.innerHTML = listValues[i].value;
			elm.appendChild(option);
		}
	}
	
	var placeholder = "Select";
	
	if(dropDownType == 'Merchant')
	{
		placeholder =  'Merchant';
	}else if(dropDownType == 'Merchandiser')
	{
		placeholder =  'PS Representative';
	}
	
	$(document.getElementById(dropDownType)).multipleSelect({
        filter: true,
        selectAll: false,
        allSelected: false,
        maxHeight: 250,
        single: true,
        placeholder:  placeholder,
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
	$(".ms-search").css("width","100%"); 
	
}

function setSearchParamProject(){

//	alert("setSearchParam: " + $("#stateStore").multipleSelect("getSelects"));
	sessionStorage.setItem("MerchantSearch", document.getElementById('Merchant').value);
	sessionStorage.setItem("MerchandiserSearch", document.getElementById('Merchandiser').value);
	sessionStorage.setItem("startCreationSearch", document.getElementById('startCreation').value);
	sessionStorage.setItem("endCreationSearch",document.getElementById('endCreation').value);
	sessionStorage.setItem("keywordSearch",document.getElementById('keyword').value);
//	alert("sessionStorage.getItem: " + sessionStorage.getItem('stateStoreSearch'));
	
	
}

function onSearch(action)
{
	$('#loaderdiv').show();
	if(action != 'initial')
	{	
		setSearchParamProject();
	}
	
	var merchant	=	"";
	var merchandiser	=	"";
	if(document.getElementById('Merchant') != null) {
		merchant  = document.getElementById('Merchant').value;	
	}
	
	if(document.getElementById('Merchandiser') != null) {
		merchandiser  = document.getElementById('Merchandiser').value;
	}
	
	var specialProject = 'No';
	
	if($("#special").prop('checked') == true){
		specialProject = 'Yes';
	}
	var trainingProject = 'No';
	if($("#training").prop('checked') == true){
		trainingProject = 'Yes';
	}
	var generalProject = 'No';
	if($("#general").prop('checked') == true){
		generalProject = 'Yes';
	}
	var sosProject = 'No';
	if($("#sos").prop('checked') == true){
		sosProject = 'Yes';
	}
	
	var projectCreatedStartDate = "";
	var projectCreatedEndDate = "";
	var keyword = "";
	if(document.getElementById('startCreation') != null) {
		projectCreatedStartDate		=	document.getElementById('startCreation').value;
	}
	if(document.getElementById('endCreation') != null) {
		projectCreatedEndDate 	=	document.getElementById('endCreation').value;
	}
	if(document.getElementById('keyword') != null) {
		keyword = document.getElementById('keyword').value;
	}
	
	
	//var projectActiveStartDate = document.getElementById('startActive').value;
	//var projectActiveEndDate = document.getElementById('endActive').value;
	
	var draft = 'No';
	if($("#draft").prop('checked') == true){
		draft = 'Yes';
	}
	var published = 'No';
	if($("#published").prop('checked') == true){
		published = 'Yes';
	}
	var active = 'No';
	if($("#active").prop('checked') == true){
		active = 'Yes';
	}
	var closed = 'No';
	if($("#closedBox").prop('checked') == true){
		closed = 'Yes';
	}	
	
	if(window.sessionStorage.length > 0){
		//alert(sessionStorage.getItem('MerchantSearch'));
		
		$.ajax({
			type : "POST",
			dataType : 'json',
			async : true,
			url : "../ProjectListServlet",
			headers : {
				"cache-control" : "no-cache"
			},
			 data: {
				   "search" :action,
				   "merchant" : encodeURIComponent(sessionStorage.getItem('MerchantSearch') != null ? sessionStorage.getItem('MerchantSearch') : ""),
				   "merchandiser" : encodeURIComponent(sessionStorage.getItem('MerchandiserSearch') != null ? sessionStorage.getItem('MerchandiserSearch') : ""),
				   "specialProject" : specialProject,
				   "trainingProject" : trainingProject,
				   "generalProject" : generalProject,
				   "sosProject" : sosProject,
				   "projectCreatedStartDate" : sessionStorage.getItem('startCreationSearch') != null ? sessionStorage.getItem('startCreationSearch') : "",
				   "projectCreatedEndDate" : sessionStorage.getItem('endCreationSearch') != null ? sessionStorage.getItem('endCreationSearch') : "",
				   "searchFilter" : searchType,
				   "draft" : draft,
				   "published" : published,
				   "active" : active,
				   "closed" : closed,
				   "keyword" : encodeURIComponent(sessionStorage.getItem('keywordSearch') != null ? sessionStorage.getItem('keywordSearch') : "")
				  },
			success : function(data, textStatus) 
			{
				if(data.displaySos != null)
				{
					if(data.displaySos == 'Y')
					{
						document.getElementById('sosDiv').style.display = 'block';
					}else
					{
						document.getElementById('sosDiv').style.display = 'none';
					}
				}
				if(data.merchantList != null)
				{
					merchantList = data.merchantList.merchantList;
				}else
				{
					merchantList = [];
				}
				
				if(data.merchandiserList != null)
				{
					merchandiserList = data.merchandiserList.merchandiserList;
				}else
				{
					merchandiserList = [];
				}
				
				
				document.getElementById('progress').innerHTML = data.progress;
				document.getElementById('scheduled').innerHTML = data.scheduledToRun;
				document.getElementById('closed').innerHTML = data.closed;
				
				if(action == 'initial')
				{
					loadDropDownList('Merchant',merchantList);
					loadDropDownList('Merchandiser',merchandiserList);
					if(sessionStorage.getItem('MerchantSearch') != null || sessionStorage.getItem('MerchandiserSearch') != null
							|| sessionStorage.getItem('startCreationSearch') != null
							|| sessionStorage.getItem('endCreationSearch') != null
							|| sessionStorage.getItem('keywordSearch') != null){
						$("#Merchant").multipleSelect("setSelects",[sessionStorage.getItem('MerchantSearch')]);
						$("#Merchandiser").multipleSelect("setSelects",[sessionStorage.getItem('MerchandiserSearch')]);
						document.getElementById('startCreation').value = sessionStorage.getItem('startCreationSearch');
						document.getElementById('endCreation').value = sessionStorage.getItem('endCreationSearch');
						document.getElementById('keyword').value = sessionStorage.getItem('keywordSearch');
					}
				//	document.getElementById('statusMsg').innerHTML = " ";
				}else
				{
				//	document.getElementById('statusMsg').innerHTML = "Projects Created in Last 90 days";
				}
				
				
				 $('#table_id').dataTable().fnDestroy();
				 var elm = document.getElementById('tableBody');
				 $(elm).empty();
				if(data.projectList != null)
				{
					projectList = data.projectList.projectList;
					loadProjectList(projectList);
					//if(firstTime == true)
					{
						loadDropDownListForCopy('copyPrjDropDown',projectList);
						
					}
					// $(".dbListLeft").height($(".data").height()+20+"px");
				}else
				{
					//$(".dbListLeft").height("433px");
					 $('#loaderdiv').hide();
					 projectList = "";
				}
				
				
				
				
				
				
				 var table =$('#table_id').DataTable({
					    "bFilter": false,
					    "scrollX": true,
					    "bSort": true,
					    "iDisplayLength":25,
					    "order": [[ 0, "desc" ]]
				 });
				 
				new $.fn.dataTable.FixedColumns( table, {
				        leftColumns: 3,
				        "drawCallback": function () 
				        {
				        	   var width = $(".DTFC_Cloned").width();
				        	   $(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
				        	   $(".DTFC_LeftBodyLiner table").find('#thead').css({"height":"0px"});
				        	   $(".DTFC_LeftBodyLiner").css({'width': width + 'px',"height":"auto","overflow":"hidden"}); 
				        	   $(".DTFC_Cloned").css({"width": "100%", "margin-left": "0px","border":"0px","padding-top":"1px"});

				 	        }
				    } );
				 
				
				 //table.fnDraw();
				
				 $("#table_id_wrapper").css({"width":"100%","margin":"5px"});
				 $("#table_id_length").css({"width":"50%","margin":"5px"});
				 $("#table_id_info").css({"width":"50%"});
				 $("#table_id_paginate").css({"width":"50%"});
				 $( "table.reference th" ).addClass( "tableHeader" );
				 $(".dataTables_scroll").css({"width":"100%"});
				 $(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
				 $("a .current").css({"background-color":"#0770FF"});
				// $(".dbListLeft").height($(".data").height()+20);
				 $('#loaderdiv').hide();
				 //$(".DTFC_LeftBodyLiner").css({"overflow":"hidden"});
				
				 $(".dataTables_scrollBody ").css({"padding-right":"100%"});
				 
				$(".DTFC_Cloned").css({"width": "100%", "margin-left": "0px","border":"0px","padding-top":"1px"});
				$(".DTFC_LeftBodyLiner").css({"width": "auto","height":"auto","overflow":"hidden"}); 
				 
				
				//projectList = data.projectList.projectList;
				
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
	}else{	
	$.ajax({
		type : "POST",
		dataType : 'json',
		async : true,
		url : "../ProjectListServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "search" :action,
			   "merchant" : encodeURIComponent(merchant),
			   "merchandiser" : encodeURIComponent(merchandiser),
			   "specialProject" : specialProject,
			   "trainingProject" : trainingProject,
			   "generalProject" : generalProject,
			   "projectCreatedStartDate" : projectCreatedStartDate,
			   "projectCreatedEndDate" : projectCreatedEndDate,
			   "sosProject" : sosProject,
			   "searchFilter" : searchType,
			   "draft" : draft,
			   "published" : published,
			   "active" : active,
			   "closed" : closed,
			   "keyword" : encodeURIComponent(keyword)
			  },
		success : function(data, textStatus) 
		{
			if(data.displaySos != null)
			{
				if(data.displaySos == 'Y')
				{
					document.getElementById('sosDiv').style.display = 'block';
				}else
				{
					document.getElementById('sosDiv').style.display = 'none';
				}
			}
			if(data.merchantList != null)
			{
				merchantList = data.merchantList.merchantList;
			}else
			{
				merchantList = [];
			}
			
			if(data.merchandiserList != null)
			{
				merchandiserList = data.merchandiserList.merchandiserList;
			}else
			{
				merchandiserList = [];
			}
			
			
			document.getElementById('progress').innerHTML = data.progress;
			document.getElementById('scheduled').innerHTML = data.scheduledToRun;
			document.getElementById('closed').innerHTML = data.closed;
			
			if(action == 'initial')
			{
				loadDropDownList('Merchant',merchantList);
				loadDropDownList('Merchandiser',merchandiserList);
			//	document.getElementById('statusMsg').innerHTML = " ";
			}else
			{
			//	document.getElementById('statusMsg').innerHTML = "Projects Created in Last 90 days";
			}
			
			
			 $('#table_id').dataTable().fnDestroy();
			 var elm = document.getElementById('tableBody');
			 $(elm).empty();
			if(data.projectList != null)
			{
				projectList = data.projectList.projectList;
				loadProjectList(projectList);
				//if(firstTime == true)
				{
					loadDropDownListForCopy('copyPrjDropDown',projectList);
					
				}
				// $(".dbListLeft").height($(".data").height()+20+"px");
			}else
			{
				//$(".dbListLeft").height("433px");
				 $('#loaderdiv').hide();
				 
			}
			
			
			
			
			
			
			 var table =$('#table_id').DataTable({
				    "bFilter": false,
				    "scrollX": true,
				    "bSort": true,
				    "iDisplayLength":25,
				    "order": [[ 0, "desc" ]]
			 });
			 
			new $.fn.dataTable.FixedColumns( table, {
			        leftColumns: 3,
			        "drawCallback": function () 
			        {
			        	   var width = $(".DTFC_Cloned").width();
			        	   $(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
			        	   $(".DTFC_LeftBodyLiner table").find('#thead').css({"height":"0px"});
			        	   $(".DTFC_LeftBodyLiner").css({'width': width + 'px',"height":"auto","overflow":"hidden"}); 
			        	   $(".DTFC_Cloned").css({"width": "100%", "margin-left": "0px","border":"0px","padding-top":"1px"});

			 	        }
			    } );
			 
			
			 //table.fnDraw();
			
			 $("#table_id_wrapper").css({"width":"100%","margin":"5px"});
			 $("#table_id_length").css({"width":"50%","margin":"5px"});
			 $("#table_id_info").css({"width":"50%"});
			 $("#table_id_paginate").css({"width":"50%"});
			 $( "table.reference th" ).addClass( "tableHeader" );
			 $(".dataTables_scroll").css({"width":"100%"});
			 $(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
			 $("a .current").css({"background-color":"#0770FF"});
			// $(".dbListLeft").height($(".data").height()+20);
			 $('#loaderdiv').hide();
			 //$(".DTFC_LeftBodyLiner").css({"overflow":"hidden"});
			
			 $(".dataTables_scrollBody ").css({"padding-right":"100%"});
			 
			$(".DTFC_Cloned").css({"width": "100%", "margin-left": "0px","border":"0px","padding-top":"1px"});
			$(".DTFC_LeftBodyLiner").css({"width": "auto","height":"auto","overflow":"hidden"}); 
			 
			
			//projectList = data.projectList.projectList;
			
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

function onClearOnProjectList()
{
	sessionStorage.setItem("MerchantSearch", '');
	sessionStorage.setItem("MerchandiserSearch", '');
	sessionStorage.setItem("startCreationSearch", "");
	sessionStorage.setItem("endCreationSearch","");
	sessionStorage.setItem("keywordSearch","");
	
	$(document.getElementById('Merchant')).multipleSelect('uncheckAll');
	$(document.getElementById('Merchandiser')).multipleSelect('uncheckAll');
	$("#draft").prop("checked", true);
	$("#published").prop("checked", true);
	$("#closedBox").prop("checked", true);
	$("#active").prop("checked", true);
	$("#special").prop("checked", true);
	$("#training").prop("checked", true);
	$("#general").prop("checked", true);
	$("#sos").prop("checked", true);
	document.getElementById('keyword').value = "";
	document.getElementById('startCreation').value = "";
	document.getElementById('endCreation').value="";
	//document.getElementById('startActive').value="";
	//document.getElementById('endActive').value="";
	document.getElementById('searchType1').checked = false;
	document.getElementById('searchType2').checked = false;
	onSearch('initial');
}

function onScheduledRun()
{
	
	$(document.getElementById('Merchant')).multipleSelect('uncheckAll');
	$(document.getElementById('Merchandiser')).multipleSelect('uncheckAll');
	$("#draft").prop("checked", false);
	$("#published").prop("checked", true);
	$("#closedBox").prop("checked", false);
	$("#active").prop("checked", false);
	$("#special").prop("checked", true);
	$("#training").prop("checked", true);
	$("#general").prop("checked", true);
	$("#sos").prop("checked", true);
	document.getElementById('keyword').value = "";
	document.getElementById('startCreation').value = "";
	document.getElementById('endCreation').value="";
	//document.getElementById('startActive').value="";
	//document.getElementById('endActive').value="";
	document.getElementById('statusMsg').innerHTML = "Scheduled projects to run";
	onSearch('scheduled');
	
}

function onActive()
{
	
	$(document.getElementById('Merchant')).multipleSelect('uncheckAll');
	$(document.getElementById('Merchandiser')).multipleSelect('uncheckAll');
	$("#draft").prop("checked", false);
	$("#published").prop("checked", false);
	$("#closedBox").prop("checked", false);
	$("#active").prop("checked", true);
	$("#special").prop("checked", true);
	$("#training").prop("checked", true);
	$("#general").prop("checked", true);
	$("#sos").prop("checked", true);
	document.getElementById('keyword').value = "";
	document.getElementById('startCreation').value = "";
	document.getElementById('endCreation').value="";
	//document.getElementById('startActive').value="";
	//document.getElementById('endActive').value="";
	document.getElementById('statusMsg').innerHTML = "Active projects";
	onSearch('active');
}


function onClosed()
{
	
	$(document.getElementById('Merchant')).multipleSelect('uncheckAll');
	$(document.getElementById('Merchandiser')).multipleSelect('uncheckAll');
	$("#draft").prop("checked", false);
	$("#published").prop("checked", false);
	$("#closedBox").prop("checked", true);
	$("#active").prop("checked", false);
	$("#special").prop("checked", true);
	$("#training").prop("checked", true);
	$("#general").prop("checked", true);
	$("#sos").prop("checked", true);
	document.getElementById('keyword').value = "";
	document.getElementById('startCreation').value = "";
	document.getElementById('endCreation').value="";
	//document.getElementById('startActive').value="";
	//document.getElementById('endActive').value="";
	document.getElementById('statusMsg').innerHTML = "Closed projects";
	onSearch('closed');
}

function loadProjectList(projectList)
{
	
	var elm = document.getElementById('tableBody');
	$(elm).empty();
	for(var i = 0; projectList.length && projectList[i]; i++)
	{
		var status = projectList[i].status;
		var image = "../images/home/draft_icon.png";
		if(status == 'Closed')
		{
			image = "../images/home/closed_icon.png";
		}
		else if(status == 'Scheduled')
		{
			image = "../images/home/scheduled_icon.png";
		}
		else if(status == 'Active')
		{
			image = "../images/home/progress_icon.png";
		}
		var comp = projectList[i].completionPercentage;
		if(comp != null && comp.trim().length != "" && comp != undefined){
			comp = comp + '%';
		}else{
			comp = "";
		}
		//$(elm).append("<tr class='odd gradeX' style='width:100%'><td>"+projectList[i].projectId+"</td><td>"+projectList[i].projectName+"</td><td>"+projectList[i].noOfStores+"</td><td>"+projectList[i].completionPercentage+"</td><td>"+projectList[i].createdOn+"</td><td>"+projectList[i].createdBy+"</td><td>"+projectList[i].startDate+"</td><td class='center'>"+projectList[i].endDate+"</td><td><img id='status' alt='status' src="+image+" height='14px' width='14px'>"+ projectList[i].status+"</td><td><img id='edit_'"+projectList[i].projectId+" alt='Edit' src='../images/home/edit_icon.png' height='28px' width='28px'></td><td><img id='export_'"+projectList[i].projectId+" alt='Export Store List' src='../images/home/edit_icon.png' height='28px' width='28px' ></td><td><img id='view_'"+projectList[i].projectId+" alt='View Project' src='../images/home/arrow.png' height='30px' width='18px'></td></tr>");
		//$(elm).append("<tr class='odd gradeX' style='width:100%' height='30px'><td>"+projectList[i].projectId+"</td><td width='300px'>"+projectList[i].projectName+"</td><td>"+projectList[i].projectType+"</td><td align='left'><img id='status' alt='status' src="+image+" height='14px' width='14px'>"+ " "+projectList[i].status+"</td><td align='right'>"+projectList[i].noOfStores+"</td><td align='right'>"+projectList[i].completionPercentage+"</td><td>"+projectList[i].createdOn+"</td><td>"+projectList[i].createdBy+"</td><td>"+projectList[i].startDate+"</td><td class='center'>"+projectList[i].endDate+"</td><td align='center'><img id='edit_"+projectList[i].projectId+"' alt='Edit' src='../images/home/edit_icon.png' height='20px' width='20px' style='cursor:pointer' /><img id='export_"+projectList[i].projectId+"' alt='Export Store List' src='../images/home/export_img.png' height='20px' width='20px' style='margin-left:10px;margin-right:10px;cursor:pointer;' onclick='exportStoreList("+projectList[i].projectId+")' ><img id='view_"+projectList[i].projectId+"' alt='View Project' src='../images/home/arrow.png' height='20px' width='20px' style='cursor:pointer'><img id='delete_"+projectList[i].projectId+"' alt='Delete Project' src='../images/home/delete_icon.jpg' height='20px' width='20px' style='cursor:pointer'></td></tr>");
		$(elm).append("<tr class='odd gradeX' style='width:100%' height='30px'><td align='center'><img id='edit_"+projectList[i].projectId+"' alt='Edit' src='../images/home/edit_icon.png' height='20px' width='20px' style='cursor:pointer' /><img id='export_"+projectList[i].projectId+"' alt='Export Store List' src='../images/home/export_img.png' height='20px' width='20px' style='margin-left:10px;margin-right:10px;cursor:pointer;' onclick='exportStoreList("+projectList[i].projectId+")' ><img id='view_"+projectList[i].projectId+"' alt='View Project' src='../images/home/arrow.png' height='20px' width='20px' style='cursor:pointer'><img id='delete_"+projectList[i].projectId+"' alt='Delete Project' src='../images/home/delete_icon.jpg' height='20px' width='20px' style='cursor:pointer'></td><td align='right'>"+projectList[i].projectId+"</td><td width='300px'>"+projectList[i].projectName+"</td><td>"+projectList[i].projectType+"</td><td align='center'>"+projectList[i].startDate+"</td><td align='center'>"+projectList[i].endDate+"</td><td align='left'><img id='status' alt='status' src="+image+" height='14px' width='14px'>"+ " "+projectList[i].status+"</td><td align='right'>"+projectList[i].noOfStores+"</td><td align='right'>"+comp+"</td><td align='center'>"+projectList[i].createdOn+"</td><td>"+projectList[i].modifiedBy+"</td></tr>");
		$('#edit_'+projectList[i].projectId).bind('click', {status:projectList[i].status, projectId : projectList[i].projectId}, 
				function(event){
					//alert(event.data.projectId);
					projectStatus=event.data.status;
					projectId = event.data.projectId;
					action="edit";
					viewFromProjectList = false;
					projectCreate();
					
				}
		);
		$('#view_'+projectList[i].projectId).bind('click', {status:projectList[i].status, projectId : projectList[i].projectId}, 
				function(event){
					//alert(event.data.projectId);
					projectStatus=event.data.status;
					projectId = event.data.projectId;
					viewFromProjectList = true;
					publishProject();
					
				}
		);
		$('#delete_'+projectList[i].projectId).bind('click', {status:projectList[i].status, projectId : projectList[i].projectId,projectName : projectList[i].projectName}, 
				function(event){
					//alert(event.data.projectName);
					projectStatus=event.data.status;
					projectId = event.data.projectId;
					projectName = event.data.projectName;
					viewFromProjectList = false;
					action="delete";
					$('#loaderdiv').show();
					jConfirm('Are you sure you want to inactivate ' +projectName +' ?', 'Confirm Closure', function(r) {
						  if(r == true){
					deleteProject(projectId,action);
						}
						  $('#loaderdiv').hide();
					});
										
				}
		);
		/*$('#edit_'+projectList[i].projectId).on('click', function(){
			alert(projectList[i].projectId);
					projectStatus=projectList[i].projectId.status;
					projectId = projectList[i].projectId;
					action=99;
					projectCreate();
				}
		);*/
	}
	
	
}


function deleteProject(projectId,action)
{

	$('#loaderdiv').show();
	$.ajax({
		type : "POST",
		dataType : 'json',
		async : true,
		url : "../CreateProjectServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "projectId" : projectId,
			   "action" : action
			  },
		success : function(data, textStatus) 
		{
			
			viewFromProjectList = false;
			onSearch('initial');
			//$('#loaderdiv').hide();
		},
		error : function(xhr, textStatus, errorThrown) {
			//save = "false";
			//errorMessage = "<table style='width:100%; height:100%;background-color:#fff; border-radius:15px;'><tr><td styel='width:100%; height:100%;' align='center' valign='center'><span style='color:red'>Sorry, Requested action cannot be performed.</span></td></tr></table>";
			jAlert("Unable to delete project",'Error');
			//document.getElementById('data').innerHTML = errorMessage;
			//displayMsg();
			$('#loaderdiv').hide();
		}
	});


	
}
function exportStoreList(projectId){
	
	window.open("../ExcelExportServlet?projectId="+projectId,"_blank");
	
}






function projectCopy()
{
	 //alert("Selected values: " + $("select").multipleSelect("getSelects"));
    // alert("Selected texts: " + $("select").multipleSelect("getSelects", "text"));
	//copyProjectId = document.getElementById("copyPrjDropDown").options[document.getElementById('copyPrjDropDown').selectedIndex].val();
	var copyProjectId =  $(document.getElementById('copyPrjDropDown')).multipleSelect("getSelects")[0];
	
	if(copyProjectId != null && copyProjectId.trim().length != "" && copyProjectId != undefined)
	{
		$('#loaderdiv').show();
		$.ajax({
			type : "POST",
			dataType : 'json',
			async : true,
			url : "../CopyProjectServlet",
			headers : {
				"cache-control" : "no-cache"
			},
			 data: {
				   "projectId" : copyProjectId
				  },
			success : function(data, textStatus) 
			{
				//assignStoresLoading(data.projectId.projectId);
				/*projectId = data.projectId;
				document.getElementById('projectIdHidden').value = data.projectId;
				assignStores();*/
				// $( "#dialog" ).dialog( "close" );
					$("#dialog").dialog('destroy').remove()
				 
				viewFromProjectList = false;
				projectId = data.projectId;
				action = 'copy';
				projectCreate();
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
		jAlert('Please select a project to copy', 'Warning');
	}
}




function copyProjectPopup()
{
	loadDropDownListForCopy('copyPrjDropDown',projectList);
	 $( "#dialog" ).dialog({
		 resizable: false,
		 height:500,
		 width:800,
		 modal: true,
		 open: function(event, ui) { $(".ui-dialog-titlebar-close").hide();
		 $(document.getElementById('copyPrjDropDown')).multipleSelect('uncheckAll');},
		 buttons: [
		           {
		               text: "Cancel",
		               "class": 'btn',
		               "style": 'background-color:#FFFFFF;height:35px;color:#000000;font-family: helvetica;font-weight: bold;text-decoration:underline;border:0px;outline: 0px;',
		               click: function() {
		            	   $(document.getElementById('copyPrjDropDown')).multipleSelect('uncheckAll');
		            	   $( this ).dialog( "close" );
		               }
		           },
		           {
		               text: "Copy Project",
		               "class": 'btn',
		               "style": 'background-color:#0770FF;height:35px;color:#FFFFFF;font-family: helvetica;font-weight: bold;',
		               click: function() {
		            	   projectCopy();
		            	   $( this ).dialog( "close" );
		               }
		           }
		       ]
		 });
}



function loadDropDownListForCopy(dropDownType,listValues)
{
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
	if(listValues){
		for(var i=0;i<listValues.length;i++){
			var option = document.createElement("OPTION");
			
			option.setAttribute("value", listValues[i].projectId);
			option.innerHTML = listValues[i].projectName;
			elm.appendChild(option);
		}
	}
	
	$(document.getElementById(dropDownType)).multipleSelect({
        filter: true,
        selectAll: false,
        allSelected: false,
        maxHeight: 250,
        single: true,
        placeholder:  'Select Project',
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