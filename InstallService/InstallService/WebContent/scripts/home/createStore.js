var heading = "";
var subheading ="";
var actionStore = "save";
var editStoreId = "";
var count = 0;
var countI = 0;
var interactiveList;

function storeCreate(){
	
	$('#loaderdiv').show();
	$("#data").empty();
	$("#data").load("create_store.html",function()
	{
	
		actionStore = "save";
		heading = document.getElementById('createStore');
		subheading = document.getElementById('createStoreSubHeading');
		heading.innerHTML = "Create Store";
		subheading.innerHTML = "New Store Info";
		showDBAndPageTitleOnTopOfReports("Stores","Create Store","showStoreList()");
		$(".numbersOnly").keypress(function (e) {
			   
		      //if the letter is not digit then display error and don't type anything
		      if (e.which != 8 && e.which != 0 && (e.which < 48 || e.which > 57)) {
		         //display error message
		        return false;
		     }
		    });
		$('.phone').mask('(000)-000-0000');
	 });
	setTimeout(function(){ 	document.getElementById('zipLabel').innerHTML =  "<label class=\"nonmandatory\" >*</label> " +zipVal+":";
	document.getElementById('stateLabel').innerHTML = "<label class=\"mandatory\" >*</label> " +stateVal+":"; }, 5000);
	loadCreateStoreSearchTypes();	

}

function isNumber(evt) {
	//alert(format);
    evt = (evt) ? evt : window.event;
    var charCode = (evt.which) ? evt.which : evt.keyCode;
    if(format == "Number"){
    if ((charCode > 31 && (charCode < 48 || charCode > 57))) {
        return false;
    }
    }
    return true;
}

function onlyNumbersWithDot(e) {           
    var charCode;
    if (e.keyCode > 0) {
        charCode = e.which || e.keyCode;
    }
    else if (typeof (e.charCode) != "undefined") {
        charCode = e.which || e.keyCode;
    }
    if (charCode == 46)
        return true
    if (charCode > 31 && (charCode < 48 || charCode > 57))
        return false;
    return true;
}


function loadEditStoreSearchTypes(merchantAssociation,stateName,territory, storeType)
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
			loadDropDownCreateStoreList('merchantAssociation',data.merchantList.merchantList);
			loadDropDownCreateStoreList('stateOrProv',data.stateabbrList.stateabbrList);
			loadDropDownCreateStoreList('territory',data.territoryList.territoryList);
            loadDropDownForStoreType();
			//interactiveList = data.interactiveList.interactiveList;
		//	alert("interactive1" + JSON.stringify(interactiveList));
			var selectedArray = [];
			selectedArray.push(merchantAssociation);
			$("#merchantAssociation").multipleSelect("setSelects",selectedArray);
			
			
			var selectedArray = [];
			selectedArray.push(stateName);
			$("#stateOrProv").multipleSelect("setSelects",selectedArray);
			
			var selectedArray = [];
			selectedArray.push(territory);
			$("#territory").multipleSelect("setSelects",selectedArray);
			
			var selectedArray = [];
			selectedArray.push(storeType);
			$("#storeTypeDropDown").multipleSelect("setSelects",selectedArray);
			
		
			$('#loaderdiv').hide();
			
		},
		error : function(xhr, textStatus, errorThrown) {
			jAlert('Unable to load data', 'Error');
			$('#loaderdiv').hide();
			
		}
	});
	
}

function interactiveDrop(stId){
	$('#loaderdiv').show();
	$.ajax({
		type : "POST",
		dataType : 'json',
		url : "../CreateStoreServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "getInteractiveDropDown",
			   "id": stId
			  },
		success : function(data, textStatus) 
		{
			interactiveList = data.interactiveList.interactiveList;
			$('#loaderdiv').hide();
			
		},
		error : function(xhr, textStatus, errorThrown) {
			jAlert('Unable to load data', 'Error');
			$('#loaderdiv').hide();
			
		}
	});
}


function loadCreateStoreSearchTypes()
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
			loadDropDownCreateStoreList('merchantAssociation',data.merchantList.merchantList);
			loadDropDownCreateStoreList('stateOrProv',data.stateabbrList.stateabbrList);
			loadDropDownCreateStoreList('territory',data.territoryList.territoryList);
            loadDropDownForStoreType();

			if(format == "Text")
			{
				document.getElementById('position').style.display = "none";
			}

			$('#loaderdiv').hide();
			
		},
		error : function(xhr, textStatus, errorThrown) {
			jAlert('Unable to load data', 'Error');
			$('#loaderdiv').hide();
			
		}
	});
}

