var peopleId = "";
var territoryList=[];
var errorFlag = 0;
var days=[1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31];
var size=["XS","S","M","L","XL","XXL","XXXL"];
var months=["Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"];
var formatPeople ; 
var zipPeople ;
var statePeople ;
var roleList;
function peopleList()
{
	showDBAndPageTitleOnTopOfReports("People","People List","");
	$("#data").load("peopleList.html",function(){
		$('.wbDatePicker').datepickerWB({
			autoclose: true
		});
		populateDistMngrList();
		populatePeopleList();
		populateUI();
		$('.phone').mask('(000)-000-0000');
		$('#loaderdiv').hide();
		/*if(window.sessionStorage.length > 0){
			document.getElementById('firstname').value =sessionStorage.getItem('firstnameSearch');
			document.getElementById('lastname').value = sessionStorage.getItem('lastnameSearch');
			document.getElementById('distmgr').value = sessionStorage.getItem('distmgrSearch');
			document.getElementById('terrname').value = sessionStorage.getItem('terrnameSearch');
		}*/
		// callTemplateList();	
		});
}

function populateDaysNMonths()
{
	document.getElementById('dayList').innerHTML = "";
	
	for(var i =0; i< days.length ; i++)
		{
			var option = document.createElement('option');
			option.innerHTML = days[i];
			option.setAttribute("value", days[i]);
			option.setAttribute("id", days[i]);
			document.getElementById('dayList').appendChild(option);
		}
	$('#dayList').multipleSelect({
		filter : true,
		single : true,
		 maxHeight: 250,
		placeholder : "Day",
		position : {
			my : 'center',
			at : 'center'

		// only include the "of" property if you want to position
		// the menu against an element other than the button.
		// multiselect automatically sets "of" unless you explictly
		// pass in a value.
		}
	});
	
	 $(document.getElementById('#dayList')).multipleSelect('uncheckAll');
	 $(".ms-search").css("width","100%");
	 
	 
	document.getElementById('monthList').innerHTML = "";
	for(var i =0; i< months.length ; i++)
		{
			var option = document.createElement('option');
			option.innerHTML = months[i];
			option.setAttribute("value", months[i]);
			option.setAttribute("id", months[i]);
			document.getElementById('monthList').appendChild(option);
		}
	$('#monthList').multipleSelect({
		filter : true,
		single : true,
		 maxHeight: 250,
		placeholder: "Month",
		position : {
			my : 'center',
			at : 'center'

		// only include the "of" property if you want to position
		// the menu against an element other than the button.
		// multiselect automatically sets "of" unless you explictly
		// pass in a value.
		}
	});
	

	 $(document.getElementById('#monthList')).multipleSelect('uncheckAll');
	 $(".ms-search").css("width","100%");
}

function populateDistMngrList()
{
	$.ajax({
		type : "POST",
		dataType : 'json',
		async : false,
		data : {
			"requestType" : "getDistMngrList"
			
		},

		url : "../PeopleServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if (data.msg == "Session Expired") {
				document.location.href = "./SessionExpiredLogout.html";
			}
			loadDropDownDistMgr('distmgr',data.msg.list);
			/*document.getElementById('distmgr').innerHTML = "";
			var option = document.createElement('option');
			option.innerHTML = "Select";
			option.setAttribute("value", "Select");
			option.setAttribute("id", "-11");
			document.getElementById('distmgr').appendChild(option);
			for(var i =0; i< data.msg.list.length ; i++)
				{
					var option = document.createElement('option');
					option.innerHTML = data.msg.list[i].name;
					option.setAttribute("value", data.msg.list[i].name);
					option.setAttribute("id", data.msg.list[i].id);
					document.getElementById('distmgr').appendChild(option);
				}
			
			$('#distmgr').multipleSelect({
				single : true,
				selectAll: false,
		        allSelected: false,
				maxHeight: 250,
				placeholder : "Dist Mngr",
				 uncheckAll: true,
				position : {
					my : 'center',
					at : 'center'

				// only include the "of" property if you want to position
				// the menu against an element other than the button.
				// multiselect automatically sets "of" unless you explictly
				// pass in a value.
				}
			 
			});*/
			
			
		//	$(document.getElementById('distmgr')).multipleSelect('uncheckAll');
		//	 $(".ms-search").css("width","100%");
			 
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";

		}
	});
}


function loadDropDownDistMgr(dropDownType,listValues)
{

	var elm = document.getElementById(dropDownType);
	$(elm).empty();
	var selectOption = document.createElement("OPTION");
	selectOption.setAttribute("value", "");
	selectOption.innerHTML = "All";
			
	if(listValues){
		for(var i=0;i<listValues.length;i++){
			var option = document.createElement("OPTION");
			
			option.setAttribute("id", listValues[i].id);
			option.innerHTML = listValues[i].name;
			elm.appendChild(option);
		}
	}
	
	var placeholder = "District Mgr.";
	
	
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



function populatePeopleList()
{
	$('#loaderdiv').show();
	var active = document.getElementById('active').checked;
	if(active==false)
		active = "";
	else
		active = "Active Assignment";
	var inactive = document.getElementById('inactive').checked;
	if(inactive==false)
		inactive = "";
	else
		inactive = "Terminate Assignment";
	var firstname = document.getElementById('firstname').value;
	var lastname = document.getElementById('lastname').value;
	var distmgr = $("#distmgr").multipleSelect("getSelects");
	if(distmgr == "-11")
		distmgr = "";
	var terrname = document.getElementById('terrname').value;
	
	getPeopleList(firstname,lastname,distmgr,terrname,active,inactive);
	$('#loaderdiv').hide();
}

function downloadPeopleList1()
{
	$('#loaderdiv').show();
	var active = document.getElementById('active').checked;
	
	if(active==false)
		active = "";
	else
		active = "Active Assignment";
	var inactive = document.getElementById('inactive').checked;
	
	if(inactive==false)
		inactive = "";
	else
		inactive = "Terminate Assignment";
	var firstname = document.getElementById('firstname').value;
	var lastname = document.getElementById('lastname').value;
	var distmgr = $("#distmgr").multipleSelect("getSelects");
	if(distmgr == "-11")
		distmgr = "";
	var terrname = document.getElementById('terrname').value;
	
	downloadPeopleList(firstname,lastname,distmgr,terrname,active,inactive);
	$('#loaderdiv').hide();
}

function downloadPeopleList(firstname,lastname,distmgr,terrname,active,inactive)
{

	var status = "";
	if(active !=null && active!= "")
		status = "'"+active+"'";
	if(inactive!=null && inactive!="")
		{
			if(status == "")
				status = "'"+inactive+"'";
			else
				status = status+",'"+inactive+"'";
		}
		
	if(window.sessionStorage.length > 0 ){
		window.open("../PeopleServlet?requestType=downloadPeopleList&status="+status+"&firstname="+sessionStorage.getItem('firstnameSearch')+"&lastname="+sessionStorage.getItem('lastnameSearch')+"&distmgr="+sessionStorage.getItem('distmgrSearch')+"&terrname="+sessionStorage.getItem('terrnameSearch'), '_blank');
		
	}else{	
		window.open("../PeopleServlet?requestType=downloadPeopleList&status="+status+"&firstname="+firstname+"&lastname="+lastname+"&distmgr="+distmgr+"&terrname="+terrname, '_blank');
	}

}


function setSearchParamPeople(){
//	alert("setSearchParam: " + $("#stateStore").multipleSelect("getSelects"));
	var distMgr = "";
	if(document.getElementById('distmgr').options[document.getElementById('distmgr').selectedIndex]!=null||
			document.getElementById('distmgr').options[document.getElementById('distmgr').selectedIndex] != undefined)
		distMgr = document.getElementById('distmgr').options[document.getElementById('distmgr').selectedIndex].id;
	sessionStorage.setItem("firstnameSearch", document.getElementById('firstname').value);
	sessionStorage.setItem("lastnameSearch", document.getElementById('lastname').value);
	sessionStorage.setItem("distmgrSearch", distMgr);
	sessionStorage.setItem("terrnameSearch",document.getElementById('terrname').value);
//	alert("sessionStorage.getItem: " + sessionStorage.getItem('stateStoreSearch'));
	}

function getPeopleList(firstname,lastname,distmgr,terrname,active,inactive)
{
	
	var status = "";
	if(active !=null && active!= "")
		status = "'"+active+"'";
	if(inactive!=null && inactive!="")
		{
			if(status == "")
				status = "'"+inactive+"'";
			else
				status = status+",'"+inactive+"'";
		}
	
	if(window.sessionStorage.length > 0 ){
		$.ajax({
			type : "POST",
			dataType : 'json',
			async: false,
			data: {
				"requestType" : "getPeopleList",
				"status" : status,
				"firstname" :sessionStorage.getItem('firstnameSearch'),
				"lastname" : sessionStorage.getItem('lastnameSearch'),
				"distmgr": sessionStorage.getItem('distmgrSearch'),
				"terrname" : sessionStorage.getItem('terrnameSearch')
			},
			url : "../PeopleServlet",
			headers : {
				"cache-control" : "no-cache"
			},
			success : function(data, textStatus) {
				if(data.msg == "Session Expired"){
					document.location.href="./SessionExpiredLogout.html";
				}
				var peopleList = data.msg.peopleList;
				populatePeopleTable(peopleList);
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
		async: false,
		data: {
			"requestType" : "getPeopleList",
			"status" : status,
			"firstname" :firstname,
			"lastname" : lastname,
			"distmgr": distmgr,
			"terrname" : terrname
		},
		url : "../PeopleServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if(data.msg == "Session Expired"){
				document.location.href="./SessionExpiredLogout.html";
			}
			var peopleList = data.msg.peopleList;
			populatePeopleTable(peopleList);
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			//
		}
	});
	}
}

