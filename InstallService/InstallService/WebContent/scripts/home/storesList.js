var storeTypeList;
var storeInfo;
var selectedStores;
var loadFirstTime = true;
var flag = 0;
var format;
var zipVal;
var stateVal;

function showStoreList(){
	$('#loaderdiv').show();
	$("#data").empty();
	
	$("#data").load("store_list.html",function()
	{
		$('#loaderdiv').hide();
		//projectId = 13113;
		//projectStatus = 'Active';s
		$('.content').hide();
		$('.content2').hide();
		$('.wbDatePicker').datepickerWB({
					autoclose: true,
					format: 'mm/dd/yy',
				});
		 if(action == 'edit')
		 {
			 showDBAndPageTitleOnTopOfReports("Stores","Edit Store","showStoreList()");
		 }else
		 {
			 showDBAndPageTitleOnTopOfReports("Stores","Store List","showStoreList()");
			
			 action = 'add';
		 }
		
		
		$('#storeTable_id').dataTable().fnDestroy();
		loadStoreSearchTypes();
		loadStoresList();
	
	
		});
		
			
	
	}



function setSearchParam(){
	//alert("setSearchParam: " + $("#stateStore").multipleSelect("getSelects"));
	sessionStorage.setItem("storeEnvStoreSearch", document.getElementById('storeEnvStore').value);
	sessionStorage.setItem("merchantStoreSearch", $("#merchantStore").multipleSelect("getSelects"));
	sessionStorage.setItem("stateStoreSearch", $("#stateStore").multipleSelect("getSelects"));
	sessionStorage.setItem("territoryStoreSearch", $("#territoryStore").multipleSelect("getSelects"));
	sessionStorage.setItem("merchandiserStoreSearch", $("#merchandiserStore").multipleSelect("getSelects"));
	sessionStorage.setItem("territortyStatusStoreSearch", $("#territortyStatusStore").multipleSelect("getSelects"));
	sessionStorage.setItem("platformStoreSearch", $("#platformStore").multipleSelect("getSelects"));
	sessionStorage.setItem("modelStoreSearch", $("#modelStore").multipleSelect("getSelects"));
	sessionStorage.setItem("spaceDescStoreSearch", $("#spaceDescStore").multipleSelect("getSelects"));
	sessionStorage.setItem("customerTypeStoreSearch", $("#customerTypeStore").multipleSelect("getSelects"));
	sessionStorage.setItem("endCapSizeStoreSearch",  $("#endCapSizeStore").multipleSelect("getSelects"));
	sessionStorage.setItem("endCapDescStoreSearch", $("#endCapDescStore").multipleSelect("getSelects"));
	sessionStorage.setItem("storeTypeStoreSearch", $("#storeTypeStore").multipleSelect("getSelects"));
	sessionStorage.setItem("dmStoreSearch", $("#dmStore").multipleSelect("getSelects"));
	sessionStorage.setItem("storeNameStoreSearch", document.getElementById('storeNameStore').value);
	sessionStorage.setItem("startCreationStoreSearch", document.getElementById('startCreationStore').value);
	sessionStorage.setItem("endCreationStoreSearch", document.getElementById('endCreationStore').value);
	sessionStorage.setItem("acvStoreSearch", document.getElementById('acvStore').value);
	sessionStorage.setItem("storeEnvStoreSearch", document.getElementById('storeEnvStore').value);
	sessionStorage.setItem("cityStoreSearch", $("#cityStore").multipleSelect("getSelects"));
	var activeStore = 'No';
	if($("#activeStore").prop('checked') == true){
		activeStore = 'Yes';
	}
	var inactiveStore = 'No';
	if($("#inactiveStore").prop('checked') == true){
		inactiveStore = 'Yes';
	}	
	sessionStorage.setItem("activeStore", activeStore);
	sessionStorage.setItem("inactiveStore", inactiveStore);
    
    var remoteStores = 'No';
    if($("#remoteStores").prop('checked') == true){
        remoteStores = 'Yes';
    }
    var merchandisedStores = 'No';
    if($("#merchandisedStores").prop('checked') == true){
        merchandisedStores = 'Yes';
    }
    var nonMerchandisedStores = 'No';
    if($("#nonMerchandisedStores").prop('checked') == true){
        nonMerchandisedStores = 'Yes';
    }
    var allStores = 'No';
    if($("#allStores").prop('checked') == true){
    	allStores = 'Yes';
    } 
    sessionStorage.setItem("remoteStores", remoteStores);
    sessionStorage.setItem("merchandisedStores", merchandisedStores);
    sessionStorage.setItem("nonMerchandisedStores", nonMerchandisedStores);
    sessionStorage.setItem("allStores", allStores);
	}


function storesListLoad()
{
	showDBAndPageTitleOnTopOfReports("Stores","Store List","storesListLoad()");
	$("#data").empty();
	$("#data").load("store_list.html",function(){
		
		$('.wbDatePicker').datepickerWB({
			autoclose: true,
			format: 'mm/dd/yy',
		});
		$('.content').hide();
	//	$('#storeTable_id').dataTable().fnDestroy();		
		loadStoresList();
		
	});
	
}