function loadDropDownCreateStoreList(dropDownType,listValues){
	$('#loaderdiv').show();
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
	
	if(dropDownType == 'terDropDown')
	{
		placeholder =  'Territory';
	}else if(dropDownType == 'repDropDown')
	{
		placeholder =  'Rep';
	}else if(dropDownType == 'merchantAssociation')
	{
		placeholder =  'Merchant Association';
	}else if(dropDownType == 'stateOrProv')
	{
		placeholder =  'State/Province';
	}else if(dropDownType == 'territory')
	{
		placeholder =  'Territory';
	}
	else if(dropDownType == 'dropId')
	{
		placeholder =  'Interactive';
	}
	else if(dropDownType == 'platList')
	{
		placeholder =  'Platform';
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
	
	$('#loaderdiv').hide();
}

function loadDropDownForStoreType(){
    $('#loaderdiv').show();
    var elm = document.getElementById("storeTypeDropDown");
    $(elm).empty();
    var selectOption = document.createElement("OPTION");
    selectOption.setAttribute("value", "");
    selectOption.innerHTML = "All";
    
    var placeholder = "SELECT";
    
    var option = document.createElement("OPTION");
    option.setAttribute("value", "REMOTE");
    option.innerHTML = "REMOTE";
    elm.appendChild(option);
    
    var option1 = document.createElement("OPTION");
    option1.setAttribute("value", "MERCHANDISED");
    option1.setAttribute("selected", "selected");
    option1.innerHTML = "MERCHANDISED";
    elm.appendChild(option1);
    
    var option2 = document.createElement("OPTION");
    option2.setAttribute("value", "NON-MERCH");
    option2.innerHTML = "NON-MERCH";
    elm.appendChild(option2);
    
    $(document.getElementById("storeTypeDropDown")).multipleSelect({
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
   // $(document.getElementById("storeTypeDropDown")).multipleSelect('uncheckAll');
    $(".ms-search").css("width","100%"); 
    
    $('#loaderdiv').hide();
    
}

function loadDropDownInteractiveList(dropDownType,listValues){
	$('#loaderdiv').show();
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
	if(dropDownType == 'dropId')
	{
		placeholder =  'Interactive';
	}
	
	$(document.getElementById(elm)).multipleSelect({
        filter: true,
        selectAll: false,
        allSelected: false,
        maxHeight: 250,
        single: true,
        placeholder:  placeholder,
        position: {
            my: 'center',
            at: 'center'
            
         }
    });
	$(document.getElementById(elm)).multipleSelect('uncheckAll');
	$(".ms-search").css("width","100%"); 
	
	$('#loaderdiv').hide();	
}

function saveStore(){
	$('#loaderdiv').show();
	//alert(document.getElementById('merchantAssociation').value);
	var merchantAssociation = document.getElementById('merchantAssociation').value;
//	alert(merchantAssociation);
	var storeNumber = document.getElementById('storeNumber').value;
	var storeName = document.getElementById('storeName').value;
	var address = document.getElementById('address').value;
	var address2 = document.getElementById('address2').value;
	
	var latitude = document.getElementById('latitude').value;
	var longitude = document.getElementById('longitude').value;
    var storeType = document.getElementById('storeTypeDropDown').value;
    
	
	if(address2 == null  && address2 == undefined|| address2.toLowerCase() == "undefined"){
		address2 = "";
	}
	if(latitude == null  && latitude == undefined|| latitude.toLowerCase() == "undefined"){
		latitude = "";
	}
	if(longitude == null  && longitude == undefined|| longitude.toLowerCase() == "undefined"){
		longitude = "";
	}
	
	var stateOrProv = document.getElementById('stateOrProv').value;
	var zipCode = document.getElementById('zipCode').value;
	var phone = document.getElementById('phone').value;
	if(phone != null && phone != undefined)
	{
		phone =phone.replace("(", ""); 
		phone =phone.replace(")", "");
	}
	var storeRating = document.getElementById('storeRating').value;
	var city = document.getElementById('city').value;
	var territory = document.getElementById('territory').value;
	//alert ("merchantAssociation---" + merchantAssociation);
	if(territory != null && territory.trim().length != "" && territory != undefined)
		{
		if(stateOrProv != null && stateOrProv.trim().length != "" && stateOrProv != undefined)
			{
			if(merchantAssociation != null && merchantAssociation.trim().length != "" && merchantAssociation != undefined)
			{
		if(storeNumber != null && storeNumber.trim().length != "" && storeNumber != undefined)
		{
			
			if(storeName != null && storeName.trim().length != "" && storeName != undefined)
			{
				if(city != null && city.trim().length != "" && city != undefined)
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
							   "action" : actionStore,
							   "merchantAssociation" :encodeURIComponent(merchantAssociation),
							   "storeNumber" : encodeURIComponent(storeNumber),
							   "storeName" : encodeURIComponent(storeName),
							   "address" : encodeURIComponent(address),
							   "address2" : encodeURIComponent(address2),
							   "latitude" : encodeURIComponent(latitude),
							   "longitude" : encodeURIComponent(longitude),
							   "stateOrProv" : encodeURIComponent(stateOrProv),
							   "zipCode" : encodeURIComponent(zipCode),
							    "phone" : encodeURIComponent(phone),
							   "storeRating" : encodeURIComponent(storeRating),
							   "city":encodeURIComponent(city),
							   "territory":encodeURIComponent(territory),
							   "editStoreId": editStoreId,
                               "storeType":encodeURIComponent(storeType)

							 },
							 success : function(data, textStatus) 
								{
									
								 if(actionStore == "save"){
									// jAlert('Store Saved', 'Success');
									// editTraits(data);
									 assignProjects(merchantAssociation,data.storeId);
								 }else if(actionStore == "edit"){
									 //jAlert('Store Edited', 'Success');
									 editTraits(editStoreId);
								 	//showStoreList();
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
					
					}else
					{
							alert('Please enter city');
							$('#loaderdiv').hide();
					}
				
				}else
				{
						alert('Please enter store name');
						$('#loaderdiv').hide();
				}
			}else
			{
				alert('Please enter store number');
				$('#loaderdiv').hide();
			}
	}else
			{
				alert('Please select merchant association');
				$('#loaderdiv').hide();
			}
			}else
			{
				alert('Please select state/prov ');
				$('#loaderdiv').hide();
			}
		}else
		{
			alert('Please select Territory ');
			$('#loaderdiv').hide();
			}
		}

function setAction(stID){
	if (arguments.callee.caller.name == 'editStore'){
		actionStore = "edit";
		editStoreId = stID;
	}
	saveStore();
	
}		

function editTraits(traitId){
	 editStoreTraits(traitId);
	 editGeoTraits(traitId);
}
	
function editStoreTraits(traitId){
		$('#loaderdiv').show();
		$("#data").empty();
		$("#data").load("addStoreTraits.html",function()
		{
			$('.wbDatePicker').datepickerWB({
				autoclose: true,
				format: 'mm/dd/yy',
			});
			showDBAndPageTitleOnTopOfReports("Stores","Edit Store Traits","showStoreList()");
		//	showThirdDBAndPageTitleOnTopOfReports("Stores","","Completed Project Survey","showStoreList()","");
			
			$.ajax({
				type : "POST",
				dataType : 'json',
				url : "../CreateStoreServlet",
				headers : {
					"cache-control" : "no-cache"
				},
				 data: {
					   "action" : "getstoreTraitsInfo",
					   "storeId" : traitId
					  
					  },
				success : function(data, textStatus) 
				{
					
					/* $('#storeTraits_table').dataTable().fnDestroy();
					 var elm = document.getElementById('tableBody1');*/
					// $(elm).empty();
					 if(data.traitsStoreList != null)
					 {
						 loadStoreTraits(data.traitsStoreList.traitsStoreList,'divAddStoreTraits');
					 }
					 else{
						 count = 0;
					 }
					
					 
					$('#loaderdiv').hide();
				},
				error : function(xhr, textStatus, errorThrown) {
					jAlert('Unable to load data', 'Error');
					$('#loaderdiv').hide();
					
				}
			});
			
		
			$('#loaderdiv').hide();
			
			
			});
		
	
}

function loadStoreTraits(storesList,body)
{
	//alert("loadStoreTraitsTableInStoreView---- " + JSON.stringify(storesList));
	$('#loaderdiv').show();
	count = 0;
	var elm = document.getElementById(body);
	$(elm).empty();
	if(storesList != null)
	{
		for(var i = 0; storesList.length && storesList[i]; i++)
		{
			
			var categoryId = "category"+i;
			var valueId = "value"+i;
			$(elm).append("<tr style=\"height: 50px;\"><td width='40%'> <label id="+categoryId+" class=\"subHeading\">"+storesList[i].traitName+"</label></td><td width='10%'><label>:</label></td><td><input id = "+valueId+" type='text' class='textBox' style='width: 400px' value='"+storesList[i].traitType+"'></td><td class='tblTd'><img id='view_"+storesList[i].name+"' alt='Edit' src='../images/home/delete_icon.jpg' height='' width='20px' style='cursor:pointer; margin-left: 4px;' onclick=\"traitDelete('"+storesList[i].id+"','"+storesList[i].traitName+"')\" /></td></tr>");
			++count;
		}
	}
	$('#loaderdiv').hide();
}

function traitDelete(id,name){
	$('#loaderdiv').show();
	if (name == undefined){
		$.ajax({
			type : "POST",
			dataType : 'json',
			async : true,
			url : "../CreateStoreServlet",
			headers : {
				"cache-control" : "no-cache"
			},
			 data: {
				   "action" : "deleteTrait",
				   "delstoreId" : editStoreId,
				   "id" : id
				   },
			success : function(data, textStatus) 
			{
			
				editTraits(editStoreId);
			
			},
			error : function(xhr, textStatus, errorThrown) {

				jAlert('Unable to load data', 'Error');
				$('#loaderdiv').hide();
				
			}
		});
	}
	
	else{
	jConfirm('Are you sure you want to remove ' +name +' ?', 'Confirm Trait Delete', function(r) {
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
				   "action" : "deleteTrait",
				   "delstoreId" : editStoreId,
				   "id" : id
				   },
			success : function(data, textStatus) 
			{
			
				editTraits(editStoreId);
			
			},
			error : function(xhr, textStatus, errorThrown) {

				jAlert('Unable to load data', 'Error');
				$('#loaderdiv').hide();
				
			}
		});
	}
	
	});
	}
	$('#loaderdiv').hide();
}