function populatePeopleTable(data)
{
	 $('#table_id').dataTable().fnDestroy();
	 var elm = document.getElementById('dynamictable');
	 $(elm).empty();
	var table = document.getElementById('dynamictable');
	table.innerHTML="";
	for(var i =0;i<data.length;i++)
		{
			var row = "<tr class='odd gradeX' style='width:100%'></td><td align='center'><img id='profil_'"+data[i].id+" alt='Edit' src='../images/projects/people_icon.png' height='' width='' style='cursor:pointer' onclick='peopleProfile("+data[i].id+")'> <img id='edit_'"+data[i].id+" alt='Edit' src='../images/projects/edit_icon_new.png' height='' width='' style='cursor:pointer' onclick='editPeople("+data[i].id+")'></td><td>:firstname</td><td>:lastname</td><td>:distmngr</td><td>:role</td><td>:territory</td><td>:country</td><td>:status</td></tr>";
			row = row.replace(":firstname", data[i].firstname);
			row = row.replace(":lastname", data[i].lastname);
			row = row.replace(":role", data[i].role);
			row = row.replace(":territory", data[i].territory);
			row = row.replace(":country", data[i].country);
			row = row.replace(":status", data[i].status);
			row = row.replace(":distmngr", data[i].distmngr);
			
			
			$("#dynamictable").append(row);
		}
	 $('#table_id').DataTable({
		 responsive: true,
		    "bFilter": false,
		    "bSort": true,
		    "scrollX": true,
		    "iDisplayLength":25,
		    "order": [[ 0, "desc" ]],
		    "fnDrawCallback": function () {
		    	$(".dataTables_scrollBody table").find('#thead1').css({"height":"0px"});
		    }
	  });
	  
	/*  $("#table_id_wrapper").css({"width":"98%","margin":"5px"});
	  $("#table_id_length").css({"width":"50%","margin":"5px"});
	  $("#table_id_info").css({"width":"50%"});
	  $("#table_id_paginate").css({"width":"50%"});
	  $( "table.reference th" ).addClass( "tableHeader" );
	  $(".dataTables_scroll").css({"width":"100%"});
	  $(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
	  $("a .current").css({"background-color":"#0770FF"});*/
	 // $(".dbListLeft").height($(".data").height()+20);
}


function clearPeopleFilters() {
	sessionStorage.setItem("firstnameSearch", "");
	sessionStorage.setItem("lastnameSearch", "");
	sessionStorage.setItem("terrnameSearch", "");
	sessionStorage.setItem("distmgrSearch", []);
	
	document.getElementById('active').checked = true;
	document.getElementById('inactive').checked = false;
	document.getElementById('firstname').value = "";
	document.getElementById('lastname').value = "";
	//document.getElementById('-11').selected = true;
	document.getElementById('terrname').value = "";
	$(document.getElementById('distmgr')).multipleSelect('uncheckAll');

}

function populateDataSources()
{
	$.ajax({
		type : "POST",
		dataType : 'json',
		async: false,
		data: {
			"requestType" : "getDataSources"
			},
		url : "../PeopleServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if(data.msg == "Session Expired"){
				document.location.href="./SessionExpiredLogout.html";
			}
			roleList = data.datasources.list;
			document.getElementById('source').innerHTML = "";
			var option = document.createElement('option');
			//option.innerHTML = "Select";
			option.setAttribute("value", "Select");
			option.setAttribute("id", "-11");
			document.getElementById('source').appendChild(option);
			for(var i =0; i< roleList.length ; i++)
				{
					var option = document.createElement('option');
					option.innerHTML = roleList[i].name;
					option.setAttribute("value", roleList[i].name);
					option.setAttribute("id", roleList[i].id);
					document.getElementById('source').appendChild(option);
				}
			
			$('#source').multipleSelect({
				filter : true,
				single : true,
				 maxHeight: 250,
				placeholder : "Source",
				position : {
					my : 'center',
					at : 'center'

				// only include the "of" property if you want to position
				// the menu against an element other than the button.
				// multiselect automatically sets "of" unless you explictly
				// pass in a value.
				}
			});
			
			//$(document.getElementById('projectType')).multipleSelect('uncheckAll');
			 $(".ms-search").css("width","100%");
			
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			//
		}
	});

}