function loadStoreSearchTypes()
{
	$('#loaderdiv').show();
	$.ajax({
		type : "POST",
		dataType : 'json',
		url : "../AssignStoresServlet",
		async:false,
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "getSearchDropDowns"
			  },
		success : function(data, textStatus) 
		{
			loadDropDownListStoresSearch('merchantStore',data.merchantList.merchantList);
			loadDropDownListStoresSearch('merchandiserStore',data.repOnlyList.repOnlyList);
			loadDropDownListStoresSearch('stateStore',data.stateabbrList.stateabbrList);
			loadDropDownListStoresSearch('territoryStore',data.territoryList.territoryList);
			loadDropDownListStoresSearch('territortyStatusStore',data.territoryStatusList.territoryStatusList);
			loadDropDownListStoresSearch('platformStore',data.platformList.platformList);
			loadDropDownListStoresSearch('modelStore',data.modelList.modelList);
			loadDropDownListStoresSearch('spaceDescStore',data.spaceDescList.spaceDescList);
			loadDropDownListStoresSearch('customerTypeStore',data.customerTypeList.customerTypeList);
			loadDropDownListStoresSearch('endCapSizeStore',data.endCapSizeList.endCapSizeList);
			loadDropDownListStoresSearch('endCapDescStore',data.endCapDescList.endCapDescList);
			loadDropDownListStoresSearch('storeTypeStore',data.storeTypeList.storeTypeList);
			loadDropDownListStoresSearch('dmStore',data.dmList.dmList);
			loadDropDownListStoresSearch('cityStore',data.cityList.cityList);
			
			//
		//	loadDropDownStoreListRep('repDropDownStoreMove',data.merchandiserList.merchandiserList);
			loadDropDownStoreListTer('terDropDownStoreMove',data.terRepList.terRepList);
			$('#loaderdiv').hide();
			
		},
		error : function(xhr, textStatus, errorThrown) {
			jAlert('Unable to load data', 'Error');
			$('#loaderdiv').hide();
			
		}
	});
}


