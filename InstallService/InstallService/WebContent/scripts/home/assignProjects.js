var selectedStoreId = 0;
function assignProjects(merchantAssociation,storeId){
		
		$('#loaderdiv').hide();
		$("#data").empty();
		$("#data").load("assignProjects.html",function()
		{
		$('.wbDatePicker').datepickerWB({
						autoclose: true,
						format: 'dd-M-yyyy',
					});
				 showDBAndPageTitleOnTopOfReports("Stores","Assign Projects","showStoreList()");
				 loadProjectStoresList(merchantAssociation);
				 selectedStoreId = storeId;
		});
		

}
function loadProjectStoresList(merchantAssociation)
{
	$('#loaderdiv').show();
	
    $.ajax({
		type : "POST",
		dataType : 'json',
		url : "../CreateStoreServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "getProjectStoresList",
			   "merchantId" : merchantAssociation
					  
			  },
		success : function(data, textStatus) 
		{
			//alert("data-----> " + JSON.stringify(data));

			 $('#Project_Store_Table').dataTable().fnDestroy();
			 var elm = document.getElementById('tableBody');
			 $(elm).empty();
			 if(data.projectList != null)
			 {
				// alert("In if1");
				 loadProjectStoreTable(data.projectList.projectList,'tableBody');
			 }
			 
			 $('#Project_Store_Table').DataTable({
				    responsive: true,
				    "bFilter": false,
				    "scrollX": true,
				    "sEmptyTable": "No Projects currently available",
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
			 
			$('#loaderdiv').hide();
		},
		error : function(xhr, textStatus, errorThrown) {

			jAlert('Unable to load data', 'Error');
			$('#loaderdiv').hide();
			
		}
	});
}

function loadProjectStoreTable(storesList,tbody)
{
	//alert("loadProjectStoreTable----" +JSON.stringify(storesList));
	var elm = document.getElementById(tbody);
	$(elm).empty();
	if(storesList != null)
	{
		//alert("In If2");
		//for(var i = 0; storesList.length && storesList[i]; i++)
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
			$(elm).append("<tr class='odd gradeX' style='width:100%' height='30px'><td align='center' ><input type='checkbox' class='checkbox' id="+projectList[i].projectId+" onchange='onSelectOrUnselectProject(this)'/></td><td>"+projectList[i].projectId+"</td><td width='300px'>"+projectList[i].projectName+"</td><td>"+projectList[i].noOfStores+"</td><td>"+projectList[i].completionPercentage+"</td><td>"+projectList[i].createdOn+"</td><td>"+projectList[i].createdBy+"</td><td>"+projectList[i].startDate+"</td><td class='center'>"+projectList[i].endDate+"</td><td align='left'><img id='status' alt='status' src="+image+" height='14px' width='14px'>"+ " "+projectList[i].status+"</td></tr>");
	
		}
	}
	
}

function loadDropDownListInCreateStores(dropDownType,listValues,placeHolder)
{
var elm = document.getElementById(dropDownType);
//$(elm).empty();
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

$(document.getElementById(dropDownType)).multipleSelect({
    filter: true,
    selectAll: true,
    allSelected: false,
    maxHeight: 250,
    placeholder:  'Select',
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

function handleSelectAll(ele)
{
	 $("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
	 var oTable = $('#table_id').dataTable();
     var nNodes = oTable.fnGetNodes();
     $email_box=$('.checkbox',nNodes);
    
     
	if ($(ele).is(":checked"))
	{
		//$email_box.attr("checked", "checked");
	
	}else
	{
		 //$email_box.removeAttr("checked");
	
	}
}

function assignProject(){
//	alert("Assigning");
	var oTable = $('#Project_Store_Table').dataTable();
	var checkedVals = $('input:checked', oTable.fnGetNodes()).map(function() {
	    return this.id;
	}).get();

	if(checkedVals == '')
	{
		jAlert('Please select a project to assign');
		$('#loaderdiv').hide();
	}else
	{
	//	alert(checkedVals);
		$.ajax({
			type : "POST",
			dataType : 'json',
			async : true,
			url : "../CreateStoreServlet",
			headers : {
				"cache-control" : "no-cache"
			},
			 data: {
				   "action" : "assignProjects",
				   "projects" : encodeURIComponent(checkedVals.join(",")),
				   "storeId" : selectedStoreId
				   },
			success : function(data, textStatus) 
			{
				$('#loaderdiv').hide();
				//jAlert('Projects Assigned','Assigned');
				showStoreList();
		//		alert("move")
			//	moveStore();
			},
			error : function(xhr, textStatus, errorThrown) {

				jAlert('Unable to load data', 'Error');
				$('#loaderdiv').hide();
				
			}
		});
	}
}



function handleSelectAllAssignProjects(ele)
{
	 //$("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
	 var oTable = $('#Project_Store_Table').dataTable();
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

function onSelectOrUnselectProject(ele)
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