function populateRoles()
{	
	$.ajax({
		type : "POST",
		dataType : 'json',
		async: false,
		data: {
			"requestType" : "getRoles"
			},
		url : "../PeopleServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if(data.msg == "Session Expired"){
				document.location.href="./SessionExpiredLogout.html";
			}
			var roleList = data.msg.list;
			document.getElementById('role').innerHTML = "";
			/*var option = document.createElement('option');
			option.innerHTML = "Select";
			option.setAttribute("value", "Select");
			option.setAttribute("id", "-11");
			document.getElementById('role').appendChild(option);*/
			for(var i =0; i< roleList.length ; i++)
			{
				var option = document.createElement('option');
				option.setAttribute("id", roleList[i].id);
				option.setAttribute("value", roleList[i].name);
				option.innerHTML = roleList[i].name;
				document.getElementById('role').appendChild(option);
			}
			
			var empCatList = data.empCat.list;
			document.getElementById('empCategory').innerHTML = "";
			var option = document.createElement('option');
			option.innerHTML = "Select";
			option.setAttribute("value", "Select");
			option.setAttribute("id", "-11");
			//document.getElementById('empCategory').appendChild(option);
			for(var i =0; i< empCatList.length ; i++)
				{
					var option = document.createElement('option');
					option.innerHTML = empCatList[i].name;
					option.setAttribute("value", empCatList[i].name);
					option.setAttribute("id", empCatList[i].id);
					document.getElementById('empCategory').appendChild(option);
				}
			
			var empTitleList = data.empTitle.list;
			document.getElementById('empTitle').innerHTML = "";
			var option = document.createElement('option');
			option.innerHTML = "Select";
			option.setAttribute("value", "Select");
			option.setAttribute("id", "-11");
			//document.getElementById('empTitle').appendChild(option);
			for(var i =0; i< empTitleList.length ; i++)
				{
					var option = document.createElement('option');
					option.innerHTML = empTitleList[i].name;
					option.setAttribute("value", empTitleList[i].name);
					option.setAttribute("id", empTitleList[i].id);
					document.getElementById('empTitle').appendChild(option);
				}
			
			

		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			//
		}
	});

}


function populateTerritory()
{
	$.ajax({
		type : "POST",
		dataType : 'json',
		async: false,
		data: {
			"requestType" : "getTerritory",
			"peopleId" : peopleId
			},
		url : "../PeopleServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if(data.msg == "Session Expired"){
				document.location.href="./SessionExpiredLogout.html";
			}
			territoryList = data.msg.list;
				
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			//
		}
	});

}

function loadTerritoriesOnChange(rolename)
{
	//document.getElementById('territory').innerHTML = "";
	var option = document.createElement('option');
	//option.innerHTML = "Select";
	option.setAttribute("value", "Select");
	option.setAttribute("id", "-11");
	document.getElementById('territory').appendChild(option);
	var roles = "";
	if(rolename != null && rolename != undefined)
	{
		rolename = rolename.toString();
		roles = rolename.split(",");
	}
	for(var i =0; i< territoryList.length ; i++)
	{
		var option = document.createElement('option');
		option.innerHTML = territoryList[i].name;
		option.setAttribute("value", territoryList[i].name);
		option.setAttribute("id", territoryList[i].id);
		for(var j=0; j<roles.length; j++)
		{	
			if((roles[j] == 'Regional Manager' || roles[j] == 'Corporate') && territoryList[i].type == 8) 
			{
				document.getElementById('territory').appendChild(option);
			}
			/*if(roles[j] == 'Roamadmin')
			{
				document.getElementById('territory').appendChild(option);
			}*/
			if((roles[j] == 'District Manager') && territoryList[i].type == 7)
			{
				document.getElementById('territory').appendChild(option);
			}
			if((roles[j] == 'Merchandiser' || roles[j] == 'PS Representative' || roles[j] == 'Field Representative' ) && (territoryList[i].type == 2 || territoryList[i].type == 4))
			{
				document.getElementById('territory').appendChild(option);
			}
		}
		
		/*if((rolename == 'Regional Manager' || rolename == 'Roamadmin' || rolename == 'Corporate') && territoryList[i].type == 8)
		{
			document.getElementById('territory').appendChild(option);
		}
		if((rolename == 'District Manager') && territoryList[i].type == 7)
		{
			document.getElementById('territory').appendChild(option);
		}
		if((rolename == 'Merchandiser' || rolename == 'PS Representative' || rolename == 'Field Representative' ) && (territoryList[i].type == 2 || territoryList[i].type == 4))
		{
			document.getElementById('territory').appendChild(option);
		}*/
		
	}
	
	$('#territory').multipleSelect({
		filter : true,
		single : true,
		placeholder : "Territory",
		position : {
			my : 'center',
			at : 'center'

		// only include the "of" property if you want to position
		// the menu against an element other than the button.
		// multiselect automatically sets "of" unless you explictly
		// pass in a value.
		}
	});
}

function retrivePeoplDetails()
{
	$('#loaderdiv').show();
	//peopleId = 35308;

	$.ajax({
		type : "POST",
		dataType : 'json',
		async : false,
		data : {
			"requestType" : "getPeopleDetails",
			"peopleId"   : peopleId
		},

		url : "../PeopleServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if (data.msg == "Session Expired") {
				document.location.href = "./SessionExpiredLogout.html";
			}
			//if(data.msg.status = 0)
				{
					document.getElementById('firstname').innerHTML = data.msg.firstname;
					document.getElementById('lastname').innerHTML = data.msg.lastname;
					document.getElementById('employee').innerHTML = data.msg.employee;
					
					if(data.msg.password!=null && data.msg.password!= undefined){
					document.getElementById('password').value = data.msg.password;
					}
					//alert(data.msg.authType);
					
					if((data.msg.authType).toUpperCase() === "DEFAULT"){
						document.getElementById('authY').checked = true;
						document.getElementById('authN').checked = false;
						document.getElementById('pwd').style.display = 'block';
						document.getElementById('src').style.display = 'none';
					}
					else{
						document.getElementById('authN').checked = true;
						document.getElementById('authY').checked = false;
						document.getElementById('pwd').style.display = 'none';
						document.getElementById('src').style.display = 'block';
						var datasrcId = data.msg.sourceId;
						var datasrcType = data.msg.authType;
						var datasrcVal = "";
						for(var i =0; i< roleList.length ; i++)
						{
							if((datasrcId+":`:"+datasrcType) == roleList[i].id){
							//	alert(roleList[i].name);
								datasrcVal = roleList[i].name;
							}
						}
							//alert(datasrcVal);
						$("#source").multipleSelect("setSelects", [datasrcVal]);
					}
					
					
				
					
					if(data.msg.category !=null && data.msg.category != undefined)
					{
						//document.getElementById(data.msg.category).setAttribute("selected","selected") ;
						$("#empCategory").multipleSelect("setSelects", [data.msg.category]);	
						//document.getElementById('empCategory').value = data.msg.category;
						//$(document.getElementById(data.msg.role)).multipleSelect("setSelects", data.msg.role.split(","));
					}
					if(data.msg.title!=null && data.msg.title!= undefined)
					{
						if(data.msg.title == 'Playstation Representative')
						{
							data.msg.title = "PS Representative";
						}
						if(data.msg.title == 'District Manager Merchandising')
						{
							data.msg.title = "District Manager";
						}
						$("#empTitle").multipleSelect("setSelects", [data.msg.title]);
						//document.getElementById('empTitle').value = data.msg.title;
						//$(document.getElementById(data.msg.role)).multipleSelect("setSelects", data.msg.role.split(","));
					}
					
					if(data.msg.day!=null && data.msg.day!= undefined)
					{
						
						$("#dayList").multipleSelect("setSelects", [data.msg.day]);	
						//$(document.getElementById('dayList')).multipleSelect("setSelects", data.msg.day);
					}
					
					if(data.msg.month!=null && data.msg.month!= undefined)
					{
						
						$("#monthList").multipleSelect("setSelects", [data.msg.month]);
						//$(document.getElementById(data.msg.role)).multipleSelect("setSelects", data.msg.role.split(","));
					}
					 
					
					if(data.msg.roles !=null && data.msg.roles != undefined)
					{
						//$("#role").multipleSelect("setSelects", [data.msg.role]);
						$("#role").multipleSelect("setSelects", data.msg.roles.split(","));
						
						//document.getElementById(data.msg.role).setAttribute("selected","selected");
						loadTerritoriesOnChange(data.msg.roles, data.msg.territory);
						//$(document.getElementById(data.msg.role)).multipleSelect("setSelects", data.msg.role.split(","));
					}
					if(data.msg.terrname !=null && data.msg.terrname!= undefined)
					{
						$("#territory").multipleSelect("setSelects", [data.msg.terrname]);
						//document.getElementById(data.msg.territory).setAttribute("selected","selected") ;
					}
					
					if(document.getElementById(data.msg.reason)!=null && document.getElementById(data.msg.reason)!= undefined)
						document.getElementById(data.msg.reason).setAttribute("selected","selected") ;
						
					
					
					
					document.getElementById('email').innerHTML = data.msg.email;
					document.getElementById('ssoid').innerHTML = data.msg.ssoid;
					document.getElementById("ssoid").disabled = true;
					document.getElementById('startDate').innerHTML = data.msg.startDate;
					document.getElementById('endDate').innerHTML = data.msg.endDate;
					
					
					document.getElementById('firstname').setAttribute("value",data.msg.firstname);
					document.getElementById('lastname').setAttribute("value",data.msg.lastname);
					document.getElementById('employee').setAttribute("value",data.msg.employee);
					
					document.getElementById('email').setAttribute("value",data.msg.email);
					document.getElementById('ssoid').setAttribute("value",data.msg.ssoid);
					document.getElementById('startDate').setAttribute("value",data.msg.startDate);
					document.getElementById('endDate').setAttribute("value",data.msg.endDate);
					$('#loaderdiv').hide();
				}
			
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";

		}
	});


}