function editGeoTraits(traitId){
	
		//alert("in geo ---" + traitId);

		$('#loaderdiv').show();
			
			$.ajax({
				type : "POST",
				dataType : 'json',
				url : "../CreateStoreServlet",
				headers : {
					"cache-control" : "no-cache"
				},
				 data: {
					   "action" : "getstoreGeoTraitsInfo",
					   "storeId" : traitId
					  
					  },
				success : function(data, textStatus) 
				{
					 if(data.geoTraitsStoreList != null)
					 {
						 loadStoreGeoTraits(data.geoTraitsStoreList.geoTraitsStoreList,'divAddGeoStoreTraits');
					 }
					 else{
						 countG = 0;
					 }
			
					 
					$('#loaderdiv').hide();
				},
				error : function(xhr, textStatus, errorThrown) {
					jAlert('Unable to load data', 'Error');
					$('#loaderdiv').hide();
					
				}
			});
			
		
			$('#loaderdiv').hide();
			
			
			
		
	
}

function loadStoreGeoTraits(storesList,body){
	//alert("loadStoreTraitsTableInStoreView---- " + JSON.stringify(storesList));
	$('#loaderdiv').show();
	countG = 0;
	var elm = document.getElementById(body);
	$(elm).empty();
	if(storesList != null)
	{
		for(var i = 0; storesList.length && storesList[i]; i++)
		{
			
			var categoryId = "categoryGeo"+i;
			var valueId = "valueGeo"+i;
			$(elm).append("<tr style=\"height: 50px;\"><td width='40%'> <label id="+categoryId+" class=\"subHeading\">"+storesList[i].traitName+"</label></td><td width='10%'><label>:</label></td><td><input id = "+valueId+" type='text' class='textBox' style='width: 400px' value='"+storesList[i].traitType+"'></td><td class='tblTd'><img id='view_"+storesList[i].name+"' alt='Edit' src='../images/home/delete_icon.jpg' height='' width='20px' style='cursor:pointer; margin-left: 4px;' onclick=\"geotraitDelete('"+storesList[i].id+"','"+storesList[i].traitName+"')\" /></td></tr>");
			++countG;
		}
	}
	$('#loaderdiv').hide();
}


