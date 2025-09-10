function loadViewTerritory()
{
	
	//$('#loaderdiv').show();
	//document.getElementById('data').innerHTML = "IN projectList";
	$("#data").empty();
	
	$("#data").load("view_territory.html",function(){
		
		//loadDropListInCreateTerritory();
	//	$('#data').css({'height': $('#dbListLeft').height()+ 'px'});
		showDBAndPageTitleOnTopOfReports("Territory List","View territory","terrirtoryListLoad()");
		prepoulateTerritoryInfo(territoryId);
	});
}


function prepoulateTerritoryInfo(territoryId)
{

	$('#loaderdiv').show();

	$.ajax({
		type : "POST",
		dataType : 'json',
		async : false,
		url : "../TerritoryServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "getTerritoryInfo",
			   "tid" : territoryId
			  },
		success : function(data, textStatus) 
		{
			document.getElementById('code').innerHTML = data.territoryInfo.territoryInfoStr[0].code;
			document.getElementById('name').innerHTML = data.territoryInfo.territoryInfoStr[0].name;
			
			if(data.territoryInfo.territoryInfoStr[0].districtId != "")
			{
				document.getElementById('district').innerHTML = data.territoryInfo.territoryInfoStr[0].districtManager;
			}
			loadStoresInTerritory(data.territoryInfo.territoryInfoStr[0].id);
			//$('#loaderdiv').hide();
		},
		error : function(xhr, textStatus, errorThrown) 
		{
			jAlert('Unable to save territory', 'Error');
			$('#loaderdiv').hide();
		}
	});

}


function loadStoresInTerritory(territoryId)
{

	$('#loaderdiv').show();
	
    $.ajax({
		type : "POST",
		dataType : 'json',
		url : "../TerritoryServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "getStoreList",
			   "territory" : territoryId
			  },
		success : function(data, textStatus) 
		{

			 $('#table_id').dataTable().fnDestroy();
			 var elm = document.getElementById('tableBody');
			 $(elm).empty();
			 if(data.storeList != null)
			 {
				 loadStoresTableinTerritory(data.storeList.storeList,'tableBody');
			 }
			 
			 $('#table_id').DataTable({
				    responsive: true,
				    "bFilter": false,
				    "scrollX": true,
				    "iDisplayLength":25,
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



function loadStoresTableinTerritory(storesList,tbody)
{
	var elm = document.getElementById(tbody);
	$(elm).empty();
	if(storesList != null)
	{
		for(var i = 0; storesList.length && storesList[i]; i++)
		{
			$(elm).append("<tr class='odd gradeX tblTr' style='width:100%'><td class='tblTd'>"+storesList[i].storeName+"</td> <td class='tblTd'>"+storesList[i].address+"</td> <td class='tblTd'>"+storesList[i].city+"</td> <td class='tblTd'>"+storesList[i].stateAbbr+"</td> <td class='tblTd' align='right'>"+storesList[i].zip+"</td> <td class='tblTd'>"+storesList[i].phone+"</td> <td class='tblTd'>"+storesList[i].rep+"</td></tr>");
		}
	}
}

function downloadTerritoryStores()
{
	window.open("../TerritoryServlet?action=downloadStoreList&territory="+territoryId,"_blank");
}

 