function createPeople1(type)
{
	if(type == 0)
		{
			peopleId = "";
			showDBAndPageTitleOnTopOfReports("People","Create New User","");
		}
	else
		{
		showDBAndPageTitleOnTopOfReports("People","Edit User","");
		
		}
	$('#loaderdiv').show();
	$("#data").load("create_People_Step_1.html",function(){
		$('.wbDatePicker').datepickerWB({
			autoclose: true,
			format : 'dd-M-yyyy'
		});
		//populateDistMngrList();
		//populatePeopleList();
		populateRoles();
		populateDataSources();
		populateTerritory();
		populateDaysNMonths();
		
		
		$('#role').multipleSelect({
			filter : true,
			single : false,
			placeholder : "Role",
			allSelected: false,
			position : {
				my : 'center',
				at : 'center'
				/*onClick: function(view) {
	                $eventResult.text(view.label + '(' + view.value + ') ' + 
	                    (view.checked ? 'checked' : 'unchecked'));
					alert(view.value)
	            }*/

			},
			onClick: function(view) {
               /* $eventResult.text(view.label + '(' + view.value + ') ' + 
                    (view.checked ? 'checked' : 'unchecked'));*/
				var role = $("#role").multipleSelect("getSelects");
                loadTerritoriesOnChange(role);
            }
		});
		
		$('#empCategory').multipleSelect({
	        filter: true,
	        single : true,
	        selectAll: true,
	        allSelected: false,
	        maxHeight: 250,
	        placeholder:  'Employee Category',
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

		
		$('#empTitle').multipleSelect({
	        filter: true,
	        selectAll: true,
	        single : true,
	        allSelected: false,
	        maxHeight: 250,
	        placeholder:  'Employee Title',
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
		
		$(document.getElementById('#empCategory')).multipleSelect('uncheckAll');
		$(document.getElementById('#empTitle')).multipleSelect('uncheckAll');
		$(".ms-search").css("width","100%"); 

		//$(document.getElementById('#role')).multipleSelect('uncheckAll');
		
		
		$('#reasonfortermination').multipleSelect({
			filter : true,
			single : true,
			placeholder : "Reason",
			position : {
				my : 'center',
				at : 'center'

			// only include the "of" property if you want to position
			// the menu against an element other than the button.
			// multiselect automatically sets "of" unless you explictly
			// pass in a value.
			}
		});
		//$(document.getElementById('#reasonfortermination')).multipleSelect('uncheckAll');
		
		$('#territory').multipleSelect({
			filter : true,
			single : true,
			placeholder : "Territory",
			position : {
				my : 'center',
				at : 'center'

			// only include the "of" property if you want to position
			// the menu against an element other than the button.
			// multiselect automatically sets "of" unless you explictly
			// pass in a value.
			}
		});
		$(document.getElementById('#territory')).multipleSelect('uncheckAll');
		
		$(".ms-search").css("width", "100%");
		$('#loaderdiv').hide();
		// callTemplateList();	
		if(type!=0)
			retrivePeoplDetails();
		});
}

function createPeople2(type)
{
	if(type == 0 )
		{
			var title = document.getElementById('empTitle').value;
			var category = document.getElementById('empCategory').value;
			var firstname = document.getElementById('firstname').value;
			var lastname = document.getElementById('lastname').value;
			var employee = document.getElementById('employee').value;
			var role = $("#role").multipleSelect("getSelects");
			//var role = document.getElementById('role').value;
			//var role = document.getElementById('role').options[document.getElementById('role').selectedIndex].id;
			var email = document.getElementById('email').value;
			var ssoid = document.getElementById('ssoid').value;
			var startDate = document.getElementById('startDate').value;
			var endDate = document.getElementById('endDate').value;
			var pwd = "";
			var src = "";
			var sourceId = "";
//			var territory = document.getElementById('territory').options[document.getElementById('territory').selectedIndex].id;
			//alert(pwd);
			if(category == null || category == "")
			{
					jAlert('Please enter Category', 'Warning');
					return;
			}
			
			if(firstname == null || firstname == "")
			{
					jAlert('Please enter a First Name', 'Warning');
					return;
			}
			
			if(firstname == null || firstname == "")
			{
					jAlert('Please enter a First Name', 'Warning');
					return;
			}
			
			if(lastname == null || lastname == "")
			{
				jAlert('Please enter a Last Name', 'Warning');
				return;
			}
			
			if(employee == null || employee == "")
			{
				jAlert('Please enter a Employee No', 'Warning');
				return;
			}
			
			if(role == null || role == "")
			{
				jAlert('Please select a Role', 'Warning');
				return;
			}
			
			if(email == null || email == "")
			{
				jAlert('Please enter a Email', 'Warning');
				return;
			}
			
			if(ssoid == null || ssoid == "")
			{
				jAlert('Please enter a ssoid', 'Warning');
				return;
			}
			

			if((document.getElementById('authY').checked == false) && 
					(document.getElementById('authN').checked == false)) {
				jAlert('Please select an authentication method', 'Warning');
				return;
			}
			if((document.getElementById('authY').checked == true)&& (pwd == null || pwd =="")){
				src = "";
				pwd = document.getElementById('password').value;
				if(pwd == null || pwd ==""){
				jAlert('Please enter a Password', 'Warning');
				return;
				}
			}
			if((document.getElementById('authN').checked == true)){
				pwd = "";
			if(document.getElementById('source').options[document.getElementById('source').selectedIndex]!=null ||
						document.getElementById('source').options[document.getElementById('source').selectedIndex] !=undefined){
					src = document.getElementById('source').options[document.getElementById('source').selectedIndex].id;
					}else{
				jAlert('Please select a Source', 'Warning');
				return;
				}
			}
			
			
			
			if(startDate == null || startDate == "")
			{
				jAlert('Please enter a Start Date', 'Warning');
				return;
			}
			if(endDate!= undefined && endDate !=null && endDate !="")
				{
					if(convert(startDate) > convert(endDate))
					{
						jAlert('Start date should be less than End date', 'Warning');
						return;
					}
					var today = new Date();
					var dd = today.getDate();
					var mm = today.getMonth()+1; //January is 0!
					var yyyy = today.getFullYear();

					if(dd<10) {
					    dd='0'+dd;
					} 

					if(mm<10) {
					    mm='0'+mm;
					} 

					today = yyyy+'-'+mm+'-'+dd;
					var c = convert(endDate);
					if(convert(endDate) > today)
					{
						jAlert('End date should be Past Date', 'Warning');
						return;
					}
					
				}
			$('#loaderdiv').show();
				
			
			if(peopleId == "" || peopleId == 0)
				requestType = "insertPeople";
			else
				requestType = "updatePeople";
			var firstname = document.getElementById('firstname').value;
			var lastname = document.getElementById('lastname').value;
			var employee = document.getElementById('employee').value;
			/*var role = document.getElementById('role').options[document.getElementById('role').selectedIndex].id;
			var roleName = document.getElementById('role').options[document.getElementById('role').selectedIndex].value;*/
			var roleName = $("#role").multipleSelect("getSelects","text");
			if(role == "-11")
				{
					role = "";
					roleName = "";
				}
			var email = document.getElementById('email').value;
			var ssoid = document.getElementById('ssoid').value;
			var startDate = document.getElementById('startDate').value;
			var endDate = document.getElementById('endDate').value;
			var territory = "";
			if(document.getElementById('territory').options[document.getElementById('territory').selectedIndex]!=null && document.getElementById('territory').options[document.getElementById('territory').selectedIndex] != undefined)
				territory = document.getElementById('territory').options[document.getElementById('territory').selectedIndex].id;
			if(territory == "-11")
				territory == "";
			var reasonfortermination = "";
			if(document.getElementById('reasonfortermination').options[document.getElementById('reasonfortermination').selectedIndex] !=null ||
				document.getElementById('reasonfortermination').options[document.getElementById('reasonfortermination').selectedIndex] !=undefined)
				{
				reasonfortermination = document.getElementById('reasonfortermination').options[document.getElementById('reasonfortermination').selectedIndex].id;
			if(reasonfortermination == "-11")
				reasonfortermination == "";
				}
			var day = "";
				if(document.getElementById('dayList').options[document.getElementById('dayList').selectedIndex]!=null ||
					document.getElementById('dayList').options[document.getElementById('dayList').selectedIndex] !=undefined){
					day = document.getElementById('dayList').options[document.getElementById('dayList').selectedIndex].id;
				}
				if(day == "-11")
					day == "";
					
			var month = "";
			if(document.getElementById('monthList').options[document.getElementById('monthList').selectedIndex]!=null ||
				document.getElementById('monthList').options[document.getElementById('monthList').selectedIndex] !=undefined){
				month = document.getElementById('monthList').options[document.getElementById('monthList').selectedIndex].id;
			}
			if(month == "-11")
				month == "";
					
			var type = "";
			if(requestType == "insertPeople") {type = "create";} else {type = "update";}
			
			$.ajax({
				type : "POST",
				dataType : 'json',
				async : false,
				data : {
					"requestType" : type,
					"firstname"   : firstname,
					"lastname"   : lastname,
					"role"   : roleName,
					"email"   : email,
					"ssoid"   : ssoid,
					"sourceId"   : src,
					"pwd"   : pwd,
					"endDate"   : endDate,
				},
				url : "../PeopleServlet",
				headers : {
					"cache-control" : "no-cache"
				},
				success : function(data, textStatus) {
					
					if (data.msg == "Session Expired") {
						document.location.href = "./SessionExpiredLogout.html";
					}
					if (data.msg.id == "0" && data.msg.message == "Invalid Password. Password should have min 8 characters and maximum 15 characters, both numbers and letters, upper case/lower case,and one special character") {
						jAlert(data.msg.message,"Error");
						
											
					}
					else {
					$.ajax({
						type : "POST",
						dataType : 'json',
						async : false,
						data : {
							"requestType" : requestType,
							"firstname"   : firstname,
							"lastname"   : lastname,
							"employee"   : employee,
							"role"   : role,
							"email"   : email,
							"ssoid"   : ssoid,
							"startDate"   : startDate,
							"endDate"   : endDate,
							"reasonfortermination"   : reasonfortermination,
							"territory" : territory,
							"peopleId"   : peopleId,
							"category" : category,
							"title" :title,
							"day":day,
							"month":month
						},
			
						url : "../PeopleServlet",
						headers : {
							"cache-control" : "no-cache"
						},
						success : function(data, textStatus) {
							
							if (data.msg == "Session Expired") {
								document.location.href = "./SessionExpiredLogout.html";
							} else {
								peopleId = data.msg.id;
								showDBAndPageTitleOnTopOfReports("People","Create/Edit User","");
								$("#data").load("create_People_Step_2.html",function(){
									$('.wbDatePicker').datepickerWB({
										autoclose: true
									});
									$(".numbersOnly").keypress(function (e) {
										   
									    //if the letter is not digit then display error and don't type anything
									    if (e.which != 8 && e.which != 0 && (e.which < 48 || e.which > 57)) {
									       //display error message
									      return false;
									   }
									  });
									 populateSize();
									 loadupdate2();
									//populateDistMngrList();
									//populatePeopleList();
									$('#loaderdiv').hide();
									// callTemplateList();	
									});
							}
						},
						error : function(xhr, textStatus, errorThrown) {
							
						}
					}); 
				}
					$('#loaderdiv').hide();
				},
				error : function(xhr, textStatus, errorThrown) {
					save = "false";
					errorMessage = "Unable to create people";
					$('#loaderdiv').hide();
					
				}
			});
			
			
			// DB
			/*$.ajax({
				type : "POST",
				dataType : 'json',
				async : false,
				data : {
					"requestType" : requestType,
					"firstname"   : firstname,
					"lastname"   : lastname,
					"employee"   : employee,
					"role"   : role,
					"email"   : email,
					"ssoid"   : ssoid,
					"startDate"   : startDate,
					"endDate"   : endDate,
					"reasonfortermination"   : reasonfortermination,
					"territory" : territory,
					"peopleId"   : peopleId,
					"category" : category,
					"title" :title,
					"day":day,
					"month":month
				},
	
				url : "../PeopleServlet",
				headers : {
					"cache-control" : "no-cache"
				},
				success : function(data, textStatus) {
					if (data.msg == "Session Expired") {
						document.location.href = "./SessionExpiredLogout.html";
					}
					if(data.msg.error != null && data.msg.error !="")
						{
							jAlert('Error Occured while inserting :'+data.msg.error, 'Warning');
							$('#loaderdiv').hide();
						}
					else
						{
							
									peopleId = data.msg.id;
									$.ajax({
										type : "POST",
										dataType : 'json',
										async : false,
										data : {
											"requestType" : type,
											"firstname"   : firstname,
											"lastname"   : lastname,
											"role"   : roleName,
											"email"   : email,
											"ssoid"   : ssoid,
											"sourceId"   : src,
											"pwd"   : pwd,
											"endDate"   : endDate,
										},
										url : "../PeopleServlet",
										headers : {
											"cache-control" : "no-cache"
										},
										success : function(data, textStatus) {
											var t ; 
										},
										error : function(xhr, textStatus, errorThrown) {
											var t ; 
											//
										}
									});
							
									
									
							showDBAndPageTitleOnTopOfReports("People","Create/Edit User","");
							$("#data").load("create_People_Step_2.html",function(){
								$('.wbDatePicker').datepickerWB({
									autoclose: true
								});
								$(".numbersOnly").keypress(function (e) {
									   
								    //if the letter is not digit then display error and don't type anything
								    if (e.which != 8 && e.which != 0 && (e.which < 48 || e.which > 57)) {
								       //display error message
								      return false;
								   }
								  });
								 populateSize();
								 loadupdate2();
								//populateDistMngrList();
								//populatePeopleList();
								$('#loaderdiv').hide();
								// callTemplateList();	
								});
						}
					
					
					
				},
				error : function(xhr, textStatus, errorThrown) {
					save = "false";
					errorMessage = "Unable to save Dashboard";
					$('#loaderdiv').hide();
					
				}
			});*/
		}
	else
		{
		showDBAndPageTitleOnTopOfReports("People","Create/Edit User","");
		$("#data").load("create_People_Step_2.html",function(){
			$('.wbDatePicker').datepickerWB({
				autoclose: true
			});
			$(".numbersOnly").keypress(function (e) {
				   
			    //if the letter is not digit then display error and don't type anything
			    if (e.which != 8 && e.which != 0 && (e.which < 48 || e.which > 57)) {
			       //display error message
			      return false;
			   }
			  });
			//populateDistMngrList();
			//populatePeopleList();
			 populateSize();
			 loadupdate2();
			$('#loaderdiv').hide();
			// callTemplateList();	
			});
		}
	
	
	
}

function loadupdate2()
{
	$('#loaderdiv').show();
		
	$.ajax({
		type : "POST",
		dataType : 'json',
		async : false,
		data : {
			"requestType" : "getPeopleDetails",
			"peopleId"   : peopleId
		},

		url : "../PeopleServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if (data.msg == "Session Expired") {
				document.location.href = "./SessionExpiredLogout.html";
			}

			document.getElementById('psnid').innerHTML = data.msg.psnid;
			if(data.msg.mensize !=null && data.msg.mensize != undefined)
				{
					$("#mensize").multipleSelect("setSelects", [data.msg.mensize]);
				}
				
			if(data.msg.womansize !=null && data.msg.womansize != undefined)
				{
				//document.getElementById(data.msg.womansize+"1").setAttribute("selected","selected") ;
				$("#womansize").multipleSelect("setSelects", [data.msg.womansize]);
				}
			
			if(data.msg.contactphone != null && data.msg.contactphone != undefined)
			{
				data.msg.contactphone =data.msg.contactphone.replace("-", ""); 
				data.msg.contactphone =data.msg.contactphone.replace("-", "");
			}
			
			if(data.msg.cellphone != null && data.msg.cellphone != undefined)
			{
				data.msg.cellphone =data.msg.cellphone.replace("-", ""); 
				data.msg.cellphone =data.msg.cellphone.replace("-", "");
			}
			
			
			
			document.getElementById('contactphone').innerHTML = data.msg.contactphone;
			document.getElementById('cellphone').innerHTML = data.msg.cellphone;
			document.getElementById('voicemail').innerHTML = data.msg.voicemail;
			
			document.getElementById('psnid').setAttribute("value",data.msg.psnid);
			document.getElementById('contactphone').setAttribute("value",data.msg.contactphone);
			document.getElementById('cellphone').setAttribute("value",data.msg.cellphone);
			document.getElementById('voicemail').setAttribute("value",data.msg.voicemail);
			document.getElementById('fileName').setAttribute("value",data.msg.filename);
			
			$('.phone').mask('(000)-000-0000');
			
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			$('#loaderdiv').hide();
			
		}
	});
	


}

function createPeople3(type)
{
	
	if(type == 0 )
	{
		var psnid = document.getElementById('psnid').value;
		
		var mensize = "";
			if(document.getElementById('mensize').options[document.getElementById('mensize').selectedIndex]!=null ||
					document.getElementById('mensize').options[document.getElementById('mensize').selectedIndex] !=undefined){
				mensize = document.getElementById('mensize').options[document.getElementById('mensize').selectedIndex].value;
				}
			if(mensize == "-11" || mensize == "Select")
			mensize = "";
		
		var womansize = "";
			if(document.getElementById('womansize').options[document.getElementById('womansize').selectedIndex]!=null ||
					document.getElementById('womansize').options[document.getElementById('womansize').selectedIndex] !=undefined){
				womansize = document.getElementById('womansize').options[document.getElementById('womansize').selectedIndex].value;
				}
		if(womansize == "-11" || womansize == "Select")
			womansize = "";
		
		var contactphone = document.getElementById('contactphone').value;
		var cellphone = document.getElementById('cellphone').value;
		var voicemail = document.getElementById('voicemail').value;
		var fileName = document.getElementById('fileName').value;
		var uploadedFiles = new FormData();
		
		if(cellphone != null && cellphone != undefined)
		{
			cellphone =cellphone.replace("(", ""); 
			cellphone =cellphone.replace(")", "");
		}
		
		
		if(contactphone != null && contactphone != undefined)
		{
			contactphone =cellphone.replace("(", ""); 
			contactphone =cellphone.replace(")", "");
		}
		
		uploadedFiles.append('file',$("#uploadStoreExcel")[0].files[0]);
		uploadedFiles.append('requestType',"updatePeople2");
		uploadedFiles.append('psnid',psnid);
		uploadedFiles.append('mensize',mensize);
		uploadedFiles.append('womansize',womansize);
		uploadedFiles.append('contactphone',encodeURIComponent(contactphone));
		uploadedFiles.append('cellphone',encodeURIComponent(cellphone));
		uploadedFiles.append('voicemail',voicemail);
		uploadedFiles.append('fileName',fileName);
		uploadedFiles.append('voicemail',voicemail);
		uploadedFiles.append('peopleId',peopleId);

		$('#loaderdiv').show();
			
		$.ajax({
			type : "POST",
			dataType : 'json',
			async : false,
			processData: false,
			contentType: false,
			data: uploadedFiles,		
			url : "../PeopleServlet",
			headers : {
				"cache-control" : "no-cache"
			},
			success : function(data, textStatus) {
				if (data.msg == "Session Expired") {
					document.location.href = "./SessionExpiredLogout.html";
				}
				if(data.msg.error != null && data.msg.error !="")
					{
						jAlert('Error Occured while inserting :'+data.msg.error, 'Warning');
						$('#loaderdiv').hide();
					}
				else
					{
					showDBAndPageTitleOnTopOfReports("People","Create/Edit User","");
						$("#data").load("create_People_Step_3.html",function(){
							$('.wbDatePicker').datepickerWB({
								autoclose: true
							});
						
							document.getElementById('zipLabel').innerHTML = "<label class=\"mandatory\" >*</label> " + zipPeople ;
							document.getElementById('stateLabel').innerHTML = "<label class=\"mandatory\" >*</label> " + statePeople ;
							populateStates();
							populateCountry();
							loadupdate3();
							$('#loaderdiv').hide();
							// callTemplateList();	
							});
					}
				
				
				
			},
			error : function(xhr, textStatus, errorThrown) {
				save = "false";
				errorMessage = "Unable to save Dashboard";
				$('#loaderdiv').hide();
				
			}
		});
	}
else
	{
	showDBAndPageTitleOnTopOfReports("People","Create/Edit User","");
	$("#data").load("create_People_Step_3.html",function(){
		$('.wbDatePicker').datepickerWB({
			autoclose: true
		});
		$(".numbersOnly").keypress(function (e) {
			   
		    //if the letter is not digit then display error and don't type anything
		    if (e.which != 8 && e.which != 0 && (e.which < 48 || e.which > 57)) {
		       //display error message
		      return false;
		   }
		  });
		document.getElementById('zipLabel').innerHTML = "<label class=\"mandatory\" >*</label> " + zipPeople ;
		document.getElementById('stateLabel').innerHTML = "<label class=\"mandatory\" >*</label> " + statePeople ;
		populateStates();
		populateCountry();
		loadupdate3();
		//populateDistMngrList();
		//populatePeopleList();
		$('#loaderdiv').hide();
		// callTemplateList();	
		});
	}



}

function loadupdate3()
{
	$('#loaderdiv').show();
	$('#statprov').multipleSelect({
		filter : true,
		single : true,
		placeholder : "State",
		position : {
			my : 'center',
			at : 'center'

		// only include the "of" property if you want to position
		// the menu against an element other than the button.
		// multiselect automatically sets "of" unless you explictly
		// pass in a value.
		}
	});
	$('#country').multipleSelect({
		filter : true,
		single : true,
		placeholder : "Country",
		position : {
			my : 'center',
			at : 'center'

		// only include the "of" property if you want to position
		// the menu against an element other than the button.
		// multiselect automatically sets "of" unless you explictly
		// pass in a value.
		}
	});	
	$.ajax({
		type : "POST",
		dataType : 'json',
		async : false,
		data : {
			"requestType" : "getPeopleDetails",
			"peopleId"   : peopleId
		},

		url : "../PeopleServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if (data.msg == "Session Expired") {
				document.location.href = "./SessionExpiredLogout.html";
			}
			
			if(data.msg.statprov !=null && data.msg.statprov != undefined)
			{
				$("#statprov").multipleSelect("setSelects", [data.msg.statprov]);	
			}
			
			if(data.msg.country !=null && data.msg.country != undefined)
			{
				$("#country").multipleSelect("setSelects", [data.msg.country]);	
			}		
			
			document.getElementById('address').innerHTML = data.msg.address;
			document.getElementById('address2').innerHTML = data.msg.address2;
			document.getElementById('city').innerHTML = data.msg.city;
			document.getElementById('zipcode').innerHTML = data.msg.zipcode;
			document.getElementById('address').setAttribute("value",data.msg.address);
			document.getElementById('address2').setAttribute("value",data.msg.address2);
			document.getElementById('city').setAttribute("value",data.msg.city);
			document.getElementById('zipcode').setAttribute("value",data.msg.zipcode);
			
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			$('#loaderdiv').hide();
			
		}
	});
	
}
function update3()
{
	//$('#loaderdiv').show();
	var address = document.getElementById('address').value;
	var address2 = document.getElementById('address2').value;
	var city = document.getElementById('city').value;
	var statprov = "";
	if(document.getElementById('statprov').options[document.getElementById('statprov').selectedIndex]!=null ||
			document.getElementById('statprov').options[document.getElementById('statprov').selectedIndex] !=undefined){
		statprov = document.getElementById('statprov').options[document.getElementById('statprov').selectedIndex].id;
		}
if(statprov == "-11" || statprov == "Select")
	statprov = "";
	var zipcode = document.getElementById('zipcode').value;
	var country = document.getElementById('country').value;
	var flag = 0;
	if(address == null || address == "")
	{
			flag++;
			
			
			jAlert('Please enter Address', 'Warning');
			
			
			return ;
	}
	
	if(city == null || city == "")
	{
		flag++;
		
		jAlert('Please enter City', 'Warning');
	
		
		return ;
	}
	
	if(zipcode == null || zipcode == "")
	{
		flag++;
		
		jAlert('Please enter a Zip Code', 'Warning');
		
		
	return ;
	}
	if(statprov == null || statprov == "")
	{
		flag++;
		
		jAlert('Please select a State', 'Warning');
		
		
	return ;
	}
	
if(flag == 0){	
	$('#loaderdiv').show();
	$.ajax({
		type : "POST",
		dataType : 'json',
		async : false,
		data : {
			"requestType" : "updatePeople3",
			"address"   : address,
			"address2"   : address2,
			"city"   : city,
			"statprov"   : statprov,
			"zipcode"   : encodeURIComponent(zipcode),
			"country"   : country,
			"peopleId"   : peopleId
		},

		url : "../PeopleServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if (data.msg == "Session Expired") {
				document.location.href = "./SessionExpiredLogout.html";
			}
			if(data.msg.error != null && data.msg.error !="")
				{
					jAlert('Error Occured while updating :'+data.msg.error, 'Warning');
					$('#loaderdiv').hide();
				}
			else
				{
				//jAlert('People Created Successfully ', '');
				peopleList();
				$('#loaderdiv').hide();
				}
			
			
			
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			$('#loaderdiv').hide();
			
		}
	});
}

}