function geotraitDelete(id,name){
	$('#loaderdiv').show();
	if (name == undefined){
		$.ajax({
			type : "POST",
			dataType : 'json',
			async : true,
			url : "../CreateStoreServlet",
			headers : {
				"cache-control" : "no-cache"
			},
			 data: {
				   "action" : "deleteGeoTrait",
				   "delstoreId" : editStoreId,
				   "id" : id
				   },
			success : function(data, textStatus) 
			{
			
				editTraits(editStoreId);
			
			},
			error : function(xhr, textStatus, errorThrown) {

				jAlert('Unable to load data', 'Error');
				$('#loaderdiv').hide();
				
			}
		});
	}else{
	jConfirm('Are you sure you want to remove ' +name +' ?', 'Confirm Geographical Trait Delete', function(r) {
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
				   "action" : "deleteGeoTrait",
				   "delstoreId" : editStoreId,
				   "id" : id
				   },
			success : function(data, textStatus) 
			{
			
				editTraits(editStoreId);
			
			},
			error : function(xhr, textStatus, errorThrown) {

				jAlert('Unable to load data', 'Error');
				$('#loaderdiv').hide();
				
			}
		});
	}
	
	});
	}
	$('#loaderdiv').hide();
}

function saveTraits(){
		
	var catArray = [];
	var valArray = [];
	var catGArray = [];
	var valGArray = [];
	//
	for( var i = 0; i < count; i++ ) {
		var temp = document.getElementById("category" + i).textContent;
		if(temp)
			catArray[i] = temp ;
		else
			catArray[i] = document.getElementById("category" + i).value;	
		valArray[i] = document.getElementById("value" + i).value ;
	}
	
	for( var j = 0; j < countG; j++ ) {
		var tempGeo = document.getElementById("categoryGeo" + j).textContent;
		if(tempGeo)
			catGArray[j] = tempGeo ;
		else{
			catGArray[j] = document.getElementById("categoryGeo" + j).value;
		}
		valGArray[j] = document.getElementById("valueGeo" + j).value ;
	}
	//alert("catArray: " + catArray);
	//alert("valArray: " + valArray);
	if(count > 0){
	$('#loaderdiv').show();	
			$.ajax({
				type : "POST",
				dataType : 'json',
				url : "../CreateStoreServlet",
				headers : {
					"cache-control" : "no-cache"
				},
				 data: {
					   "action" : "editStoreTraits",
					   "storeId" : editStoreId,
					   "count": count,
					   catArray : catArray,
					   valArray : valArray
					  
					  },
				success : function(data, textStatus) 
				{},
				error : function(xhr, textStatus, errorThrown) {
					jAlert('Unable to load data', 'Error');
					$('#loaderdiv').hide();
					
				}
			});
	}
	
	if(countG > 0){
		$('#loaderdiv').show();	
				$.ajax({
					type : "POST",
					dataType : 'json',
					url : "../CreateStoreServlet",
					headers : {
						"cache-control" : "no-cache"
					},
					 data: {
						   "action" : "editStoreGeoTraits",
						   "storeId" : editStoreId,
						   "count": countG,
						   catGArray : catGArray,
						   valGArray : valGArray
						  
						  },
					success : function(data, textStatus) 
					{},
					error : function(xhr, textStatus, errorThrown) {
						jAlert('Unable to load data', 'Error');
						$('#loaderdiv').hide();
						
					}
				});
		}
			$('#loaderdiv').hide();
			//showStoreList();
			editInt();
	
}
		
function editInt(){

	if(format == "Number"){
		
		editInteractive();
	}
	else{
		
		editInteractiveCA();
	}
	
}
function sleep(milliseconds) {
	  var start = new Date().getTime();
	  for (var i = 0; i < 1e7; i++) {
	    if ((new Date().getTime() - start) > milliseconds){
	      break;
	    }
	  }
	}