function loadStoresList()
{
	$('#loaderdiv').show();
	var activeStore = "";
	var inactiveStore = "";
	var remoteStores = "";
	var merchandisedStores = "";
    var nonMerchandisedStores = "";

	if($("#activeStore").prop('checked') == true){
		activeStore = 'Yes';
		inactiveStore = 'No';
		$("#inactiveStore").prop( "checked", false );
	}
	
	if($("#inactiveStore").prop('checked') == true){
		inactiveStore = 'Yes';
		activeStore = 'No';
		$("#activeStore").prop( "checked", false );
	}	
	
	if($("#remoteStores").prop('checked') == true){
		remoteStores = 'Yes';
		merchandisedStores = 'No';
        nonMerchandisedStores = 'No';
		$("#merchandisedStores").prop( "checked", false );
        $("#nonMerchandisedStores").prop( "checked", false );
	}
	
	if($("#merchandisedStores").prop('checked') == true){
		merchandisedStores = 'Yes';
		remoteStores = 'No';
        nonMerchandisedStores = 'No';
		$("#remoteStores").prop( "checked", false );
        $("#nonMerchandisedStores").prop( "checked", false );
	}	
    if($("#nonMerchandisedStores").prop('checked') == true){
        nonMerchandisedStores = 'Yes';
        merchandisedStores = 'No';
        remoteStores = 'No';
        $("#remoteStores").prop( "checked", false );
        $("#merchandisedStores").prop( "checked", false );
    }
//	getSearchParam();
//	alert("load list--- " + encodeURIComponent($("#merchantStore").multipleSelect("getSelects")));
	 if(window.sessionStorage.length > 0 ){
		   $.ajax({
				type : "POST",
				dataType : 'json',
				url : "../AssignStoresServlet",
				headers : {
					"cache-control" : "no-cache"
				},
				async:false,
			//	timeout:60000,
				 data: {
					   "action" : "getStoresList",
					   "merchant" : sessionStorage.getItem("merchantStoreSearch"),
					   "state" : sessionStorage.getItem("stateStoreSearch"),
					   "territory" : sessionStorage.getItem("territoryStoreSearch"),
					   "merchandiser" : sessionStorage.getItem("merchandiserStoreSearch"),
					   "dmStore" : sessionStorage.getItem("dmStoreSearch"),
					   "cityStore" : sessionStorage.getItem("cityStoreSearch"),
					   "territortyStatus" : sessionStorage.getItem("territortyStatusStoreSearch"),
					   "startDate" : sessionStorage.getItem("startCreationStoreSearch"),
					   "endDate" : sessionStorage.getItem("endCreationStoreSearch"),
					   "storeName" : sessionStorage.getItem("storeNameStoreSearch"),
					   "platform" : sessionStorage.getItem("platformStoreSearch"),
					   "model" : sessionStorage.getItem("modelStoreSearch"),
					   "acv" : sessionStorage.getItem("acvStoreSearch"),
					   "spaceDesc" : sessionStorage.getItem("spaceDescStoreSearch"),
					   "customerType" : sessionStorage.getItem("customerTypeStoreSearch"),
					   "endCapSize" : sessionStorage.getItem("endCapSizeStoreSearch"),
					   "endCapDesc" : sessionStorage.getItem("endCapDescStoreSearch"),
					   "storeType" : sessionStorage.getItem("storeTypeStoreSearch"),
					   "storeEnv" : sessionStorage.getItem("storeEnvStoreSearch"),
					   "activeStore":sessionStorage.getItem("activeStore"),
					   "inactiveStore":sessionStorage.getItem("inactiveStore"),
                       "remoteStores":sessionStorage.getItem("remoteStores"),
                       "merchandisedStores":sessionStorage.getItem("merchandisedStores"),
                       "nonMerchandisedStores":sessionStorage.getItem("nonMerchandisedStores"),
					  
					  },
				success : function(data, textStatus) 
				{
					document.getElementById('state').innerHTML = data.uiPropertiesList.uiPropertiesList[0].stateName;
					document.getElementById('stateSearch').innerHTML = data.uiPropertiesList.uiPropertiesList[0].stateName + ":";
					document.getElementById('zip').innerHTML = data.uiPropertiesList.uiPropertiesList[0].zipName;
					format = data.uiPropertiesList.uiPropertiesList[0].zipFormat;
					zipVal= data.uiPropertiesList.uiPropertiesList[0].zipName;
					stateVal = data.uiPropertiesList.uiPropertiesList[0].stateName;
					 $('#storeTable_id').dataTable().fnDestroy();
					 var elm = document.getElementById('tableBody');
					 $(elm).empty();
					 if(data.storeList != null)
					 {
						 loadStoreTable(data.storeList.storeList,'tableBody');
						 
					 }
					 
					 var table = $('#storeTable_id').DataTable({
						    responsive: true,
						    "bFilter": false,
						    "scrollX": true,
						//    "sDom": '<"top"flp>rt<"bottom"i><"clear">',
						    "iDisplayLength":25,
						    "aoColumnDefs": [
						                     { 'bSortable': false, 'aTargets': [ 0 ] }
						                  ],
						    "fnDrawCallback": function () {
						    	$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
						    }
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
					
					 $("#storeTable_id_wrapper").css({"width":"100%","margin":"5px"});
					 $("#storeTable_id_length").css({"width":"50%","margin":"5px"});
					 $("#storeTable_id_info").css({"width":"50%"});
					 $("#storeTable_id_paginate").css({"width":"50%"});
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
					 
					/* $('#storeTable_id').DataTable({
						    responsive: true,
						    "bFilter": false,
						    "sScrollX": "100px",
						    
						//    "sDom": '<"top"flp>rt<"bottom"i><"clear">',
						    "bDestroy": true,
						    "iDisplayLength":25,
						    "aoColumnDefs": [
						                     { 'bSortable': false, 'aTargets': [ 0 ] }
						                  ],
						    "fnDrawCallback": function () {
						    	$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
						    }
					 });
					 
					 $("#table_id_wrapper").css({"width":"100%","margin":"5px"});
					 
					 $( "table.reference th" ).addClass( "tableHeader" );
					 $(".dataTables_scroll").css({"width":"100%"});
					 $(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
					 $("a .current").css({"background-color":"#0770FF"});
					
					// $("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
					 $(".gradeX td").css({"fongt-size":"16px"});*/
					 
					$('#loaderdiv').hide();
				},
				error : function(xhr, textStatus, errorThrown) {
					/*if(textStatus ==="timeout"){
						jAlert("Please refine your search with more filters","Excess response data");
						
					}
					else{*/
					jAlert('Unable to load data', 'Error');
					
				//	}
					$('#loaderdiv').hide();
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
		async:true,
	//	timeout:60000,
		 data: {
			   "action" : "getStoresList",
			   "merchant" : encodeURIComponent($("#merchantStore").multipleSelect("getSelects")),
			   "state" : encodeURIComponent($("#stateStore").multipleSelect("getSelects")),
			   "territory" : encodeURIComponent($("#territoryStore").multipleSelect("getSelects")),
			   "merchandiser" : encodeURIComponent($("#merchandiserStore").multipleSelect("getSelects")),
			   "dmStore" : encodeURIComponent($("#dmStore").multipleSelect("getSelects")),
			   "cityStore" : encodeURIComponent($("#cityStore").multipleSelect("getSelects")),
			   "territortyStatus" : encodeURIComponent($("#territortyStatusStore").multipleSelect("getSelects")),
			   "startDate" : document.getElementById('startCreationStore').value,
			   "endDate" : document.getElementById('endCreationStore').value,
			   "storeName" : encodeURIComponent(document.getElementById('storeNameStore').value),
			   "platform" : encodeURIComponent($("#platformStore").multipleSelect("getSelects")),
			   "model" : encodeURIComponent($("#modelStore").multipleSelect("getSelects")),
			   "acv" : document.getElementById('acvStore').value,
			   "spaceDesc" : encodeURIComponent($("#spaceDescStore").multipleSelect("getSelects")),
			   "customerType" : encodeURIComponent($("#customerTypeStore").multipleSelect("getSelects")),
			   "endCapSize" : encodeURIComponent($("#endCapSizeStore").multipleSelect("getSelects")),
			   "endCapDesc" : encodeURIComponent($("#endCapSizeStore").multipleSelect("getSelects")),
			   "storeType" : encodeURIComponent($("#storeTypeStore").multipleSelect("getSelects")),
			   "storeEnv" : document.getElementById('storeEnvStore').value,
			   "activeStore":activeStore,
			   "inactiveStore":inactiveStore,
			   "remoteStores":remoteStores,
			   "merchandisedStores":merchandisedStores
			  
			  },
		success : function(data, textStatus) 
		{
				
				document.getElementById('state').innerHTML = data.uiPropertiesList.uiPropertiesList[0].stateName;
				document.getElementById('stateSearch').innerHTML = data.uiPropertiesList.uiPropertiesList[0].stateName + ":";
				document.getElementById('zip').innerHTML = data.uiPropertiesList.uiPropertiesList[0].zipName;
				format = data.uiPropertiesList.uiPropertiesList[0].zipFormat;
				zipVal = data.uiPropertiesList.uiPropertiesList[0].zipName;
				stateVal = data.uiPropertiesList.uiPropertiesList[0].stateName;
			 $('#storeTable_id').dataTable().fnDestroy();
			 var elm = document.getElementById('tableBody');
			 $(elm).empty();
			if(data.storeList != null)
			{
				loadStoreTable(data.storeList.storeList,'tableBody');				
			}	
			
			var table = $('#storeTable_id').DataTable({
			    responsive: true,
			    "bFilter": false,
			   // "bRetrieve": true,
			    "scrollX": true,
			//    "sDom": '<"top"flp>rt<"bottom"i><"clear">',
			    "iDisplayLength":25,
			    "aoColumnDefs": [
			                     { 'bSortable': false, 'aTargets': [ 0 ] }
			                  ],
			    "fnDrawCallback": function () {
			    	$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
			    }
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
			
						 
			 $("#table_id_wrapper").css({"width":"100%","margin":"5px"});
			 
			 $( "table.reference th" ).addClass( "tableHeader" );
			 $(".dataTables_scroll").css({"width":"100%"});
			 $(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
			 $("a .current").css({"background-color":"#0770FF"});
			
			// $("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
			 $(".gradeX td").css({"fongt-size":"16px"});
			 
			$('#loaderdiv').hide();
		},
		error : function(xhr, textStatus, errorThrown) {
			if(textStatus ==="timeout"){
				jAlert("Please refine your search with more filters","Excess response data");
				
			}
			else{
			jAlert('Unable to load data', 'Error');
			
			}
			$('#loaderdiv').hide();
		}
	});
	   }
}

function loadStoreTable(storesList,tbody)
{
	$('#loaderdiv').show();
	
	var elm = document.getElementById(tbody);
	$(elm).empty();
	if(storesList != null)
	{
		for(var i = 0; storesList.length && storesList[i]; i++)
		{
			var sName = storesList[i].storeName.replace(/ /g, '::``::');
			var status = storesList[i].status;
			var image = "";
			var active = "";
			if(status == 'InActive')
			{
				image = "../images/home/closed_icon.png";
				active = "../images/home/activate.png";
			}
			else if(status == 'Active')
			{
				image = "../images/home/progress_icon.png";
				active = "../images/home/delete_icon.jpg";
			}
			//$(elm).append("<tr class='odd gradeX ' style='width:100%;height: 30px'><td align='center' ><input type='checkbox' class='checkbox' id="+storesList[i].storeId+":`:"+sName+" onchange='onSelectOrUnselectStore(this)'/></td><td align='center' style='width:80px'><img id='edit_"+storesList[i].storeId+"' alt='Edit' src='../images/projects/edit_icon_new.png' height='' width='' style='cursor:pointer' onclick=\"editStore('"+storesList[i].territoryId+"','"+storesList[i].storeId+"','"+storesList[i].storeName+"','"+storesList[i].city+"','"+storesList[i].zip+"','"+storesList[i].address+"','"+storesList[i].address2+"','"+storesList[i].phone+"','"+storesList[i].stateId+"','"+storesList[i].rating+"','"+storesList[i].storeNumber+"','"+storesList[i].merchantId+"','"+storesList[i].lat+"','"+storesList[i].long+"')\" /><img id='view_"+storesList[i].storeId+"' alt='Edit' src='../images/home/arrow.png' height='' width='20px' style='cursor:pointer;margin-left: 8px;' onclick='storeView("+storesList[i].storeId+")' /><img id='view_"+storesList[i].storeId+"' alt='Edit' src="+active+" height='' width='20px' style='cursor:pointer; margin-left: 4px;' onclick=\"storeDelete('"+storesList[i].storeId+"','"+storesList[i].storeName+"','"+storesList[i].status+"')\" /></td> <td>"+storesList[i].merchant+"</td> <td>"+storesList[i].storeName+"</td> <td >"+storesList[i].address+"</td> <td >"+storesList[i].city+"</td> <td>"+storesList[i].stateAbbr+"</td> <td>"+storesList[i].zip+"</td><td align='left'><img id='status' alt='status' src="+image+" height='14px' width='14px'>"+ " "+storesList[i].status+"</td><td >"+storesList[i].rep+"</td><td >"+storesList[i].dm+"</td><td>"+storesList[i].rm+"</td><td >"+storesList[i].territory+"</td><td >"+storesList[i].territoryStatus+"</td></tr>");
            $(elm).append("<tr class='odd gradeX ' style='width:100%;height: 30px'><td align='center' ><input type='checkbox' class='checkbox' id="+storesList[i].storeId+":`:"+sName+" onchange='onSelectOrUnselectStore(this)'/></td><td align='center' style='width:80px'><img id='edit_"+storesList[i].storeId+"' alt='Edit' src='../images/projects/edit_icon_new.png' height='' width='' style='cursor:pointer' onclick=\"editStore('"+storesList[i].territoryId+"','"+storesList[i].storeId+"','"+storesList[i].storeName+"','"+storesList[i].city+"','"+storesList[i].zip+"','"+storesList[i].address+"','"+storesList[i].address2+"','"+storesList[i].phone+"','"+storesList[i].stateId+"','"+storesList[i].rating+"','"+storesList[i].storeNumber+"','"+storesList[i].merchantId+"','"+storesList[i].lat+"','"+storesList[i].long+"','"+storesList[i].storeType+"')\" /><img id='view_"+storesList[i].storeId+"' alt='Edit' src='../images/home/arrow.png' height='' width='20px' style='cursor:pointer;margin-left: 8px;' onclick='storeView("+storesList[i].storeId+")' /><img id='view_"+storesList[i].storeId+"' alt='Edit' src="+active+" height='' width='20px' style='cursor:pointer; margin-left: 4px;' onclick=\"storeDelete('"+storesList[i].storeId+"','"+storesList[i].storeName+"','"+storesList[i].status+"')\" /></td> <td>"+storesList[i].merchant+"</td> <td>"+storesList[i].storeName+"</td> <td >"+storesList[i].address+"</td> <td >"+storesList[i].city+"</td> <td>"+storesList[i].stateAbbr+"</td> <td>"+storesList[i].zip+"</td><td align='left'><img id='status' alt='status' src="+image+" height='14px' width='14px'>"+ " "+storesList[i].status+"</td><td >"+storesList[i].rep+"</td><td >"+storesList[i].dm+"</td><td>"+storesList[i].rm+"</td><td >"+storesList[i].territory+"</td><td >"+storesList[i].territoryStatus+"</td></tr>");

		}
	}
	$('#loaderdiv').hide();	
}

function editStore(territory,checkID,name,city,zip,address,address2,phone,stateName,rating,storeNumber,merchantAssociation,lat,long,storeType)
{
	$('#loaderdiv').show();
	$("#data").empty();
	$("#data").load("create_store.html",function()
	{
		loadEditStoreSearchTypes(merchantAssociation,stateName,territory,storeType);	
		document.getElementById('createStore').innerHTML = "Edit Store";
		document.getElementById('createStoreSubHeading').innerHTML = "Edit Store Info";
		showDBAndPageTitleOnTopOfReports("Stores","Edit Store","showStoreList()");
		document.getElementById('storeName').value = name;
		document.getElementById('city').value = city;
		document.getElementById('latitude').value = lat;
		document.getElementById('longitude').value = long;
		document.getElementById('zipCode').value = zip;
		
		if(format == "Text")
		{
			document.getElementById('position').style.display = "none";
		}
		if(phone != null && phone != undefined)
		{
			phone =phone.replace("-", ""); 
			phone =phone.replace("-", "");
		}
		document.getElementById('phone').value = phone;
		$('.phone').mask('(000)-000-0000');
		document.getElementById('address').value = address; 
		document.getElementById('address2').value = address2;
		//alert(stateName);
		document.getElementById('storeNumber').value = storeNumber;
		document.getElementById('storeRating').value = rating;
		document.getElementById('zipLabel').innerHTML = "<label class=\"nonmandatory\" >*</label> "+ zipVal+":";
		document.getElementById('stateLabel').innerHTML = "<label class=\"mandatory\" >*</label> " +stateVal+":";
		interactiveDrop(checkID);
//		alert(document.getElementById('merchantAssociation').id);
		
		
	 });
		
	
			
	
	$('#loaderdiv').hide();
	

	setAction(checkID);
}

function moveStorePopup()
{
	var storeIdList = [];
	var storeNameList = [];
	var j = 0;	
	var oTable = $('#storeTable_id').dataTable();
	var checkedVals = $('input:checked', oTable.fnGetNodes()).map(function() {
		    return this.id;
		}).get();
	//alert("checkedVals:"+ checkedVals);
		var checkedValsString = checkedVals.join(",");
	//alert("checkedValsString:"+ checkedValsString);
		var checkedValsSplit = checkedValsString.split(",");
		for(var i in checkedValsSplit){
			var checkedValsSplit2 = checkedValsSplit[i].split(":`:");
			storeIdList[j] = checkedValsSplit2[0];
			var stName = checkedValsSplit2[1].replace(/::``::/g, " ");
			storeNameList[j] = stName;
			//alert("storeNameList[j]-after-" + storeNameList[j] + "::"+stName);
			j++;
		}
		
		var storeListName = storeNameList.join(",");

	 $( "#dialog" ).dialog({
		 resizable: false,
		 height:400,
		 width:560,
		 modal: true,
		 open: function(event, ui) { $(".ui-dialog-titlebar-close").hide();
		 	$(document.getElementById('repDropDown')).multipleSelect('uncheckAll');
		 	$(document.getElementById('terDropDown')).multipleSelect('uncheckAll');
		 	document.getElementById('movenames').innerHTML = storeListName;
		 	},
		 buttons: [
		           {
		               text: "Close",
		               "class": 'btn',
		               "style": 'background-color:#FFFFFF;height:35px;color:#000000;font-family: helvetica;font-weight: bold;text-decoration:underline;border:0px;outline: 0px;',
		               click: function() {
		            	   $( this ).dialog('destroy');
		               }
		           }
		       ]
		 });
}





function viewStore(storeID){
storeView();
}

function movingStores(){
	//alert("In Move Store" + action);
	var storeIdList = [];
	var storeNameList = [];
	var j = 0;
	$('#loaderdiv').show();
	var oTable = $('#storeTable_id').dataTable();
	var checkedVals = $('input:checked', oTable.fnGetNodes()).map(function() {
    return this.id;
	}).get();
	var checkedValsString = checkedVals.join(",");
	var checkedValsSplit = checkedValsString.split(",");
	for(var i in checkedValsSplit){
		var checkedValsSplit2 = checkedValsSplit[i].split(":`:");
		storeIdList[j] = checkedValsSplit2[0];
		storeNameList[j] = checkedValsSplit2[1];
		j++;
	}
	var storeListId = storeIdList.join(",");
	var storeListName = storeNameList.join(",");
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
		url : "../CreateStoreServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "move",
			   "territory" : encodeURIComponent($("#terDropDownStoreMove").multipleSelect("getSelects")),
			   "stores" : encodeURIComponent(storeListId)
			     },
		success : function(data, textStatus) 
		{
			/*if(data == "0"){
			jAlert("Moving for Stores with territories as Open and Non-Merch  is not Permitted","Warning");
			}*/
			showStoreList();
			$( '#dialog' ).dialog('destroy');
			$('#loaderdiv').hide();
		//	moveStore();
		},
		error : function(xhr, textStatus, errorThrown) {

			jAlert('Unable to load data', 'Error');
			$('#loaderdiv').hide();
			
		}
	});
}

}




function exportStoreProject(){
	
	var storeIdList = [];
	var storeNameList = [];
	var j = 0;
	$('#loaderdiv').show();
	var oTable = $('#storeTable_id').dataTable();
	var checkedVals = $('input:checked', oTable.fnGetNodes()).map(function() {
    return this.id;
	}).get();
	var checkedValsString = checkedVals.join(",");
	var checkedValsSplit = checkedValsString.split(",");
	for(var i in checkedValsSplit){
		var checkedValsSplit2 = checkedValsSplit[i].split(":`:");
		storeIdList[j] = checkedValsSplit2[0];
		storeNameList[j] = checkedValsSplit2[1];
		j++;
	}
	var storeListId = storeIdList.join(",");
	if(checkedVals == '')
	 {
	 	//jAlert('	Please select a store');
		 jAlert('Please select a store', 'Error');
	 	//return;
	 }
	 else{
	window.open("../StoreProjectExportServlet?projectId="+storeListId,"_blank");
	 }
	$('#loaderdiv').hide();
}



function loadDropDownStoreListPlatform(dropDownType,listValues)
{
	var elm = document.getElementById(dropDownType);
	$(elm).empty();
	var selectOption = document.createElement("OPTION");
	selectOption.setAttribute("value", "");
	selectOption.innerHTML = "All";
			
	if(listValues){
		for(var i=0;i<listValues.length;i++){
			var option = document.createElement("OPTION");
			
			option.setAttribute("value", listValues[i].id);
			option.innerHTML = listValues[i].value;
			elm.appendChild(option);
		}
	}
	
	var placeholder = "SELECT";
	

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
function loadDropDownStoreListTer(dropDownType,listValues)
{
	var elm = document.getElementById(dropDownType);
	$(elm).empty();
	var selectOption = document.createElement("OPTION");
	selectOption.setAttribute("value", "");
	selectOption.innerHTML = "All";
			
	if(listValues){
		for(var i=0;i<listValues.length;i++){
			var option = document.createElement("OPTION");
			
			option.setAttribute("value", listValues[i].id);
			option.innerHTML = listValues[i].value;
			elm.appendChild(option);
		}
	}
	
	var placeholder = "SELECT";
	
	if(dropDownType == 'terDropDownStoreMove')
	{
		placeholder =  'Territory : Rep';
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

function loadDropDownListStoresSearch(dropDownType,listValues,placeHolder)
{
	var elm = document.getElementById(dropDownType);
	$(elm).empty();
	var selectOption = document.createElement("OPTION");
	selectOption.setAttribute("value", "");
	selectOption.innerHTML = "All";
			
	if(listValues){
		for(var i=0;i<listValues.length;i++){
			var option = document.createElement("OPTION");
			
			option.setAttribute("value", listValues[i].value);
			option.innerHTML = listValues[i].value;
			elm.appendChild(option);
		}
	}
	var placeholder = "Select";
	if(dropDownType == "merchantStore"){
		placeholder = "Merchant";
	}else if(dropDownType == "merchandiserStore"){
		placeholder = "Merchandiser";
	}else if(dropDownType == "stateStore"){
		placeholder = "State";
	}else if(dropDownType == "territoryStore"){
		placeholder = "Territory";
	}else if(dropDownType == "territortyStatusStore"){
		placeholder = "Territory Status";
	}else if(dropDownType == "platformStore"){
		placeholder = "Platform";
	}else if(dropDownType == "modelStore"){
		placeholder = "Model";
	}else if(dropDownType == "spaceDescStore"){
		placeholder = "Space Desc";
	}else if(dropDownType == "customerTypeStore"){
		placeholder = "Customer Type";
	}else if(dropDownType == "endCapSizeStore"){
		placeholder = "End Cap Size";
	}else if(dropDownType == "endCapDescStore"){
		placeholder = "End Cap Desc";
	}else if(dropDownType == "storeTypeStore"){
		placeholder = "Store Profile Trait";
	}else if(dropDownType == "dmStore"){
		placeholder = "DM";
	}else if(dropDownType == "cityStore"){
		placeholder = "City";
	} 
	
	$(document.getElementById(dropDownType)).multipleSelect({
        filter: true,
        selectAll: true,
        allSelected: false,
  //      single: true,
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
	if(window.sessionStorage.length > 0  ){
		var a = [];
		if(sessionStorage.getItem(dropDownType+"Search") != null){
		a = sessionStorage.getItem(dropDownType+"Search").split(","); // Delimiter is a string
		}
		$(document.getElementById(dropDownType)).multipleSelect('setSelects',a);
		//document.getElementById('storeNameStore').value = sessionStorage.getItem("storeNameStoreSearch");
		if(sessionStorage.getItem("activeStore") != null){
			if(sessionStorage.getItem("activeStore") == "Yes"){
				$( "#activeStore" ).prop( "checked", true );
			}
			else if(sessionStorage.getItem("activeStore") == "No"){
				$( "#activeStore" ).prop( "checked", false );
			}
		}if(sessionStorage.getItem("inactiveStore") != null){
			if(sessionStorage.getItem("inactiveStore") == "Yes"){
			$( "#inactiveStore" ).prop( "checked", true );
		}else if(sessionStorage.getItem("inactiveStore") == "No"){
			$( "#inactiveStore" ).prop( "checked", false );
		}}
		if(sessionStorage.getItem("remoteStores") != null){
			if(sessionStorage.getItem("remoteStores") == "Yes"){
			$( "#remoteStores" ).prop( "checked", true );
		}else if(sessionStorage.getItem("remoteStores") == "No"){
			$( "#remoteStores" ).prop( "checked", false );
		}}
		if(sessionStorage.getItem("merchandisedStores") != null){
			if(sessionStorage.getItem("merchandisedStores") == "Yes"){
			$( "#merchandisedStores" ).prop( "checked", true );
		}else if(sessionStorage.getItem("merchandisedStores") == "No"){
			$( "#merchandisedStores" ).prop( "checked", false );
		}}
		if(sessionStorage.getItem("allStores") != null){
			if(sessionStorage.getItem("allStores") == "Yes"){
			$( "#allStores" ).prop( "checked", true );
		}else if(sessionStorage.getItem("merchandisedStores") == "No"){
			$( "#allStores" ).prop( "checked", false );
		}}
		
	}else{
	$(document.getElementById(dropDownType)).multipleSelect('uncheckAll');
	}
	$(".ms-search").css("width","100%"); 
	
}
$( window ).resize(function() {
	
});

function onStoreListSearch(){
	if((document.getElementById('storeEnvStore').value == "")
			&&(document.getElementById('merchantStore').value == "")
			&&(document.getElementById('stateStore').value == "")
			&&(document.getElementById('territoryStore').value == "")
			&&(document.getElementById('merchandiserStore').value == "")
			&&(document.getElementById('territortyStatusStore').value == "")
			&&(document.getElementById('platformStore').value == "")
			&&(document.getElementById('modelStore').value == "")
			&&(document.getElementById('spaceDescStore').value == "")
			&&(document.getElementById('customerTypeStore').value == "")
			&&(document.getElementById('endCapSizeStore').value == "")
			&&(document.getElementById('endCapDescStore').value == "")
			&&(document.getElementById('storeTypeStore').value == "")
			&&(document.getElementById('dmStore').value == "")
			&&(document.getElementById('storeNameStore').value == "")
			&&(document.getElementById('startCreationStore').value == "")
			&&(document.getElementById('endCreationStore').value == "")
			&&(document.getElementById('acvStore').value == "")
			&&(document.getElementById('storeEnvStore').value == "")
			&&(document.getElementById('cityStore').value == "")
			&&((document.getElementById('remoteStores').value == "")
		            ||(document.getElementById('merchandisedStores').value == "")
		            || (document.getElementById('nonMerchandisedStores').value == "")))

		
		jAlert("Please select atleast one search criteria","Warning");
	else {
		//alert("bachi... before search hit.....");
		setSearchParam();
		loadStoresList();
		$('.content').hide();
		$('.content2').hide();
	}
}

function onClearSearchStores()
{
	sessionStorage.setItem("storeEnvStoreSearch", "");
	sessionStorage.setItem("merchantStoreSearch", []);
	sessionStorage.setItem("stateStoreSearch", []);
	sessionStorage.setItem("territoryStoreSearch", []);
	sessionStorage.setItem("merchandiserStoreSearch", []);
	sessionStorage.setItem("territortyStatusStoreSearch", []);
	sessionStorage.setItem("platformStoreSearch", []);
	sessionStorage.setItem("modelStoreSearch", []);
	sessionStorage.setItem("spaceDescStoreSearch", []);
	sessionStorage.setItem("customerTypeStoreSearch", []);
	sessionStorage.setItem("endCapSizeStoreSearch",  []);
	sessionStorage.setItem("endCapDescStoreSearch", []);
	sessionStorage.setItem("storeTypeStoreSearch", []);
	sessionStorage.setItem("dmStoreSearch", []);
	sessionStorage.setItem("storeNameStoreSearch", "");
	sessionStorage.setItem("startCreationStoreSearch", "");
	sessionStorage.setItem("endCreationStoreSearch", "");
	sessionStorage.setItem("acvStoreSearch", "");
	sessionStorage.setItem("storeEnvStoreSearch", "");
	sessionStorage.setItem("cityStoreSearch", []);
	sessionStorage.setItem("activeStore", "Yes");
	sessionStorage.setItem("inactiveStore", "No");
	sessionStorage.setItem("remoteStores", "No");
	sessionStorage.setItem("merchandisedStores", "No");
	sessionStorage.setItem("allStores", "Yes");
	
	
	$(document.getElementById('merchantStore')).multipleSelect('uncheckAll');
	$(document.getElementById('stateStore')).multipleSelect('uncheckAll');
	$(document.getElementById('territoryStore')).multipleSelect('uncheckAll');
	$(document.getElementById('merchandiserStore')).multipleSelect('uncheckAll');
	$(document.getElementById('territortyStatusStore')).multipleSelect('uncheckAll');
	$(document.getElementById('platformStore')).multipleSelect('uncheckAll');
	$(document.getElementById('modelStore')).multipleSelect('uncheckAll');
	$(document.getElementById('spaceDescStore')).multipleSelect('uncheckAll');
	$(document.getElementById('customerTypeStore')).multipleSelect('uncheckAll');
	$(document.getElementById('endCapSizeStore')).multipleSelect('uncheckAll');
	$(document.getElementById('endCapDescStore')).multipleSelect('uncheckAll');
	$(document.getElementById('storeTypeStore')).multipleSelect('uncheckAll');
	$(document.getElementById('dmStore')).multipleSelect('uncheckAll');
	$(document.getElementById('cityStore')).multipleSelect('uncheckAll');
	
	
	document.getElementById('storeNameStore').value = "";
	document.getElementById('startCreationStore').value = "";
	document.getElementById('endCreationStore').value="";
	document.getElementById('acvStore').value="";
	document.getElementById('storeEnvStore').value="";

	setSearchParam();
	showStoreList();
}

 

/*function moveStore(dropdown){
	//document.getElementById(dropdown).multiselect("disable");
	alert("dropdown---- " + dropdown)	;
}*/


function handleSelectAllInStoreList(ele)
{
	 //$("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
	 var oTable = $('#storeTable_id').dataTable();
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

function onSelectOrUnselectStore(ele)
{
	 //$("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
	if ($(ele).is(":checked"))
	{
		
		$(document.getElementById(ele.id)). attr("checked", "checked");
		//ele.setAttribute("checked","");
		flag = 1;
	}else
	{
		$(document.getElementById(ele.id)). prop("checked",false);
		$("#selectAll").prop("checked", false);
	}
}

function storeDelete(delStoreId,storeName,status){
	var message = "";
	var confirm = "";
	if(status == "InActive" ){
		message = "Are you sure you want to activate ";
		confirm = "Confirm Store Activation";
	}
	if(status == "Active" ){
		message = "Are you sure you want to inactivate ";
		confirm = "Confirm Store Closure";
	}
	$('#loaderdiv').show();
//	alert("delStoreId---- " + delStoreId)
	jConfirm(message +storeName +' ?', confirm, function(r) {
	  //  jAlert('Confirmed: ' + r, 'Confirmation Results');
	if(r == true){
		$.ajax({
			type : "POST",
			dataType : 'json',
			async : true,
			url : "../CreateStoreServlet",
			headers : {
				"cache-control" : "no-cache"
			},
			 data: {
				   "action" : "deleteStore",
				   "status" : status,
				   "delstoreId" : delStoreId
			     },
			success : function(data, textStatus) 
			{
				
				$('#loaderdiv').hide();
				showStoreList();
				
			//	alert('Store ' +storeName+' Closed','Success');
				
			
			},
			error : function(xhr, textStatus, errorThrown) {

				jAlert('Unable to load data', 'Error');
				$('#loaderdiv').hide();
				
			}
		});
	}
	$('#loaderdiv').hide();
	});
	
}

function populateModelList(){
	//var x = document.getElementById("platformStore").value;
	var x =  encodeURIComponent($("#platformStore").multipleSelect("getSelects"));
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
    			loadDropDownListStoresSearch('modelStore',data.platformModelList.platformModelList);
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
    	
		$('#loaderdiv').show();
		$.ajax({
			type : "POST",
			dataType : 'json',
			url : "../AssignStoresServlet",
			async:false,
			headers : {
				"cache-control" : "no-cache"
			},
			 data: {
				   "action" : "getSearchDropDowns"
				  },
			success : function(data, textStatus) 
			{
				
				loadDropDownListStoresSearch('modelStore',data.modelList.modelList);
				
				$('#loaderdiv').hide();
				
			},
			error : function(xhr, textStatus, errorThrown) {
				jAlert('Unable to load data', 'Error');
				$('#loaderdiv').hide();
				
			}
		});
	}
}

function populateTerritoryList(){
	//var x = document.getElementById("platformStore").value;
	var x =  encodeURIComponent($("#stateStore").multipleSelect("getSelects"));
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
    			loadDropDownListStoresSearch('territoryStore',data.stateTerrList.stateTerrList);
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
    	
    		$('#loaderdiv').show();
    		$.ajax({
    			type : "POST",
    			dataType : 'json',
    			url : "../AssignStoresServlet",
    			async:false,
    			headers : {
    				"cache-control" : "no-cache"
    			},
    			 data: {
    				   "action" : "getSearchDropDowns"
    				  },
    			success : function(data, textStatus) 
    			{
    				
    				loadDropDownListStoresSearch('territoryStore',data.territoryList.territoryList);
    				
    				$('#loaderdiv').hide();
    				
    			},
    			error : function(xhr, textStatus, errorThrown) {
    				jAlert('Unable to load data', 'Error');
    				$('#loaderdiv').hide();
    				
    			}
    		});
    	}
    
}