function populateUI(){
	$('#loaderdiv').show();	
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
			
			
			formatPeople = data.uiPropertiesList.uiPropertiesList[0].zipFormat;
			zipPeople =  data.uiPropertiesList.uiPropertiesList[0].zipName ;
			statePeople =  data.uiPropertiesList.uiPropertiesList[0].stateName ;
			$('#loaderdiv').hide();
		},
		error : function(xhr, textStatus, errorThrown) {
			jAlert('Unable to load data', 'Error');
			$('#loaderdiv').hide();
			
		}
	});
	$('#loaderdiv').hide();
	
	
}

function isNumberChk(evt) {
	 evt = (evt) ? evt : window.event;
    var charCode = (evt.which) ? evt.which : evt.keyCode;
    if(formatPeople == "Number"){
    if ((charCode > 31 && (charCode < 48 || charCode > 57))) {
        return false;
    }
    }
    return true;
}



function populateStates()
{
	$.ajax({
		type : "POST",
		dataType : 'json',
		async: false,
		data: {
			"requestType" : "getState"
			},
		url : "../PeopleServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if(data.msg == "Session Expired"){
				document.location.href="./SessionExpiredLogout.html";
			}
			var stateList = data.msg.list;
			document.getElementById('statprov').innerHTML = "";
			
			for(var i =0; i< stateList.length ; i++)
				{
				
				var option = document.createElement('option');
				option.setAttribute("id", stateList[i].id);
				option.setAttribute("value", stateList[i].id);
				option.innerHTML = stateList[i].name;
				document.getElementById('statprov').appendChild(option);
				}
			
			
			
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			//
		}
	});

}