function cancelShow(){
	sleep(3000);
	showStoreList();
}

	function editInteractive(){
		$('#loaderdiv').show();
		$("#data").empty();
		$("#data").load("addStoreInteractives.html",function()
		{
			$('.wbDatePicker').datepickerWB({
				autoclose: true,
				format: 'mm/dd/yy',
			});
			showDBAndPageTitleOnTopOfReports("Stores","Edit Store Traits","showStoreList()");
		
			$.ajax({
				type : "POST",
				dataType : 'json',
				url : "../CreateStoreServlet",
				headers : {
					"cache-control" : "no-cache"
				},
				 data: {
					   "action" : "getStoreInteractiveTraitsInfo",
					   "storeId" : editStoreId
					  
					  },
				success : function(data, textStatus) 
				{
					//alert(JSON.stringify(data.intTraitsStoreList.intTraitsStoreList));
					 if(data.intTraitsStoreList != null)
					 {
						 loadStoreIntTraits(data.intTraitsStoreList.intTraitsStoreList,'tableBody');
					 }
					 else{
						 countI = 0;
					 }
					
					 
					$('#loaderdiv').hide();
				},
				error : function(xhr, textStatus, errorThrown) {
					jAlert('Unable to load data', 'Error');
					$('#loaderdiv').hide();
					
				}
			});
			
		
			$('#loaderdiv').hide();
			
			
			});
		
	
}
	function editInteractiveCA(){

		$('#loaderdiv').show();
		$("#data").empty();
		$("#data").load("addStoreInteractiveCA.html",function()
		{
			$('.wbDatePicker').datepickerWB({
				autoclose: true,
				format: 'mm/dd/yy',
			});
			showDBAndPageTitleOnTopOfReports("Stores","Edit Store Traits","showStoreList()");
		
			$.ajax({
				type : "POST",
				dataType : 'json',
				url : "../CreateStoreServlet",
				headers : {
					"cache-control" : "no-cache"
				},
				 data: {
					   "action" : "getStoreInteractiveTraitsInfo",
					   "storeId" : editStoreId
					  
					  },
				success : function(data, textStatus) 
				{
					
					 if(data.intTraitsStoreList != null)
					 {
						 loadStoreIntTraitsCA(data.intTraitsStoreList.intTraitsStoreList,'tableBody');
						 $('#table_id_ca').DataTable({
							     "scrollX": true,
							     "searching": false,
							    "iDisplayLength":10,
							    "fnDrawCallback": function () {
							    	$(".dataTables_scrollBody table").find('#thead').css();
							    }
						 });
					 }
					 else{
						 countI = 0;
					 }
					
					 
					$('#loaderdiv').hide();
				},
				error : function(xhr, textStatus, errorThrown) {
					jAlert('Unable to load data', 'Error');
					$('#loaderdiv').hide();
					
				}
			});
			
		
			$('#loaderdiv').hide();
			
			
			});
		
	

	}
	function loadStoreIntTraitsCA(storesList,tbody)
	{
		$('#loaderdiv').show();
		countI = 0;
		var flag = "edit";
		var elm = document.getElementById(tbody);
		$(elm).empty();
		if(storesList != null)
		{
			for(var i = 0; storesList.length && storesList[i]; i++)
			{
				var nameId = "nameId"+i;
				var conNmId = "conNmId"+i;
				var fixNoId = "fixNoId"+i;
				var fixNmId = "fixNmId"+i;
				var conNoId = "conNoId"+i;
				var commentId = "commentId"+i;
				var dateId = "dateId"+i;
				var macId = "macId"+i;
				var ipId = "ipId"+i;
				var notesId = "notesId"+i;
				var sysId = "sysId"+i;
				var langId = "langId"+i;
				var hwId = "hwId"+i;
				var firmId = "firmId"+i;
				var natId = "natId"+i;
				var ids = "ids"+i;
				var intId = "intId"+i;
				var flagId = "flag" + i;
					$(elm).append("<tr class='odd gradeX tblTr' style='width:100%'><td id="+flagId+" style='display: none;'>"+flag+"</td><td id="+ids+" style='display: none;'>"+storesList[i].id+"</td><td id="+intId+" style='display: none;'>"+storesList[i].intId+"</td><td class='tblTd'><img id='view_"+storesList[i].name+"' alt='Edit' src='../images/home/delete_icon.jpg' height='' width='20px' style='cursor:pointer; margin-left: 4px;' onclick=\"intDelete('"+storesList[i].id+"','"+storesList[i].intName+"','"+storesList[i].intId+"','"+editStoreId+"')\" /></td><td id="+nameId+" class='tblTd'>"+storesList[i].intName+"</td> <td class='tblTd'><input id="+conNmId+" type='text' class='textBox' onchange='saveEnableCA()' style='width: 154px' value='"+storesList[i].conSerName+"' ></td> <td class='tblTd'><input id="+conNoId+" type='text' class='textBox' onchange='saveEnableCA()' style='width: 154px' value='"+storesList[i].conSerNo+"' ></td> <td class='tblTd'><input id="+fixNoId+" type='text' class='textBox' onchange='saveEnableCA()' style='width: 154px' value='"+storesList[i].fixSerNo+"'></td><td class='tblTd'><input id="+commentId+" type='text' class='textBox' onchange='saveEnableCA()' style='width: 154px' value='"+storesList[i].comment+"' ></td><td class='tblTd'><input id="+dateId+" type='text' class='wbDatePicker' readonly onchange='saveEnableCA()' style='width: 154px;background-color: white' value="+storesList[i].installDate+" ></td><td class='tblTd'><input id="+langId+" type='text' class='textBox' onchange='saveEnableCA()' style='width: 154px' value='"+storesList[i].language+"' ></td><td class='tblTd'><input id="+hwId+" type='text' class='textBox' onchange='saveEnableCA()' style='width: 154px' value='"+storesList[i].hardwired+"' ></td><td class='tblTd'><input id="+sysId+" type='text' class='textBox' onchange='saveEnableCA()' style='width: 154px' value='"+storesList[i].system+"' ></td><td class='tblTd'><input id="+macId+" type='text' class='textBox' onchange='saveEnableCA()' style='width: 154px' value='"+storesList[i].mac+"' ></td><td class='tblTd'><input id="+ipId+" type='text' class='textBox' onchange='saveEnableCA()' style='width: 154px' value='"+storesList[i].ip+"' ></td><td class='tblTd'><input id="+firmId+" type='text' class='textBox' onchange='saveEnableCA()' style='width: 154px' value='"+storesList[i].firmware+"' ></td><td class='tblTd'><input id="+notesId+" type='text' class='textBox' onchange='saveEnableCA()' style='width: 154px' value='"+storesList[i].notes+"' ></td><td class='tblTd'><input id="+natId+" type='text' class='textBox' onchange='saveEnableCA()' style='width: 154px' value='"+storesList[i].nat+"' ></td></tr>");
					++countI;	
				
				
				/*if(storesList[i].installDate){
					document.getElementById(dateId).datepickerWB("setDate", storesList[i].installDate);
				}*/
			}
			$('.wbDatePicker').datepickerWB({
				autoclose: true,
				format: 'mm/dd/yy',
			});
		}
		
		$('#loaderdiv').hide();
	}
	
	function loadStoreIntTraits(storesList,tbody)
	{
		var flag = "edit";
		$('#loaderdiv').show();
		countI = 0;
		var elm = document.getElementById(tbody);
		$(elm).empty();
		if(storesList != null)
		{
			for(var i = 0; storesList.length && storesList[i]; i++)
			{
				var nameId = "nameId"+i;
				var conNmId = "conNmId"+i;
				var fixNoId = "fixNoId"+i;
				var fixNmId = "fixNmId"+i;
				var conNoId = "conNoId"+i;
				var commentId = "commentId"+i;
				var dateId = "dateId"+i;
				var ids = "ids"+i;
				var intId = "intId"+i;
				var flagId = "flag" + i;
				$(elm).append("<tr class='odd gradeX tblTr' style='width:100%'><td id="+flagId+" style='display: none;'>"+flag+"</td><td id="+ids+" style='display: none;'>"+storesList[i].id+"</td><td id="+intId+" style='display: none;'>"+storesList[i].intId+"</td><td class='tblTd'><img id='view_"+storesList[i].name+"' alt='Edit' src='../images/home/delete_icon.jpg' height='' width='20px' style='cursor:pointer; margin-left: 4px;' onclick=\"intDelete('"+storesList[i].id+"','"+storesList[i].intName+"','"+storesList[i].intId+"','"+editStoreId+"')\" /></td><td id="+nameId+" class='tblTd'>"+storesList[i].intName+"</td> <td class='tblTd'><input id="+conNmId+" type='text' class='textBox' onchange='saveEnable()' style='width: 154px' value='"+storesList[i].conSerName+"' ></td> <td class='tblTd'><input id="+conNoId+" type='text' class='textBox' onchange='saveEnable()' style='width: 154px' value='"+storesList[i].conSerNo+"' ></td> <td class='tblTd'><input id="+fixNoId+" type='text' class='textBox' onchange='saveEnable()' style='width: 154px' value='"+storesList[i].fixSerNo+"'></td><td class='tblTd'><input id="+commentId+" type='text' class='textBox' onchange='saveEnable()' style='width: 154px' value='"+storesList[i].comment+"' ></td><td class='tblTd'><input id="+dateId+" type='text' class='wbDatePicker'  onchange='saveEnable()' readonly style='width: 154px;background-color: white' value="+storesList[i].installDate+" ></td></tr>");
				++countI;
				
			}
			$('.wbDatePicker').datepickerWB({
				autoclose: true,
				format: 'mm/dd/yy',
			});
		}
		
		$('#loaderdiv').hide();
	}
	
	function saveEnable(){
		var id = document.getElementById('intBtn');
		//alert(id);
		id.disabled = false;
	}
	function saveEnableCA(){
		var id = document.getElementById('intBtnCA');
		//alert(id);
		id.disabled = false;
	}
	function intDelete(id,name,intId,delStoreId){
		$('#loaderdiv').show();
		if( name == undefined){
			$.ajax({
				type : "POST",
				dataType : 'json',
				async : true,
				url : "../CreateStoreServlet",
				headers : {
					"cache-control" : "no-cache"
				},
				 data: {
					   "action" : "deleteInteractive",
					   "delstoreId" : delStoreId,
					   "id" : id,
					   "interactiveId" : intId
				     },
				success : function(data, textStatus) 
				{
				
					if(format == "Text"){
						editInteractiveCA();
					}else{
						editInteractive();
					}
					$('#loaderdiv').hide();
				
				},
				error : function(xhr, textStatus, errorThrown) {

					jAlert('Unable to load data', 'Error');
					$('#loaderdiv').hide();
					
				}
			});
		}else{
		jConfirm('Are you sure you want to remove ' +name +' ?', 'Confirm Interactive Delete', function(r) {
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
					   "action" : "deleteInteractive",
					   "delstoreId" : delStoreId,
					   "id" : id,
					   "interactiveId" : intId
				     },
				success : function(data, textStatus) 
				{
				
					if(format == "Text"){
						editInteractiveCA();
					}else{
						editInteractive();
					}
					$('#loaderdiv').hide();
				
				},
				error : function(xhr, textStatus, errorThrown) {

					jAlert('Unable to load data', 'Error');
					$('#loaderdiv').hide();
					
				}
			});
		}
		
		});
	}
		$('#loaderdiv').hide();
		

	}
	
	function saveInteractiveTraits(){
		
		var nameArray = [];
		var conNmArray = [];
		var fixNoArray = [];
		var fixNmArray = [];
		var conNoArray = [];
		var commentArray = [];
		var dateArray = [];
		var langArray = [];
		var hwArray = [];
		var sysArray = [];
		var macArray = [];
		var ipArray = [];
		var firmArray = [];
		var noteArray = [];
		var natArray = [];
		var ids = [];
		var flag = [];
		var drop = [];
		
		for( var i = 0; i < countI; i++ ) {
			var temp = document.getElementById("dropId"+ i);;
			if(temp)
				drop[i] = temp.options[temp.selectedIndex].text ;
			else
				drop[i] = 0;	
			flag[i] = document.getElementById("flag" + i).innerHTML ;
			nameArray[i] = document.getElementById("nameId" + i).innerHTML ;
			conNmArray[i] = document.getElementById("conNmId" + i).value ;
			fixNoArray[i] = document.getElementById("fixNoId" + i).value ;
		//	fixNmArray[i] = document.getElementById("fixNmId" + i).innerHTML ;
			conNoArray[i] = document.getElementById("conNoId" + i).value ;
			commentArray[i] = document.getElementById("commentId" + i).value ;
			ids[i] = document.getElementById("ids" + i).innerHTML ;
			dateArray[i] = document.getElementById("dateId" + i).value ;
			if(format == "Text"){
		//	 for canada specific interactives only 
				langArray[i] = document.getElementById("langId"+i).value ;
				hwArray[i] = document.getElementById("hwId"+i).value ;
				sysArray[i] = document.getElementById("sysId"+i).value ;
				macArray[i] = document.getElementById("macId"+i).value ;
				ipArray[i] = document.getElementById("ipId"+i).value ;
				firmArray[i] = document.getElementById("firmId"+i).value ;
				noteArray[i] = document.getElementById("notesId"+i).value ;
				natArray[i] = document.getElementById("natId"+i).value ;
			}
			
		}
			
		//alert(JSON.stringify(ids));
			if(countI > 0){
		$('#loaderdiv').show();	
				$.ajax({
					type : "POST",
					dataType : 'json',
					url : "../CreateStoreServlet",
					headers : {
						"cache-control" : "no-cache"
					},
					 data: {
						   "action" : "editStoreInteractiveTraits",
						   "storeId" : editStoreId,
						   "count": countI,
						   flag : flag,
						   nameArray : nameArray,
						   conNmArray : conNmArray,
						   fixNoArray : fixNoArray,
						   conNoArray : conNoArray,
						   commentArray : commentArray,
						   dateArray : dateArray,
						   fixNmArray : fixNmArray,
						   langArray : langArray,
						   hwArray : hwArray,
						   sysArray : sysArray,
						   macArray : macArray,
						   ipArray : ipArray,
						   firmArray:firmArray,
						   noteArray : noteArray,
						   natArray : natArray,
						   ids : ids,
						   drop : drop
						  
						  },
					success : function(data, textStatus) 
					{},
					error : function(xhr, textStatus, errorThrown) {
					//	alert("text "+textStatus+" err "+ errorThrown);
						jAlert('Unable to load data', 'Error');
						$('#loaderdiv').hide();
						
					}
				});
		}
		
	
				$('#loaderdiv').hide();
				showStoreList();
						
	}
		
