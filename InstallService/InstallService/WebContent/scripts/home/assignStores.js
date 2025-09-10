var projectTypeList;
var projectInfo;
var selectedStores;
var loadFirstTime = true;
var storesAdded = false;
var jsonAssignModel;
var jsonAssignTerritory;
function assignStores(){
	
	$('#loaderdiv').show();
	$("#data").empty();
	$("#data").load("create_Project_Step_2.html",function()
	{
		//projectId = 13113;
		//projectStatus = 'Active';
		$('.content').hide();
		$('.content2').hide();
		$('.wbDatePicker').datepickerWB({
					autoclose: true,
					format: 'mm/dd/yy'
				});
		 if(action == 'edit')
		 {
			 showDBAndPageTitleOnTopOfReports("Project List","Edit Project","projectListLoad()");
		 }else if(action == 'copy')
		 {
			 showDBAndPageTitleOnTopOfReports("Project List","Create New Project","projectListLoad()");
		 }
		 else
		 {
			 showDBAndPageTitleOnTopOfReports("Project List","Create New Project","projectListLoad()");
			 projectId = document.getElementById('projectIdHidden').value;
			 action = 'add';
		 }
		loadFirstTime = true;
		loadTabsInStores();
		//$( "#tabs" ).tabs();
		
		loadSearchTypes();
		
		if(sessionStorage.getItem('merchantSearch') != null ||
				   sessionStorage.getItem('stateSearch')!= null ||
				   sessionStorage.getItem('territorySearch')!= null ||
				   sessionStorage.getItem('merchandiserSearch')!= null ||
				   sessionStorage.getItem('territortyStatusSearch')!= null ||
				   sessionStorage.getItem('startCreationSearch')!= null ||
				   sessionStorage.getItem('endCreationSearch')!= null ||
				   sessionStorage.getItem('storeNameSearch')!= null ||
				   sessionStorage.getItem('platformSearch')!= null ||
				   sessionStorage.getItem('modelSearch')!= null ||
				   sessionStorage.getItem('acvSearch')!= null ||
				   sessionStorage.getItem('spaceDescSearch')!= null ||
				   sessionStorage.getItem('customerTypeSearch')!= null ||
				   sessionStorage.getItem('endCapSizeSearch')!= null ||
				   sessionStorage.getItem('stateStoreSearch')!= null ||
				   sessionStorage.getItem('endCapDescSearch')!= null ||
				   sessionStorage.getItem('storeEnvSearch')!= null )
		loadStoreList();
		//$('#loaderdiv').hide();
		
		
		});
	}


function downloadStoreTemplate()
{
	window.open("../DownloadExcelTemplate?requestType=assignStores&fileName=Store_Name_Template.xlsx","_blank");
}



function loadTabsInStores()
{
	//$('#dataSourceTabs div').hide();
	$('#designerTab').hide();
	$('#developerTab').hide();
	$('#dataSourceTabs div:first').show();
	$('#dataSourceTabs ul li:first').addClass('active');
	//$('#panelPropTab').hide();
	$('#dataSourceTabs ul li a').click(function(){
	$('#dataSourceTabs ul li').removeClass('active');
	$(this).parent().addClass('active');
	var currentTab = $(this).attr('href');
	$('#designerTab').hide();
	$('#developerTab').hide();
	if(currentTab == '#developerTab')
	{
		$('#developerTab').show();
		$('#designerTab').hide();
		if(loadFirstTime == true)
		{
			loadAssignedStoreList();
			loadFirstTime = false;
		}
		
	}
	else
	{
		
		$('#developerTab').hide();
		$('#designerTab').show();
	}
	return false;
	});
}

