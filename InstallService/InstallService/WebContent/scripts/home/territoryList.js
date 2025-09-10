var terrirtoryList;

function terrirtoryListLoad()
{
	showDBAndPageTitleOnTopOfReports("Territory List","","terrirtoryListLoad()");
	//$('#loaderdiv').show();
	//document.getElementById('data').innerHTML = "IN projectList";
	$("#data").empty();
	
	$("#data").load("territoriesList.html",function(){
		

		$('.content').hide();

		$('#table_id').dataTable().fnDestroy();
		$(document.getElementById('territoryStatus')).multipleSelect({
	        filter: false,
	        selectAll: false,
	        allSelected: false,
	        maxHeight: 63,
	        single: true,
	        placeholder:  'Territory Status',
	        position: {
	            my: 'center',
	            at: 'center'
	         }
	    });
		if(window.sessionStorage.length > 0){
			document.getElementById('territoryName').value = sessionStorage.getItem('territoryNameSearch');
			document.getElementById('districtName').value = sessionStorage.getItem('districtNameSearch');
			document.getElementById('storeName').value = sessionStorage.getItem('storeNameSearch');
			$("#territoryStatus").multipleSelect("setSelects",[sessionStorage.getItem('territoryStatusSearch')]);
			
		}else{
		$(document.getElementById('territoryStatus')).multipleSelect('uncheckAll');
		}
		$(".ms-search").css("width","100%"); 
		
		loadTerritories();
		// $("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
		//$('#loaderdiv').hide();
	});
	
}

function setSearchParamTerritory(){
//	alert("setSearchParam: " + $("#stateStore").multipleSelect("getSelects"));
	sessionStorage.setItem("territoryNameSearch", document.getElementById('territoryName').value);
	sessionStorage.setItem("districtNameSearch", document.getElementById('districtName').value);
	sessionStorage.setItem("storeNameSearch", document.getElementById('storeName').value);
	sessionStorage.setItem("territoryStatusSearch",document.getElementById('territoryStatus').value);
//	alert("sessionStorage.getItem: " + sessionStorage.getItem('stateStoreSearch'));
	}