function populateSize(){
	document.getElementById('mensize').innerHTML = "";
	var option = document.createElement('option');
	//option.innerHTML = "Select";
	option.setAttribute("value", "Select");
	option.setAttribute("id", "-11");
	document.getElementById('mensize').appendChild(option);
	for(var i =0; i< size.length ; i++)
		{
			var option = document.createElement('option');
			option.innerHTML = size[i];
			option.setAttribute("value", size[i]);
			option.setAttribute("id", size[i]);
			document.getElementById('mensize').appendChild(option);
		}
	$('#mensize').multipleSelect({
		filter : true,
		single : true,
		 maxHeight: 250,
		placeholder : "Men Size",
		position : {
			my : 'center',
			at : 'center'

		// only include the "of" property if you want to position
		// the menu against an element other than the button.
		// multiselect automatically sets "of" unless you explictly
		// pass in a value.
		}
	});
	
	 $(document.getElementById('#mensize')).multipleSelect('uncheckAll');
	 $(".ms-search").css("width","100%");
	 
	 document.getElementById('womansize').innerHTML = "";
	 var option = document.createElement('option');
	//	option.innerHTML = "Select";
		option.setAttribute("value", "Select");
		option.setAttribute("id", "-11");
		document.getElementById('womansize').appendChild(option);
		for(var i =0; i< size.length ; i++)
			{
				var option = document.createElement('option');
				option.innerHTML = size[i];
				option.setAttribute("value", size[i]);
				option.setAttribute("id", size[i]+"1");
				document.getElementById('womansize').appendChild(option);
			}
		$('#womansize').multipleSelect({
			filter : true,
			single : true,
			 maxHeight: 250,
			placeholder : "Woman Size",
			position : {
				my : 'center',
				at : 'center'

			// only include the "of" property if you want to position
			// the menu against an element other than the button.
			// multiselect automatically sets "of" unless you explictly
			// pass in a value.
			}
		});
		
		 $(document.getElementById('#womansize')).multipleSelect('uncheckAll');
		 $(".ms-search").css("width","100%");
}