function loadSearchTypes()
{
	$('#loaderdiv').show();
	$.ajax({
		type : "POST",
		dataType : 'json',
		url : "../AssignStoresServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "getSearchDropDowns"
			  },
		success : function(data, textStatus) 
		{

			document.getElementById('stateProject').innerHTML = data.uiPropertiesList.uiPropertiesList[0].stateName;
			document.getElementById('stateAssign').innerHTML = data.uiPropertiesList.uiPropertiesList[0].stateName;
			document.getElementById('stateSearchProject').innerHTML = data.uiPropertiesList.uiPropertiesList[0].stateName + ":";
			document.getElementById('zipProject').innerHTML = data.uiPropertiesList.uiPropertiesList[0].zipName;
			document.getElementById('zipAssign').innerHTML = data.uiPropertiesList.uiPropertiesList[0].zipName;

			
			loadDropDownListInStores('merchant',data.merchantList.merchantList);
			loadDropDownListInStores('merchandiser',data.merchandiserList.merchandiserList);
			loadDropDownListInStores('state',data.stateList.stateList);
			loadDropDownListInStores('territory',data.territoryList.territoryList);
			loadDropDownListInStores('territortyStatus',data.territoryStatusList.territoryStatusList);
			loadDropDownListInStores('platform',data.platformList.platformList);
			loadDropDownListInStores('model',data.modelList.modelList);
			loadDropDownListInStores('spaceDesc',data.spaceDescList.spaceDescList);
			loadDropDownListInStores('customerType',data.customerTypeList.customerTypeList);
			loadDropDownListInStores('endCapSize',data.endCapSizeList.endCapSizeList);
			loadDropDownListInStores('endCapDesc',data.endCapDescList.endCapDescList);
			loadDropDownListInStores('storeType',data.storeTypeList.storeTypeList);
			
			//assigned stores search drop list
			
			loadDropDownListInStores('assignedMerchant',data.merchantList.merchantList);
			loadDropDownListInStores('assignedTerritory',data.territoryList.territoryList);
			loadDropDownListInStores('city',data.cityList.cityList);
			//loadStoreList();
			 
			/* $('#table_id').DataTable({
				    responsive: true,
				    "bFilter": false,
				    "scrollX": true,
				    "iDisplayLength":25,
				    "bSort": true,
				    "fnDrawCallback": function () {
				    	$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
				    }
			 });*/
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



function loadDropDownListInStores(dropDownType,listValues,placeHolder)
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
			
			option.setAttribute("value", listValues[i].value);
			option.innerHTML = listValues[i].value;
			elm.appendChild(option);
		}
	}
	var placeholder = "Select";
	if((dropDownType == "merchant") || (dropDownType == "assignedMerchant") ){
		placeholder = "Merchant";
	}else if(dropDownType == "merchandiser"){
		placeholder = "Merchandiser";
	}else if(dropDownType == "state"){
		placeholder = "State";
	}else if((dropDownType == "territory") || (dropDownType == "assignedTerritory")){
		placeholder = "Territory";
	}else if(dropDownType == "territortyStatus"){
		placeholder = "Territory Status";
	}else if(dropDownType == "platform"){
		placeholder = "Platform";
	}else if(dropDownType == "model"){
		placeholder = "Model";
	}else if(dropDownType == "spaceDesc"){
		placeholder = "Space Desc";
	}else if(dropDownType == "customerType"){
		placeholder = "Customer Type";
	}else if(dropDownType == "endCapSize"){
		placeholder = "End Cap Size";
	}else if(dropDownType == "endCapDesc"){
		placeholder = "End Cap Desc";
	}else if(dropDownType == "storeType"){
		placeholder = "Store Profile Trait";
	}else if(dropDownType == "dm"){
		placeholder = "DM";
	}else if(dropDownType == "city"){
		placeholder = "City";
	} 
	
	$(document.getElementById(dropDownType)).multipleSelect({
        filter: true,
        selectAll: true,
        allSelected: false,
        maxHeight: 250,
        placeholder:  placeholder,
        position: {
            my: 'center',
            at: 'center',
            select: 'single'
           // only include the "of" property if you want to position
           // the menu against an element other than the button.
           // multiselect automatically sets "of" unless you explictly
           // pass in a value.
         }
    });
	
	if(window.sessionStorage.length > 0){
		var a = [];
		if(sessionStorage.getItem(dropDownType+"Search") != null){
		a = sessionStorage.getItem(dropDownType+"Search").split(","); // Delimiter is a string
		}
		$(document.getElementById(dropDownType)).multipleSelect('setSelects',a);
	}else{
	$(document.getElementById(dropDownType)).multipleSelect('uncheckAll');
	}
	
	
	//$(document.getElementById(dropDownType)).multipleSelect('uncheckAll');
	$(".ms-search").css("width","100%"); 
	
}