function addtrait(){
	var categoryId = "category"+count;
	var valueId = "value"+count;
	count++;
	$("#divAddStoreTraits").append('<tr style=\"height: 50px;\" valign="top"><td width=\'40%\'><input id='+categoryId+' type="text" class="textBox" style=\'width: 300px\' placeholder="Enter Store Trait Name" /><td width=\'10%\'><label>:</label></td> <td><input type="text" id = '+valueId+' class="textBox"  style=\'width: 400px\' placeholder="Enter Store Trait Value" /></td><td class=\'tblTd\'><img id=\'view_"+storesList[i].name+"\' alt=\'Edit\' src=\'../images/home/delete_icon.jpg\' height=\'\' width=\'20px\' style=\'cursor:pointer; margin-left: 4px;\' onclick="traitDelete()" /></td></tr>');
}

function addGeotrait(){
	var categoryId = "categoryGeo"+countG;
	var valueId = "valueGeo"+countG;
	countG++;
	$("#divAddGeoStoreTraits").append('<tr style=\"height: 50px;\" valign="top"><td width=\'40%\'><input id='+categoryId+' type="text" class="textBox" style=\'width: 300px\' placeholder="Enter Geographical Trait Name" /><td width=\'10%\'><label>:</label></td> <td><input type="text" id = '+valueId+' class="textBox"  style=\'width: 400px\' placeholder="Enter Geographical Trait Value" /></td><td class=\'tblTd\'><img id=\'view_"+storesList[i].name+"\' alt=\'Edit\' src=\'../images/home/delete_icon.jpg\' height=\'\' width=\'20px\' style=\'cursor:pointer; margin-left: 4px;\' onclick="geotraitDelete()" /></td></tr>');
}

