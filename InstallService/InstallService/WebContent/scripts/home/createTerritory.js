function loadCreateTerritory()
{
	
	//$('#loaderdiv').show();
	//document.getElementById('data').innerHTML = "IN projectList";
	$("#data").empty();
	
	$("#data").load("create_territory.html",function(){
		
		
		$('#data').css({'height': $('#dbListLeft').height()+ 'px'});
		if(action == 'edit')
		{
			loadDropListInCreateTerritory();
			showDBAndPageTitleOnTopOfReports("Territory List","Edit territory","terrirtoryListLoad()");
			prepoulateInfo(territoryId);
			
		}else
		{
			territoryId = "";
			loadDropListInCreateTerritory();
			showDBAndPageTitleOnTopOfReports("Territory List","Create New territory","terrirtoryListLoad()");
		}
		
	});
}



function loadDropListInCreateTerritory()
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
			   "action" : "getDropLists",
			   "territoryId" : territoryId
			  },
		success : function(data, textStatus) 
		{
		//	alert("drop data" + JSON.stringify(data));
			if(data.districtManagerList != null)
			{
				loadDistrticsDropDownListInMove('districts',data.districtManagerList.districtManagerList);
			}else
			{
				loadDistrticsDropDownListInMove('districts',[]);
			}
			if(data.merchandiserDTO != null)
			{
			//	alert("MERCHAND: " +  data.merchandiserDTO);
				loadDistrticsDropDownListInMove('merchandiser',data.merchandiserDTO.merchandiserDTO);
			}else
			{
				loadDistrticsDropDownListInMove('merchandiser',[]);
			}
			if(data.countryDTO != null)
			{
				loadCountryDropDownList('tCountry',data.countryDTO.countryList);
			}else
			{
				loadCountryDropDownList('tCountry',[]);
			}
			
			$('#loaderdiv').hide();
		},
		error : function(xhr, textStatus, errorThrown) 
		{
			jAlert('Unable to load territory droplist', 'Error');
			$('#loaderdiv').hide();
		}
	});
}

function saveTerritory()
{
//	alert(document.getElementById('tCountry').value);
	var tid = document.getElementById('tid').value;
	var name = document.getElementById('territoryName').value;
	var count = document.getElementById('tCountry').value;
	/*if(count == '' || count.trim().length <= 0 ){
		count = prop.country;
	}*/
	if(tid != '' && tid.trim().length > 0)
	{
		if(name != '' && name.trim().length > 0)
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
					   "action" : action,
					   "territoryId":territoryId,
					   "tid" : tid,
					   "name": name,
					   "district" : document.getElementById('districts').value,
					   "merchandiser": document.getElementById('merchandiser').value,
					   "country":count
					  },
				success : function(data, textStatus) 
				{
					terrirtoryListLoad();
					$('#loaderdiv').hide();
				},
				error : function(xhr, textStatus, errorThrown) 
				{
					jAlert('Unable to save territory', 'Error');
					$('#loaderdiv').hide();
				}
			});
		}else
		{
			jAlert('Please enter Territory Name','Warning');
		}
	}else
	{
		jAlert('Please enter TID','Warning');
	}
	
}

function prepoulateInfo(territoryId)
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
		//	alert(JSON.stringify(data));
			document.getElementById('tid').value = data.territoryInfo.territoryInfoStr[0].code;
			document.getElementById('territoryName').value = data.territoryInfo.territoryInfoStr[0].name;
			if(data.territoryInfo.territoryInfoStr[0].districtId != "")
			{
				var selectedArray = [];
				selectedArray.push(data.territoryInfo.territoryInfoStr[0].districtId);
				$("#districts").multipleSelect("setSelects",selectedArray);
			}
			if(data.territoryInfo.territoryInfoStr[0].merchandiserId != "")
			{
				var selectedArray = [];
				selectedArray.push(data.territoryInfo.territoryInfoStr[0].merchandiserId);
				$("#merchandiser").multipleSelect("setSelects",selectedArray);
			}
			if(data.territoryInfo.territoryInfoStr[0].country != "")
			{
				var selectedArray = [];
				selectedArray.push(data.territoryInfo.territoryInfoStr[0].country);
				$("#tCountry").multipleSelect("setSelects",selectedArray);
			}
			
			$('#loaderdiv').hide();
		},
		error : function(xhr, textStatus, errorThrown) 
		{
			jAlert('Unable to save territory', 'Error');
			$('#loaderdiv').hide();
		}
	});

}