function onSearchAssignedStoreList(){
	if((encodeURIComponent($("#merchant").multipleSelect("getSelects"))!= '' && encodeURIComponent($("#merchant").multipleSelect("getSelects")) != null ) || 
			(encodeURIComponent($("#state").multipleSelect("getSelects"))!= '' && encodeURIComponent($("#state").multipleSelect("getSelects")) != null ) || 
			(encodeURIComponent($("#territory").multipleSelect("getSelects"))!= '' && encodeURIComponent($("#territory").multipleSelect("getSelects")) != null ) || 
			(encodeURIComponent($("#merchandiser").multipleSelect("getSelects"))!= '' && encodeURIComponent($("#merchandiser").multipleSelect("getSelects")) != null ) || 
			(encodeURIComponent($("#territortyStatus").multipleSelect("getSelects"))!= '' && encodeURIComponent($("#territortyStatus").multipleSelect("getSelects")) != null ) || 
			(document.getElementById('startCreation').value!= '' && document.getElementById('startCreation').value != null ) || 
			(document.getElementById('endCreation').value!= '' && document.getElementById('endCreation').value != null ) || 
			(encodeURIComponent(document.getElementById('storeName').value)!= '' && encodeURIComponent(document.getElementById('storeName').value) != null ) || 
			(encodeURIComponent($("#platform").multipleSelect("getSelects"))!= '' && encodeURIComponent($("#platform").multipleSelect("getSelects")) != null ) || 
			(encodeURIComponent($("#model").multipleSelect("getSelects"))!= '' &&  encodeURIComponent($("#model").multipleSelect("getSelects"))!= null ) || 
			(document.getElementById('acv').value!= '' && document.getElementById('acv').value != null ) || 
			(encodeURIComponent($("#spaceDesc").multipleSelect("getSelects"))!= '' && encodeURIComponent($("#spaceDesc").multipleSelect("getSelects")) != null ) || 
			(encodeURIComponent($("#customerType").multipleSelect("getSelects"))!= '' && encodeURIComponent($("#customerType").multipleSelect("getSelects")) != null ) || 
			(encodeURIComponent($("#endCapSize").multipleSelect("getSelects"))!= '' && encodeURIComponent($("#endCapSize").multipleSelect("getSelects")) != null ) || 
			(encodeURIComponent($("#endCapDesc").multipleSelect("getSelects"))!= '' && encodeURIComponent($("#endCapDesc").multipleSelect("getSelects")) != null ) || 
			(encodeURIComponent($("#storeType").multipleSelect("getSelects"))!= '' && encodeURIComponent($("#storeType").multipleSelect("getSelects")) != null ) || 
			(document.getElementById('storeEnv').value!= '' &&document.getElementById('storeEnv').value  != null )
			|| storesAdded || 
			(document.getElementById('remoteStoresProjects').value != null && document.getElementById('remoteStoresProjects').value != "") ||
            (document.getElementById('merchandisedStoresProjects').value != null && document.getElementById('merchandisedStoresProjects').value != "") ||
            (document.getElementById('nonMerchandisedStoresProjects').value != null && document.getElementById('nonMerchandisedStoresProjects').value != ""))

			{
		setSearchAssignedParam();
		loadStoreList();
		$('.content').hide();
		$('.content2').hide();
			}else
			{
				$('#loaderdiv').hide();
				jAlert("Please select atleast one search criteria","Warning");
				return false;
			}
	
}

function setSearchAssignedParam(){

	//alert("setSearchParam: " + $("#stateStore").multipleSelect("getSelects"));
	sessionStorage.setItem("storeEnvSearch", document.getElementById('storeEnv').value);
	sessionStorage.setItem("merchantSearch", $("#merchant").multipleSelect("getSelects"));
	sessionStorage.setItem("stateSearch", $("#state").multipleSelect("getSelects"));
	sessionStorage.setItem("territorySearch", $("#territory").multipleSelect("getSelects"));
	sessionStorage.setItem("merchandiserSearch", $("#merchandiser").multipleSelect("getSelects"));
	sessionStorage.setItem("territortyStatusSearch", $("#territortyStatus").multipleSelect("getSelects"));
	sessionStorage.setItem("platformSearch", $("#platform").multipleSelect("getSelects"));
	sessionStorage.setItem("modelSearch", $("#model").multipleSelect("getSelects"));
	sessionStorage.setItem("spaceDescSearch", $("#spaceDesc").multipleSelect("getSelects"));
	sessionStorage.setItem("customerTypeSearch", $("#customerType").multipleSelect("getSelects"));
	sessionStorage.setItem("endCapSizeSearch",  $("#endCapSize").multipleSelect("getSelects"));
	sessionStorage.setItem("endCapDescSearch", $("#endCapDesc").multipleSelect("getSelects"));
	sessionStorage.setItem("storeTypeSearch", $("#storeType").multipleSelect("getSelects"));
	
	sessionStorage.setItem("storeNameSearch", document.getElementById('storeName').value);
	sessionStorage.setItem("startCreationSearch", document.getElementById('startCreation').value);
	sessionStorage.setItem("endCreationSearch", document.getElementById('endCreation').value);
	sessionStorage.setItem("acvSearch", document.getElementById('acv').value);
	sessionStorage.setItem("storeEnvSearch", document.getElementById('storeEnv').value);
	
	 var remoteStores = 'No';
	    if($("#remoteStoresProjects").prop('checked') == true){
	        remoteStores = 'Yes';
	    }
	    var merchandisedStores = 'No';
	    if($("#merchandisedStoresProjects").prop('checked') == true){
	        merchandisedStores = 'Yes';
	    }
        var nonMerchandisedStores = 'No';
        if($("#nonMerchandisedStoresProjects").prop('checked') == true){
            nonMerchandisedStores = 'Yes';
        }        
	    var allStores = 'No';
	    if($("#allStoresProjects").prop('checked') == true){
	    	allStores = 'Yes';
	    } 
	    sessionStorage.setItem("remoteStoresProjects", remoteStores);
	    sessionStorage.setItem("merchandisedStoresProjects", merchandisedStores);
        sessionStorage.setItem("nonMerchandisedStoresProjects", nonMerchandisedStores);
	    sessionStorage.setItem("allStoresProjects", allStores);

//	alert("sessionStorage.getItem: " + sessionStorage.getItem('stateStoreSearch'));
	
}