function addIntTrait(){
	saveEnable();
	var i = 0;
	var flag = "add";
	var nameId = "nameId"+countI;
	var conNmId = "conNmId"+countI;
	var fixNoId = "fixNoId"+countI;
	var fixNmId = "fixNmId"+countI;
	var conNoId = "conNoId"+countI;
	var commentId = "commentId"+countI;
	var dateId = "dateId"+countI;
	var ids = "ids"+countI;
	var intId = "intId"+countI;
	var dropId = "dropId"+countI;
	var flagId = "flag" + countI;
	$('#ProjectStoreSurveyTableid').append("<tr class='odd gradeX tblTr' style='width:100%'><td id="+flagId+" style='display: none;'>"+flag+"</td><td id="+ids+" style='display: none;'></td><td id="+intId+" style='display: none;'></td><td class='tblTd'><img  alt='Edit' src='../images/home/delete_icon.jpg' height='' width='20px' style='cursor:pointer; margin-left: 4px;' onclick=\"intDelete()\" /></td><td id="+nameId+" class='tblTd'><select id="+dropId+" style=\"width: 152px;\"></td> <td class='tblTd'><input id="+conNmId+" type='text' class='textBox' style='width: 154px' ></td> <td class='tblTd'><input id="+conNoId+" type='text' class='textBox' style='width: 154px'  ></td> <td class='tblTd'><input id="+fixNoId+" type='text' class='textBox' style='width: 154px' ></td><td class='tblTd'><input id="+commentId+" type='text' class='textBox' style='width: 154px'  ></td><td class='tblTd'><input id="+dateId+" type='text' class='wbDatePicker' readonly style='width: 154px;background-color: white'  ></td></tr>");
	//alert("interactive2" + JSON.stringify(interactiveList));
	loadDropDownInteractiveList(dropId,interactiveList);
	countI++;
	$('.wbDatePicker').datepickerWB({
		autoclose: true,
		format: 'mm/dd/yy',
	});
	
}	

