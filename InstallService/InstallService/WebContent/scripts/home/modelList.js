var actionModel = "save";
var modelId = "";
var platform = "";

function modelListLoad()
{
	showDBAndPageTitleOnTopOfReports("Model List","","modelListLoad()");
	$('#loaderdiv').show();
	$("#data").empty();
	
	$("#data").load("modelList.html",function(){
		
		$('.wbDatePicker').datepickerWB({
			autoclose: true,
			format: 'mm/dd/yy',
		});
		$('.content').hide();
		
		$('#model_table').dataTable().fnDestroy();
	
	});
	loadModelList();
}

function loadModelList (){

	$('#loaderdiv').show();
    $.ajax({
		type : "POST",
		dataType : 'json',
		url : "../ProductHierarchyServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		async:true,
		data: {
			   "action" : "getModelTable",
			  },
		success : function(data, textStatus) 
		{
		
			 $('#model_table').dataTable().fnDestroy();
			 var elm = document.getElementById('tableBody');
			 $(elm).empty();
			 if(data.modelTable != null)
			 {
				 loadModelTable(data.modelTable.modelTable,'tableBody');
			 }
			 
			 $('#model_table').DataTable({
				    responsive: true,
				    "bFilter": false,
				    "scrollX": true,
				    "iDisplayLength":25,
				    "aoColumnDefs": [
				                     { 'bSortable': false, 'aTargets': [ 0 ] }
				                  ],
				    "fnDrawCallback": function () {
				    	$(".dataTables_scrollBody table").find('#mthead').css({"height":"0px"});
				    }
			 });
			 
			 $("#model_table_wrapper").css({"width":"100%","margin":"5px"});
			 
			 $( "table.reference th" ).addClass( "tableHeader" );
			 $(".dataTables_scroll").css({"width":"100%"});
			 $(".dataTables_scrollBody table").find('#mthead').css({"height":"0px"});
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

function loadModelTable(modelTable,tbody)
{
	$('#loaderdiv').show();
	var elm = document.getElementById(tbody);
	$(elm).empty();
	if(modelTable != null)
	{
		for(var i = 0; modelTable.length && modelTable[i]; i++)
		{
			$(elm).append("<tr class='odd gradeX ' style='width:100%;height: 30px'><td align='center'><img id='edit_"+modelTable[i].id+"' alt='Edit' src='../images/projects/edit_icon_new.png' height='' width='' style='cursor:pointer' onclick=\"editModel('"+modelTable[i].id+"','"+modelTable[i].model+"','"+modelTable[i].pid+"','"+modelTable[i].date+"','"+modelTable[i].isEditable+"')\" /><img id='view_"+modelTable[i].id+"' alt='Edit' src='../images/home/delete_icon.jpg' height='' width='20px' style='cursor:pointer; margin-left: 4px;' onclick=\"modelDelete('"+modelTable[i].id+"','"+modelTable[i].model+"')\" /></td> <td>"+modelTable[i].model+"</td> <td>"+modelTable[i].platform+"</td><td>"+modelTable[i].isEditable+"</td> <td >"+modelTable[i].date+"</td><td >"+modelTable[i].mdate+"</td></tr>");
			
		}
	}
	$('#loaderdiv').hide();	
}


function editModel(id,model,pid,date,isEditable){
	$('#loaderdiv').show();
	$("#data").empty();
	modelId = id;
	platform = pid;
	$("#data").load("createMapModel.html",function()
	{
		$('.wbDatePicker').datepickerWB({
			autoclose: true,
			format: 'mm/dd/yy',
		});
		actionModel = "edit";
		heading = document.getElementById('createModel');
		subheading = document.getElementById('createModelSubHeading');
		heading.innerHTML = model;
		subheading.innerHTML = "Edit Model Info";
		showDBAndPageTitleOnTopOfReports("Model List","Edit Model","modelListLoad()");
		document.getElementById('mName').value = model;
		document.getElementById('cDate').value = date;
		 if(isEditable == "YES"){
             $("#interactiveEditable").prop("checked", true);
         }else{
             $("#interactiveEditable").prop("checked", false);
         }
		$("#cDate").datepicker().datepicker('disable');
	});
	loadPlatformList();
	loadAssignedList();
	loadAvailableList();
}

function modelDelete(id,modelDelete){
	$('#loaderdiv').show();
	jConfirm('Are you sure you want to inactivate ' +modelDelete +' ?', 'Confirm', function(r) {
	 if(r == true){
		$.ajax({
			type : "POST",
			dataType : 'json',
			async : true,
			url : "../ProductHierarchyServlet",
			headers : {
				"cache-control" : "no-cache"
			},
			 data: {
				   "action" : "deleteModel",
				   "delModelId" : id
			     },
			success : function(data, textStatus) 
			{
				
				$('#loaderdiv').hide();
				loadModelList();
			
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

function modelCreate(){
		$('#loaderdiv').show();
		$("#data").empty();
		modelId = "";
		actionModel = "save";
		$("#data").load("createMapModel.html",function()
		{
			$('.wbDatePicker').datepickerWB({
				autoclose: true,
				format: 'mm/dd/yy',
			});
			heading = document.getElementById('createModel');
			subheading = document.getElementById('createModelSubHeading');
			heading.innerHTML = "Create Model";
			subheading.innerHTML = "New Model Info";
			showDBAndPageTitleOnTopOfReports("Model List","Create Model","modelListLoad()");
			
		});
		loadPlatformList();
		loadAssignedList();
		loadAvailableList();
		//loadListOfOperationsOnInteractives();
}


function loadAssignedList()
{
	$('#loaderdiv').show();
	$.ajax({
		type : "POST",
		dataType : 'json',
		url : "../ProductHierarchyServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "getAssignedList",
			   "modelId" :  modelId
			  },
		success : function(data, textStatus) 
		{
			if(data.assignedList != null){
			loadMerchantsList('selectBoxAssigned',data.assignedList.assignedList);
			}
		},
		error : function(xhr, textStatus, errorThrown) {
			jAlert('Unable to load data', 'Error');
			$('#loaderdiv').hide();
			
		}
	});
}

function loadAvailableList()
{
	$('#loaderdiv').show();
	$.ajax({
		type : "POST",
		dataType : 'json',
		url : "../ProductHierarchyServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "getAvailableList",
			   "modelId" :  modelId
			  },
		success : function(data, textStatus) 
		{
			if(data.availableList != null){
			loadMerchantsList('selectBoxMerchant',data.availableList.availableList);
			}
		},
		error : function(xhr, textStatus, errorThrown) {
			jAlert('Unable to load data', 'Error');
			$('#loaderdiv').hide();
			
		}
	});
}

function loadPlatformList()
{
	$('#loaderdiv').show();
	$.ajax({
		type : "POST",
		dataType : 'json',
		url : "../ProductHierarchyServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "getSearchDropDowns"
			  },
		success : function(data, textStatus) 
		{
			loadDropDownCreateStoreList('platList',data.modelPlatformList.modelPlatformList);
		
		},
		error : function(xhr, textStatus, errorThrown) {
			jAlert('Unable to load data', 'Error');
			$('#loaderdiv').hide();
			
		}
	});
	
	if(platform != null && platform.trim().length != "" && platform != undefined || platform != "")
	{
	var selectedArray = [];
	selectedArray.push(platform);
	//$("#platList").multipleSelect("setSelects",selectedArray);
	setTimeout(function(){ 	$("#platList").multipleSelect("setSelects",selectedArray); }, 4000);
	$( "#cDate" ).datepicker( "option", "disabled", true );
	platform = "";
	}
	
}

function loadMerchantsList(selectBox,listValues){
	$('#loaderdiv').show();
	var elm = document.getElementById(selectBox);
	$(elm).empty();
		
	if(listValues){
		for(var i=0;i<listValues.length;i++){
			var option = document.createElement("OPTION");
			
			option.setAttribute("value", listValues[i].id);
			option.innerHTML = listValues[i].value;
			elm.appendChild(option);
		}
	}
		
	$('#loaderdiv').hide();
}

function SelectMoveRows(SS1,SS2)
{
	var SelID= document.getElementById(SS1);
    var SelText= document.getElementById(SS2);
     var i;
      // Move rows from SS1 to SS2 from bottom to top
    for (i=SS1.options.length - 1; i>=0; i--)
    {
        if (SS1.options[i].selected == true)
        {
            SelID=SS1.options[i].value;
            SelText=SS1.options[i].text;
            var newRow = new Option(SelText,SelID);
            SS2.options[SS2.length]=newRow;
            SS1.options[i]=null;
        }
    }
    SelectSort(SS2);
}
function SelectSort(SelList)
{
    var ID='';
    var Text='';
    var x,y;
    for (x=0; x < SelList.length - 1; x++)
    {
        for (y=x + 1; y < SelList.length; y++)
        {
            if (SelList[x].text > SelList[y].text)
            {
                // Swap rows
                ID=SelList[x].value;
                Text=SelList[x].text;
                SelList[x].value=SelList[y].value;
                SelList[x].text=SelList[y].text;
                SelList[y].value=ID;
                SelList[y].text=Text;
            }
        }
    }
}

function onSaveModel(){
	var assigned = document.getElementById("selectBoxAssigned");
    var txt = [];
    var i;
    var isEditable = "";
    for (i = 0; i < assigned.options.length; i++) {
        txt[i] =  assigned.options[i].value;
    }
    txt.join(',');
    var nameModel = document.getElementById("mName").value;
    var platformModel = encodeURIComponent($("#platList").multipleSelect("getSelects"));
    var dateModel = "";
    if(document.getElementById("cDate").value)
    	{
    	dateModel = document.getElementById("cDate").value;
    	}
   
    if($("#interactiveEditable").prop('checked') == true){
    	isEditable = "YES";
    }else{
    	isEditable = "NO";
    }
    if(nameModel != null && nameModel.trim().length != "" && nameModel != undefined)
	{
    	if(platformModel != null  && platformModel != undefined && platformModel.trim().length != "")
		{
    		$('#loaderdiv').show();
				$.ajax({
					type : "POST",
					dataType : 'json',
					async : true,
					url : "../ProductHierarchyServlet",
					headers : {
						"cache-control" : "no-cache"
					},
					 data: {
						   "action" : actionModel,
						   "assigned" :encodeURIComponent(txt),
						   "name" : encodeURIComponent(nameModel),
						   "platform" : encodeURIComponent(platformModel),
						   "date" : encodeURIComponent(dateModel),
						   "modelId": modelId,
						   "isEditable" : isEditable
						 },
					success : function(data, textStatus) 
							{
							modelListLoad();						 
							$('#loaderdiv').hide();
							},
					error : function(xhr, textStatus, errorThrown) {
								alert("fail...");
								$('#loaderdiv').hide();
								
							}
						});
				
				
		}
    	else
		{
    			jAlert('Please select platform', 'Warning');
				$('#loaderdiv').hide();
		}
	}
    else
	{
    		jAlert('Please enter name', 'Warning');
			$('#loaderdiv').hide();
	}
   
}