function setStoreSearchParams(){
	
	 var remoteStores = 'No';
	    if($("#remoteStoresAssignedProjects").prop('checked') == true){
	        remoteStores = 'Yes';
	    }
	    var merchandisedStores = 'No';
	    if($("#merchandisedStoresAssignedProjects").prop('checked') == true){
	        merchandisedStores = 'Yes';
	    }
        var nonMerchandisedStores = 'No';
        if($("#nonMerchandisedStoresAssignedProjects").prop('checked') == true){
            nonMerchandisedStores = 'Yes';
        }
	    var allStores = 'No';
	    if($("#allStoresAssignedProjects").prop('checked') == true){
	    	allStores = 'Yes';
	    } 
	    sessionStorage.setItem("remoteStoresAssign", remoteStores);
	    sessionStorage.setItem("merchandisedStoresAssign", merchandisedStores);
        sessionStorage.setItem("nonMerchandisedStoresAssign", nonMerchandisedStores);
	    sessionStorage.setItem("allStoresAssign", allStores);

}

function loadStoreList()
{
	$('#loaderdiv').show();
	
	if( window.sessionStorage.length > 0)
	{
	
    $.ajax({
		type : "POST",
		dataType : 'json',
		url : "../AssignStoresServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "getStores",
			   "merchant" : sessionStorage.getItem('merchantSearch'),
			   "state" : sessionStorage.getItem('stateSearch'),
			   "territory" : sessionStorage.getItem('territorySearch'),
			   "merchandiser" : sessionStorage.getItem('merchandiserSearch'),
			   "territortyStatus" : sessionStorage.getItem('territortyStatusSearch'),
			   "startDate" : sessionStorage.getItem('startCreationSearch'),
			   "endDate" : sessionStorage.getItem('endCreationSearch'),
			   "storeName" : sessionStorage.getItem('storeNameSearch'),
			   "platform" : sessionStorage.getItem('platformSearch'),
			   "model" : sessionStorage.getItem('modelSearch'),
			   "acv" : sessionStorage.getItem('acvSearch'),
			   "spaceDesc" : sessionStorage.getItem('spaceDescSearch'),
			   "customerType" : sessionStorage.getItem('customerTypeSearch'),
			   "endCapSize" : sessionStorage.getItem('endCapSizeSearch'),
			   "endCapDesc" : sessionStorage.getItem('stateStoreSearch'),
			   "storeType" : sessionStorage.getItem('endCapDescSearch'),
			   "storeEnv" : sessionStorage.getItem('storeEnvSearch'),
			   "projectId" : projectId,
			   "remoteStores" : sessionStorage.getItem('remoteStoresProjects'),
               "merchandisedStores" : sessionStorage.getItem('merchandisedStoresProjects'),
               "nonMerchandisedStores" : sessionStorage.getItem('nonMerchandisedStoresProjects')
			  },
		success : function(data, textStatus) 
		{
			
			storesAdded = false;
			 $('#table_id').dataTable().fnDestroy();
			 var elm = document.getElementById('tableBody');
			 $(elm).empty();
			 if(data.storeList != null)
			 {
				 loadStoresTable(data.storeList.storeList,'tableBody');
			 }
			 
			 $('#table_id').DataTable({
				    responsive: true,
				    "bFilter": false,
				    "scrollX": true,
				    "iDisplayLength":25,
				    "aoColumnDefs": [
				                     { 'bSortable': false, 'aTargets': [ 0 ] }
				                  ],
				    "fnDrawCallback": function () {
				    	//$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
				    	 $(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
			        	   $(".DTFC_LeftBodyLiner table").find('#thead').css({"height":"0px"});
				    }
			 });
			 
			 $("#table_id_wrapper").css({"width":"100%","margin":"5px"});
			 $( "table.reference th" ).addClass( "tableHeader" );
			 $(".dataTables_scroll").css({"width":"100%"});
			 $(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
			 $(".dataTables_scrollHeadInner").css({"margin-right":"100%"});
			 $("a .current").css({"background-color":"#0770FF"});
			 ////$("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
			 $(".gradeX td").css({"fongt-size":"16px"});
			 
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
	}else{
		$.ajax({
			type : "POST",
			dataType : 'json',
			url : "../AssignStoresServlet",
			headers : {
				"cache-control" : "no-cache"
			},
			 data: {
				   "action" : "getStores",
				   "merchant" : encodeURIComponent($("#merchant").multipleSelect("getSelects")),
				   "state" : encodeURIComponent($("#state").multipleSelect("getSelects")),
				   "territory" : encodeURIComponent($("#territory").multipleSelect("getSelects")),
				   "merchandiser" : encodeURIComponent($("#merchandiser").multipleSelect("getSelects")),
				   "territortyStatus" : encodeURIComponent($("#territortyStatus").multipleSelect("getSelects")),
				   "startDate" : document.getElementById('startCreation').value,
				   "endDate" : document.getElementById('endCreation').value,
				   "storeName" : encodeURIComponent(document.getElementById('storeName').value),
				   "platform" : encodeURIComponent($("#platform").multipleSelect("getSelects")),
				   "model" : encodeURIComponent($("#model").multipleSelect("getSelects")),
				   "acv" : document.getElementById('acv').value,
				   "spaceDesc" : encodeURIComponent($("#spaceDesc").multipleSelect("getSelects")),
				   "customerType" : encodeURIComponent($("#customerType").multipleSelect("getSelects")),
				   "endCapSize" : encodeURIComponent($("#endCapSize").multipleSelect("getSelects")),
				   "endCapDesc" : encodeURIComponent($("#endCapDesc").multipleSelect("getSelects")),
				   "storeType" : encodeURIComponent($("#storeType").multipleSelect("getSelects")),
				   "storeEnv" : document.getElementById('storeEnv').value,
				   "projectId" : projectId
				  },
			success : function(data, textStatus) 
			{
				storesAdded = false;
				 $('#table_id').dataTable().fnDestroy();
				 var elm = document.getElementById('tableBody');
				 $(elm).empty();
				 if(data.storeList != null)
				 {
					 loadStoresTable(data.storeList.storeList,'tableBody');
				 }
				 
				 $('#table_id').DataTable({
					    responsive: true,
					    "bFilter": false,
					    "scrollX": true,
					    "iDisplayLength":25,
					    "aoColumnDefs": [
					                     { 'bSortable': false, 'aTargets': [ 0 ] }
					                  ],
					    "fnDrawCallback": function () {
					    	//$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
					    	 $(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
				        	   $(".DTFC_LeftBodyLiner table").find('#thead').css({"height":"0px"});
					    }
				 });
				 
				 $("#table_id_wrapper").css({"width":"100%","margin":"5px"});
				 $( "table.reference th" ).addClass( "tableHeader" );
				 $(".dataTables_scroll").css({"width":"100%"});
				 $(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
				 $(".dataTables_scrollHeadInner").css({"margin-right":"100%"});
				 $("a .current").css({"background-color":"#0770FF"});
				 ////$("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
				 $(".gradeX td").css({"fongt-size":"16px"});
				 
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


function onClearOnStoreListSearch()
{
	
	$(document.getElementById('merchant')).multipleSelect('uncheckAll');
	$(document.getElementById('state')).multipleSelect('uncheckAll');
	$(document.getElementById('territory')).multipleSelect('uncheckAll');
	$(document.getElementById('merchandiser')).multipleSelect('uncheckAll');
	$(document.getElementById('territortyStatus')).multipleSelect('uncheckAll');
	$(document.getElementById('platform')).multipleSelect('uncheckAll');
	$(document.getElementById('model')).multipleSelect('uncheckAll');
	$(document.getElementById('spaceDesc')).multipleSelect('uncheckAll');
	$(document.getElementById('customerType')).multipleSelect('uncheckAll');
	$(document.getElementById('endCapSize')).multipleSelect('uncheckAll');
	$(document.getElementById('endCapDesc')).multipleSelect('uncheckAll');
	$(document.getElementById('storeType')).multipleSelect('uncheckAll');
	
	
	document.getElementById('storeName').value = "";
	document.getElementById('startCreation').value = "";
	document.getElementById('endCreation').value="";
	document.getElementById('acv').value="";
	document.getElementById('storeEnv').value="";
	
	sessionStorage.setItem("remoteStoresProjects","No");
	sessionStorage.setItem("merchandisedStoresProjects","No");
	sessionStorage.setItem("allStoresProjects","Yes");
	loadStoreList();
}


function loadAssignedStoreList()
{
	$('#loaderdiv').show();
	setStoreSearchParams();
	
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
			   "assignedMerchant" : encodeURIComponent($("#assignedMerchant").multipleSelect("getSelects")),
			   "assignedTerritory" : encodeURIComponent($("#assignedTerritory").multipleSelect("getSelects")),
			   "city" : encodeURIComponent($("#city").multipleSelect("getSelects")),
			   "name" : encodeURIComponent(document.getElementById('name').value),
			   "number" : encodeURIComponent(document.getElementById('number').value),
			   "dm" : encodeURIComponent(document.getElementById('dm').value),
			   "projectId" : projectId,
			   "remoteStores" : encodeURIComponent(sessionStorage.getItem("remoteStoresAssign")),
			   "merchandisedStores" : encodeURIComponent(sessionStorage.getItem("merchandisedStoresAssign")),
               "nonMerchandisedStores" : encodeURIComponent(sessionStorage.getItem("nonMerchandisedStoresAssign")),
			   "allStoresAssign" : encodeURIComponent(sessionStorage.getItem("allStoresAssign"))
			   
			  },
		success : function(data, textStatus) 
		{
			
			 $('#assigned_store_table').dataTable().fnDestroy();
			 var elm = document.getElementById('tableBody1');
			 $(elm).empty();
			 if(data.assignedStoreList != null)
			 {
				 loadAssignedStoresTable(data.assignedStoreList.assignStoreList,'tableBody1');
			 }
			 
			 $('#assigned_store_table').DataTable({
				    responsive: true,
				    "bFilter": false,
				    "scrollX": true,
				    "iDisplayLength":25,
				    "fnDrawCallback": function () {
				    	$(".dataTables_scrollBody table").find('#thead1').css({"height":"0px"});
				    	$(".DTFC_LeftBodyLiner table").find('#thead1').css({"height":"0px"});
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
			$('#loaderdiv').hide();
			//document.getElementById('data').innerHTML = errorMessage;
			//displayMsg();
		}
	});
	
	
}



function onClearOnAssignStoreListSearch()
{
	
	$(document.getElementById('assignedTerritory')).multipleSelect('uncheckAll');
	$(document.getElementById('assignedMerchant')).multipleSelect('uncheckAll');
	$(document.getElementById('city')).multipleSelect('uncheckAll');
	document.getElementById('name').value = "";
	document.getElementById('number').value = "";
	document.getElementById('dm').value = "";
	sessionStorage.setItem("remoteStoresAssign", "No");
	sessionStorage.setItem("merchandisedStoresAssign", "No");
	sessionStorage.setItem("allStoresAssign", "Yes");
	loadAssignedStoreList();
	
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
		flag = 1;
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

function onSelectOrUnselectAssignStores(ele)
{
	 //$("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
	if ($(ele).is(":checked"))
	{
		
	}else
	{
		$("#assignedSelectAll").prop("checked", false);
	}
}

function assignStoresBtn()
{
	
	$('#loaderdiv').show();
	 var oTable = $('#table_id').dataTable();
	var checkedVals = $('input:checked', oTable.fnGetNodes()).map(function() {
	    return this.id;
	}).get();
	
	if(checkedVals == '')
	{
		jAlert('Please select a store');
		$('#loaderdiv').hide();
	}else
	{
		$('#loaderdiv').show();
		$.ajax({
			type : "POST",
			dataType : 'json',
			async : true,
			url : "../AssignStoresServlet",
			headers : {
				"cache-control" : "no-cache"
			},
			 data: {
				   "action" : "assignStores",
				   "stores" : encodeURIComponent(checkedVals.join(",")),
				   //"projectId" : document.getElementById('projectId').value
				   "projectId" : projectId
				  },
			success : function(data, textStatus) 
			{
				loadAssignedStoreList();
				storesAdded = true;
				loadStoreList();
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


function removeAssignStoresBtn()
{
	$('#loaderdiv').show();
	 var oTable = $('#assigned_store_table').dataTable();

		
		var checkedVals = $('input:checked', oTable.fnGetNodes()).map(function() {
		    return this.id;
		}).get();
	
	if(checkedVals == '')
	{
		jAlert('Please select a store','Warning');
		$('#loaderdiv').hide();
	}else
	{
		$.ajax({
			type : "POST",
			dataType : 'json',
			async : true,
			url : "../AssignStoresServlet",
			headers : {
				"cache-control" : "no-cache"
			},
			 data: {
				   "action" : "removeAssignStores",
				   "stores" : encodeURIComponent(checkedVals.join(",")),
				   //"projectId" : document.getElementById('projectId').value
				   "projectId" : projectId
				  },
			success : function(data, textStatus) 
			{
				loadAssignedStoreList();
				$('#loaderdiv').hide();
			},
			error : function(xhr, textStatus, errorThrown) {
				//save = "false";
				//errorMessage = "<table style='width:100%; height:100%;background-color:#fff; border-radius:15px;'><tr><td styel='width:100%; height:100%;' align='center' valign='center'><span style='color:red'>Sorry, Requested action cannot be performed.</span></td></tr></table>";
				alert("fail...");
				$('#loaderdiv').hide();
				//document.getElementById('data').innerHTML = errorMessage;
				//displayMsg();
			}
		});
	}
	
}


function loadStoresTable(storesList,tbody)
{
	var elm = document.getElementById(tbody);
	$(elm).empty();
	if(storesList != null)
	{
		for(var i = 0; storesList.length && storesList[i]; i++)
		{
			$(elm).append("<tr class='odd gradeX tblTr' style='width:100%'><td><input type='checkbox' class='checkbox' id="+storesList[i].storeId+" onchange='onSelectOrUnselect(this)'/></td> <td class='tblTd'>"+storesList[i].storeName+"</td> <td class='tblTd'>"+storesList[i].address+"</td> <td class='tblTd'>"+storesList[i].city+"</td> <td class='tblTd'>"+storesList[i].state+"</td> <td class='tblTd' align='right'>"+storesList[i].zip+"</td> <td class='tblTd'>"+storesList[i].phone+"</td> <td class='tblTd'>"+storesList[i].territory+"</td>	<td class='tblTd'>"+storesList[i].rep+"</td></tr>");
		}
	}
	
}
 

function loadAssignedStoresTable(storesList,tbody)
{
	var elm = document.getElementById(tbody);
	$(elm).empty();
	if(storesList != null)
	{
		for(var i = 0; storesList.length && storesList[i]; i++)
		{
			$(elm).append("<tr class='odd gradeX tblTr' style='width:100%'><td><input type='checkbox' class='checkbox1' id="+storesList[i].storeId+" onchange='onSelectOrUnselectAssignStores(this)'/></td> <td class='tblTd'>"+storesList[i].storeName+"</td> <td class='tblTd'>"+storesList[i].address+"</td> <td class='tblTd'>"+storesList[i].city+"</td> <td class='tblTd'>"+storesList[i].state+"</td> <td class='tblTd' align='right'>"+storesList[i].zip+"</td> <td class='tblTd'>"+storesList[i].phone+"</td> <td class='tblTd'>"+storesList[i].territory+"</td>	<td class='tblTd'>"+storesList[i].rep+"</td></tr>");
			if((storesList[i].visited == '1' || storesList[i].visited == 1 ))
			{
				document.getElementById(storesList[i].storeId).disabled = true;
				$(document.getElementById(storesList[i].storeId)).removeClass( "checkbox1" );
				
		        
		        /*$(document.getElementById(storesList[i].storeId)).hover(function(e) {
		          $('#pop-up').show();
		      
		        }, function() {
		          $('#pop-up').hide();
		        });
		        
		        $(document.getElementById(storesList[i].storeId)).mousemove(function(e) {
		          $("#pop-up").css('top', e.pageY + moveDown).css('left', e.pageX + moveLeft);
		        });*/
				
			}
		}
	}
	
}




function onUploadExcel()
{
	$('#loaderdiv').show();
	
	var tempWBPath = document.getElementById('uploadStoreExcel').value;
	if(tempWBPath != null && tempWBPath.trim().length == 0 && (tempWBPath.indexOf(".xls") == -1 && tempWBPath.indexOf(".xlsx") == -1))
	{
		document.getElementById('uploadStoreExcel').value ='';
		$('#loaderdiv').hide();
		jAlert("Please select an excel to upload ", "Warning");
	}else
	{
		var uploadedFiles = new FormData();
		
		uploadedFiles.append('fileName', document.getElementById("uploadStoreExcel").value);
		uploadedFiles.append('file',$("#uploadStoreExcel")[0].files[0]);
			
		
	    $.ajax({
			type : "POST",
			dataType : 'json',
			async : true,
			url : "../ExcelUploadServlet",
			headers : {
				"cache-control" : "no-cache"
			},		
			 processData: false,
			contentType: false,
			data: uploadedFiles,		
			success : function(data, textStatus) 
			{
			
				$("#selectAll").prop("checked", false);
				$('#table_id').dataTable().fnDestroy();
				var elm = document.getElementById('tableBody');
				$(elm).empty();
				loadStoresTable(data.storeList.storeList,'tableBody');
				$('#table_id').DataTable({
					responsive: true,
					"bFilter": false,
					"scrollX": true,
					"iDisplayLength":25,
					"fnDrawCallback": function () {
				    	$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
				    }
				});			 
				$("#table_id_wrapper").css({"width":"100%","margin":"5px"});
				$("#table_id_length").css({"width":"50%","margin":"5px"});
				$("#table_id_info").css({"width":"50%"});
				$("#table_id_paginate").css({"width":"50%"});
				$( "table.reference th" ).addClass( "tableHeader" );
				$(".dataTables_scroll").css({"width":"100%"});
				$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
				$("a .current").css({"background-color":"#0770FF"});
				//$(".dbListLeft").height($(".data").height()+20);
				//$("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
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


function populateAssignedModelList(){
	//var x = document.getElementById("platformStore").value;
	var x =  encodeURIComponent($("#platform").multipleSelect("getSelects"));
    //alert("You selected id: " + x);
    if(x.length > 0){
   // alert(x);	
    //	document.getElementById("modelStore").empty();

    	$('#loaderdiv').show();
    	$.ajax({
    		type : "POST",
    		dataType : 'json',
    		url : "../CreateStoreServlet",
    		async:false,
    		headers : {
    			"cache-control" : "no-cache"
    		},
    		 data: {
    			   "action" : "getModelDropDown",
    			   "platformValue" : x
    			  },
    		success : function(data, textStatus) 
    		{
    			if(data.platformModelList != null){
    			loadDropDownListStoresSearch('model',data.platformModelList.platformModelList);
    			}
    			$('#loaderdiv').hide();
    			
    		},
    		error : function(xhr, textStatus, errorThrown) {
    			jAlert('Unable to load data', 'Error');
    			$('#loaderdiv').hide();
    			
    		}
    	});

    }
    else{
    	
    	loadDropDownListStoresSearch('model',jsonAssignModel);
    	/*
    		$('#loaderdiv').show();
    		$.ajax({
    			type : "POST",
    			dataType : 'json',
    			url : "../AssignStoresServlet",
    			headers : {
    				"cache-control" : "no-cache"
    			},
    			 data: {
    				   "action" : "getSearchDropDowns"
    				  },
    			success : function(data, textStatus) 
    			{
    				loadDropDownListInStores('model',data.modelList.modelList);
    				$('#loaderdiv').hide();
    				  				
    			},
    			error : function(xhr, textStatus, errorThrown) {
    				
    				jAlert('Unable to load data', 'Error');
    				$('#loaderdiv').hide();
    				
    			}
    		});
    	*/}
    
}

function populateAssignedTerritoryList(){
	//var x = document.getElementById("platformStore").value;
	var x =  encodeURIComponent($("#state").multipleSelect("getSelects"));
    //alert("You selected id: " + x);
    if(x.length > 0){
   // alert(x);	
    //	document.getElementById("modelStore").empty();

    	$('#loaderdiv').show();
    	$.ajax({
    		type : "POST",
    		dataType : 'json',
    		url : "../CreateStoreServlet",
    		async:false,
    		headers : {
    			"cache-control" : "no-cache"
    		},
    		 data: {
    			   "action" : "getTerrDropDown",
    			   "stateValue" : x
    			  },
    		success : function(data, textStatus) 
    		{
    			if(data.stateTerrList != null)
   			 {
    			loadDropDownListStoresSearch('territory',data.stateTerrList.stateTerrList);
   			 }
    			$('#loaderdiv').hide();
    			
    		},
    		error : function(xhr, textStatus, errorThrown) {
    			jAlert('Unable to load data', 'Error');
    			$('#loaderdiv').hide();
    			
    		}
    	});
    	//$('#loaderdiv').hide();
    }
    else{
    	loadDropDownListStoresSearch('territory',jsonAssignTerritory);
    	/*
    	 		$('#loaderdiv').show();
    		$.ajax({
    			type : "POST",
    			dataType : 'json',
    			url : "../AssignStoresServlet",
    			headers : {
    				"cache-control" : "no-cache"
    			},
    			 data: {
    				   "action" : "getSearchDropDowns"
    				  },
    			success : function(data, textStatus) 
    			{
    				loadDropDownListInStores('territory',data.territoryList.territoryList);
    				$('#loaderdiv').hide();
    				  				
    			},
    			error : function(xhr, textStatus, errorThrown) {
    				
    				jAlert('Unable to load data', 'Error');
    				$('#loaderdiv').hide();
    				
    			}
    		});
    		//$('#loaderdiv').hide();
    	*/}
    
}