function addIntTraitCA(){
	saveEnableCA();
	var i = 0;
	var flag = "add";
	var nameId = "nameId"+countI;
	var conNmId = "conNmId"+countI;
	var fixNoId = "fixNoId"+countI;
	var fixNmId = "fixNmId"+countI;
	var conNoId = "conNoId"+countI;
	var commentId = "commentId"+countI;
	var dateId = "dateId"+countI;
	var macId = "macId"+countI;
	var ipId = "ipId"+countI;
	var notesId = "notesId"+countI;
	var sysId = "sysId"+countI;
	var langId = "langId"+countI;
	var hwId = "hwId"+countI;
	var firmId = "firmId"+countI;
	var natId = "natId"+countI;
	var ids = "ids"+countI;
	var intId = "intId"+countI;
	var dropId = "dropId"+countI;
	var flagId = "flag" + countI;
	$('#table_id_ca').append("<tr class='odd gradeX tblTr' style='width:100%'><td id="+flagId+" style='display: none;'>"+flag+"</td><td id="+ids+" style='display: none;'></td><td id="+intId+" style='display: none;'></td><td class='tblTd'><img  alt='Edit' src='../images/home/delete_icon.jpg' height='' width='20px' style='cursor:pointer; margin-left: 4px;' onclick=\"intDelete()\" /></td><td id="+nameId+" class='tblTd'><select id="+dropId+" style=\"width: 152px;\"></td> <td class='tblTd'><input id="+conNmId+" type='text' class='textBox' style='width: 154px' ></td> <td class='tblTd'><input id="+conNoId+" type='text' class='textBox' style='width: 154px'  ></td> <td class='tblTd'><input id="+fixNoId+" type='text' class='textBox' style='width: 154px' ></td><td class='tblTd'><input id="+commentId+" type='text' class='textBox' style='width: 154px'  ></td><td class='tblTd'><input id="+dateId+" type='text' class='wbDatePicker' readonly style='width: 154px;background-color: white'  ></td><td class='tblTd'><input id="+langId+" type='text' class='textBox' style='width: 154px'  ></td><td class='tblTd'><input id="+hwId+" type='text' class='textBox' style='width: 154px'  ></td><td class='tblTd'><input id="+sysId+" type='text' class='textBox' style='width: 154px'  ></td><td class='tblTd'><input id="+macId+" type='text' class='textBox' style='width: 154px'  ></td><td class='tblTd'><input id="+ipId+" type='text' class='textBox' style='width: 154px'  ></td><td class='tblTd'><input id="+firmId+" type='text' class='textBox' style='width: 154px'  ></td><td class='tblTd'><input id="+notesId+" type='text' class='textBox' style='width: 154px'  ></td><td class='tblTd'><input id="+natId+" type='text' class='textBox' style='width: 154px'  ></td></tr>");
	//$('#table_id_ca').append("<tr class='odd gradeX tblTr' style='width:100%'><td id="+flagId+" style='display: none;'>"+flag+"</td><td id="+ids+" style='display: none;'></td><td id="+intId+" style='display: none;'></td><td class='tblTd'><img  alt='Edit' src='../images/home/delete_icon.jpg' height='' width='20px' style='cursor:pointer; margin-left: 4px;' onclick=\"intDelete()\" /></td><td id="+nameId+" class='tblTd'><select id="+dropId+" style=\"width: 152px;\"></td> <td class='tblTd'><input id="+conNmId+" type='text' class='textBox' style='width: 154px' ></td> <td class='tblTd'><input id="+conNoId+" type='text' class='textBox' style='width: 154px'  ></td> <td class='tblTd'><input id="+fixNoId+" type='text' class='textBox' style='width: 154px' ></td><td class='tblTd'><input id="+commentId+" type='text' class='textBox' style='width: 154px'  ></td><td class='tblTd'><input id="+dateId+" type='text' class='wbDatePicker' readonly style='width: 154px;background-color: white'  ></td></tr>");
	//alert("interactive2" + JSON.stringify(interactiveList));
	loadDropDownInteractiveList(dropId,interactiveList);
	countI++;
	$('.wbDatePicker').datepickerWB({
		autoclose: true,
		format: 'mm/dd/yy',
	});
	
}
	
	
				