function loadTerritories()
{
	//alert("set: " + $("#territoryStatus").multipleSelect("getSelects"));
	$('#loaderdiv').show();
	
	var territoryName  = document.getElementById('territoryName').value;
	var districtName  = document.getElementById('districtName').value;
	var storeName  = document.getElementById('storeName').value;
	var type = document.getElementById('territoryStatus').value;
	
	if(window.sessionStorage.length > 0 ){
		/*alert("sessionStorage.getItem: " + sessionStorage.getItem('territoryStatusSearch'));
		alert("sessionStorage.getItem: " + sessionStorage.getItem('territoryNameSearch'));
		alert("sessionStorage.getItem: " + sessionStorage.getItem('districtNameSearch'));*/
	$.ajax({
		type : "POST",
		dataType : 'json',
		async : true,
		url : "../TerritoryServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "territoryName" : sessionStorage.getItem('territoryNameSearch'),
			   "districtName" : sessionStorage.getItem('districtNameSearch'),
			   "storeName" : sessionStorage.getItem('storeNameSearch'),
			   "type" : sessionStorage.getItem('territoryStatusSearch'),
			   "action":"getTerritories"
			  },
		success : function(data, textStatus) 
		{
			
			
			 $('#table_id').dataTable().fnDestroy();
			 var elm = document.getElementById('tableBody');
			 $(elm).empty();
			if(data.territoryList != null)
			{
				territoryList = data.territoryList.territoryList;
				loadTerritoryList(territoryList,'tableBody');
			}else
			{
				 $('#loaderdiv').hide();
			}
			
			if(data.districtManagerList != null)
			{
				loadDistrticsDropDownListInMove('districts',data.districtManagerList.districtManagerList);
			}
			
			
			
			
			 $('#table_id').DataTable({
				    "bFilter": false,
				    "bSort": true,
				    "iDisplayLength":25,
				    "order": [[3, "desc" ]],
				    "fnDrawCallback": function () {
				    	$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
				    }
			 });
		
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
		async : true,
		url : "../TerritoryServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "territoryName" : territoryName,
			   "districtName" : districtName,
			   "storeName" : storeName,
			   "type" : type,
			   "action":"getTerritories"
			  },
		success : function(data, textStatus) 
		{
			
			
			 $('#table_id').dataTable().fnDestroy();
			 var elm = document.getElementById('tableBody');
			 $(elm).empty();
			if(data.territoryList != null)
			{
				territoryList = data.territoryList.territoryList;
				loadTerritoryList(territoryList,'tableBody');
			}else
			{
				 $('#loaderdiv').hide();
			}
			
			if(data.districtManagerList != null)
			{
				loadDistrticsDropDownListInMove('districts',data.districtManagerList.districtManagerList);
			}
			
			
			
			
			 $('#table_id').DataTable({
				    "bFilter": false,
				    "bSort": true,
				    "iDisplayLength":25,
				    "order": [[3, "desc" ]],
				    "fnDrawCallback": function () {
				    	$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
				    }
			 });
		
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



function loadTerritoryList(territoryList,tbody)
{
	var elm = document.getElementById(tbody);
	$(elm).empty();
	if(territoryList != null)
	{
		for(var i = 0; territoryList.length && territoryList[i]; i++)
		{
			//$(elm).append("<tr class='odd gradeX tblTr' style='width:100%'><td align='center'><img id='move_"+territoryList[i].id+"' alt='Move Territory' src='../images/home/move_icon.png' height='20px' width='20px' style='cursor:pointer;'><img id='edit_"+territoryList[i].id+"' alt='Edit' src='../images/home/edit_icon.png' height='20px' width='20px' style='margin-left:10px;margin-right:10px;cursor:pointer' /><img id='view_"+territoryList[i].id+"' alt='View Project' src='../images/home/arrow.png' height='20px' width='20px' style='cursor:pointer'><img id='delete_"+territoryList[i].id+"' alt='Delete Territory' src='../images/home/delete_icon.jpg' height='20px' width='20px' style='cursor:pointer'></td><td class='tblTd'>"+territoryList[i].district+"</td> <td class='tblTd' id='"+territoryList[i].id+"'>"+territoryList[i].name+"</td><td class='tblTd' align='left'>"+territoryList[i].rep+"</td><td class='tblTd' align='right'>"+territoryList[i].storesCount+"</td>  </tr>");
            $(elm).append("<tr class='odd gradeX tblTr' style='width:100%'><td align='center'><img id='move_"+territoryList[i].id+"' alt='Move Territory' src='../images/home/move_icon.png' height='20px' width='20px' style='cursor:pointer;'><img id='edit_"+territoryList[i].id+"' alt='Edit' src='../images/home/edit_icon.png' height='20px' width='20px' style='margin-left:10px;margin-right:10px;cursor:pointer' /><img id='view_"+territoryList[i].id+"' alt='View Project' src='../images/home/arrow.png' height='20px' width='20px' style='cursor:pointer'><img id='delete_"+territoryList[i].id+"' alt='Delete Territory' src='../images/home/delete_icon.jpg' height='20px' width='20px' style='cursor:pointer'></td><td class='tblTd'>"+territoryList[i].district+"</td> <td class='tblTd' id='"+territoryList[i].id+"'>"+territoryList[i].name+"</td><td class='tblTd' align='left'>"+territoryList[i].rep+"</td><td class='tblTd' align='right'>"+territoryList[i].noOfMerchstores+"</td> <td class='tblTd' align='right'>"+territoryList[i].noOfRemotestores+"</td>  </tr>");

			
			$('#edit_'+territoryList[i].id).bind('click', {id:territoryList[i].id}, 
					function(event){
						//alert(event.data.projectId);
						territoryId = event.data.id;
						action="edit";
						viewFromTerritoryList = false;
						loadCreateTerritory();
						//projectCreate();
						
					}
			);
			$('#view_'+territoryList[i].id).bind('click', {id : territoryList[i].id}, 
					function(event){
						//alert(event.data.projectId);
						
						territoryId = event.data.id;
						viewFromTerritoryList = true;
						loadViewTerritory();
						//publishProject();
						
					}
			);
			$('#move_'+territoryList[i].id).bind('click', {id : territoryList[i].id,district:territoryList[i].district,name:territoryList[i].name}, 
					function(event){
						//alert(event.data.projectId);
						var currentDistrict=event.data.district;
						territoryId = event.data.id;
						name = event.data.name;
						action="move";
						moveTerritory(currentDistrict,territoryId,name);
						
					}
			);
			$('#delete_'+territoryList[i].id).bind('click', {id : territoryList[i].id, district:territoryList[i].district, sCount:territoryList[i].storesCount, territoryName:territoryList[i].name}, 
					function(event){
						
					if(event.data.sCount > 0)
					{
						jAlert('Cannot delete a territory which has stores assigned', 'Warning');
					}else {
						territoryId = event.data.id;
						action="delete";
						territoryName = event.data.territoryName;
						$('#loaderdiv').show();
						jConfirm('Are you sure you want to inactivate ' +territoryName +' ?', 'Confirm Closure', function(r) {
							  if(r == true){
						deleteTerritory(territoryId);

							  }
							  $('#loaderdiv').hide();
						});

					}	

						

					}

				

			);
			
			
			
		}
	}
	
}
 

function clearSearchTerritories()
{
	document.getElementById('territoryName').value = "";
	document.getElementById('districtName').value ="";
	document.getElementById('storeName').value="";
	document.getElementById('territoryStatus').value="";
	$(document.getElementById('territoryStatus')).multipleSelect('uncheckAll');
	setSearchParamTerritory();
	loadTerritories();
}

function deleteTerritory(territoryId)
{
	$('#loaderdiv').show();
	$.ajax({
		type : "POST",
		dataType : 'json',
		async : true,
		url : "../TerritoryServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "territoryId" : territoryId,
			   "action":"delete"
			  },
		success : function(data, textStatus) 
		{
			
			
			 $('#table_id').dataTable().fnDestroy();
			 var elm = document.getElementById('tableBody');
			 $(elm).empty();
			if(data.territoryList != null)
			{
				territoryList = data.territoryList.territoryList;
				loadTerritoryList(territoryList,'tableBody');
			}else
			{
				 $('#loaderdiv').hide();
			}
			
			if(data.districtManagerList != null)
			{
				loadDistrticsDropDownListInMove('districts',data.districtManagerList.districtManagerList);
			}
			
			
			
			
			 $('#table_id').DataTable({
				    "bFilter": false,
				    "bSort": true,
				    "iDisplayLength":25,
				    "order": [[3, "desc" ]],
				    "fnDrawCallback": function () {
				    	$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
				    }
			 });
		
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

function moveTerritory(currentDistrict,territoryId,territoryName)
{

	
	 document.getElementById('currentDistrict').innerHTML = currentDistrict;
	 document.getElementById('terrName').innerHTML = territoryName;
	 
	 $( "#territoryDialog" ).dialog({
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
		            	 //  $(document.getElementById('districts')).multipleSelect('uncheckAll');
		            	   $( this ).dialog( "close" );
		               }
		           },
		           {
		               text: "Save",
		               "class": 'btn',
		               "style": 'background-color:#0770FF;height:35px;color:#FFFFFF;font-family: helvetica;font-weight: bold;',
		               click: function() {
		            	  saveMoveTerritory(territoryId);
		            	  $( this ).dialog( "close" );
		               }
		           }
		       ]
		 });
}


function saveMoveTerritory(territoryId)
{
	$('#loaderdiv').show();
	var newDistrictId = document.getElementById('districts').value;
	if(newDistrictId != '' && newDistrictId != 'null')
	{
		$.ajax({
			type : "POST",
			dataType : 'json',
			async : true,
			url : "../TerritoryServlet",
			headers : {
				"cache-control" : "no-cache"
			},
			 data: {
				   "newDistrictId" : newDistrictId,
				   "territoryId" : territoryId,
				   "action":"move"
				  },
			success : function(data, textStatus) 
			{
				//alert(document.getElementById('districts').innerHTML);
				document.getElementById(territoryId).innerHTML =  $("#districts").multipleSelect("getSelects", "text");
				loadTerritories();
			//	terrirtoryListLoad();
				$('#loaderdiv').hide();
			},
			error : function(xhr, textStatus, errorThrown) {
				//save = "false";
				//errorMessage = "<table style='width:100%; height:100%;background-color:#fff; border-radius:15px;'><tr><td styel='width:100%; height:100%;' align='center' valign='center'><span style='color:red'>Sorry, Requested action cannot be performed.</span></td></tr></table>";
				jAlert('Unable to move territory', 'Error');
				$('#loaderdiv').hide();
				//document.getElementById('data').innerHTML = errorMessage;
				//displayMsg();
			}
		});
			
	}else
	{
		jAlert('Please select a district','Warning');
		$('#loaderdiv').hide();
	}
	//setTimeout(terrirtoryListLoad, 3000);
	//setTimeout(function() { terrirtoryListLoad(); }, 5000);
	// terrirtoryListLoad();
	
}


function loadDistrticsDropDownListInMove(dropDownType,listValues)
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
			option.innerHTML = listValues[i].name;
			elm.appendChild(option);
		}
	}
	
	$(document.getElementById(dropDownType)).multipleSelect({
        filter: true,
        selectAll: false,
        allSelected: false,
        maxHeight: 250,
        single: true,
        placeholder:  'Select ',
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

function loadCountryDropDownList(dropDownType,listValues){
	
var elm = document.getElementById(dropDownType);
$(elm).empty();
var selectOption = document.createElement("OPTION");
selectOption.setAttribute("value", "");
selectOption.innerHTML = "All";
if(listValues){
	for(var i=0;i<listValues.length;i++){
		var option = document.createElement("OPTION");
		
		option.setAttribute("value", listValues[i].name);
		option.innerHTML = listValues[i].name;
		elm.appendChild(option);
	}
}

$(document.getElementById(dropDownType)).multipleSelect({
    filter: true,
    selectAll: false,
    allSelected: false,
    maxHeight: 250,
    single: true,
    placeholder:  'Select ',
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


function onTerritorySearch(){
	setSearchParamTerritory();
	loadTerritories();
}