function populateCountry()
{
	$.ajax({
		type : "POST",
		dataType : 'json',
		async: false,
		data: {
			"requestType" : "getCountry"
			},
		url : "../PeopleServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if(data.msg == "Session Expired"){
				document.location.href="./SessionExpiredLogout.html";
			}
			var countryList = data.msg.list;
			document.getElementById('country').innerHTML = "";
			for(var i =0; i< countryList.length ; i++)
				{
					var option = document.createElement('option');
					option.innerHTML = countryList[i].name;
					option.setAttribute("value", countryList[i].name);
					option.setAttribute("id", countryList[i].id);
					document.getElementById('country').appendChild(option);
				}
			
			
			
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			//
		}
	});

}

function editPeople(peopleIdDB)
{
	if(peopleIdDB != 0)
		peopleId = peopleIdDB;
	createPeople1(1);
}

function peopleProfile(PeopleIdDB)
{

	peopleId = PeopleIdDB;
	showDBAndPageTitleOnTopOfReports("People","People Profile","peopleList()");
	$("#data").load("peopleProfile.html",function(){
		$('.wbDatePicker').datepickerWB({
			autoclose: true
		});
		$('#loaderdiv').show();
		$.ajax({
			type : "POST",
			dataType : 'json',
			async : false,
			data : {
				"requestType" : "getPeopleDetails",
				"peopleId"   : peopleId
			},

			url : "../PeopleServlet",
			headers : {
				"cache-control" : "no-cache"
			},
			success : function(data, textStatus) {
				if (data.msg == "Session Expired") {
					document.location.href = "./SessionExpiredLogout.html";
				}
				
					{
						
						document.getElementById('zipProfile').innerHTML = zipPeople +":";
						document.getElementById('stateProfile').innerHTML =  statePeople +":";
						document.getElementById('firstname').innerHTML = data.msg.firstname;
						document.getElementById('assignedterr').innerHTML = data.msg.terrname;
						document.getElementById('lastname').innerHTML = data.msg.lastname;
						document.getElementById('employee').innerHTML = data.msg.employee;
						document.getElementById('title').innerHTML = data.msg.title;
						document.getElementById('country').innerHTML = data.msg.country;
						document.getElementById('email').innerHTML = data.msg.email;
						document.getElementById('status').innerHTML = data.msg.status;
						document.getElementById('psnid').innerHTML = data.msg.psnid;
						var size = "";
						if((data.msg.mensize == null || data.msg.mensize == "") && (data.msg.womansize == null || data.msg.womansize == ""))
								size = "";
						else if((data.msg.mensize == null || data.msg.mensize == "") && data.msg.womansize != null && data.msg.womansize != "")
								size = data.msg.womansize+"(woman)";
						else if((data.msg.mensize != null && data.msg.mensize != "") && (data.msg.womansize == null || data.msg.womansize == ""))
							size = data.msg.mensize+"(man)";
						else
							size = data.msg.mensize+"(man) / "+data.msg.womansize+"(woman)";
						
						document.getElementById('distmngr').innerHTML = data.msg.distmngr;
						document.getElementById('nationalmngr').innerHTML = data.msg.nationalmngr;
						document.getElementById('shirtsize').innerHTML = size;
						document.getElementById('phone').innerHTML = data.msg.contactphone;
						document.getElementById('adress').innerHTML = data.msg.address;
						document.getElementById('adress2').innerHTML = data.msg.address2;
						document.getElementById('city').innerHTML = data.msg.city;
						document.getElementById('stateprov').innerHTML = data.msg.stateAbrr;
						document.getElementById('zipcode').innerHTML = data.msg.zipcode;
						document.getElementById('assignedon').innerHTML = data.msg.updateddate;
						document.getElementById('createdby').innerHTML = data.msg.createdby;
						document.getElementById('nofostores').innerHTML = data.msg.nofostores;
						document.getElementById('stateterr').innerHTML = data.msg.stateterr;
						document.getElementById('pcountry').innerHTML = data.msg.country;
						
						
						$('#loaderdiv').hide();
					}
				
			},
			error : function(xhr, textStatus, errorThrown) {
				save = "false";
				errorMessage = "Unable to save Dashboard";

			}
		});
		$('#loaderdiv').hide();
		// callTemplateList();	
		});
}

function onPeopleSearch(){
	setSearchParamPeople();
	populatePeopleList();
}

function authMethod(){
	if(document.getElementById("authY").checked == true){
		document.getElementById('pwd').style.display = 'block';
		document.getElementById('src').style.display = 'none';
	}
	if(document.getElementById("authN").checked == true){
		document.getElementById('pwd').style.display = 'none';
		document.getElementById('src').style.display = 'block';
		
	}
}

function onPeopleDownload(){
	setSearchParamPeople();
	downloadPeopleList1();
}
