var projectTypeList;
var projectInfo;
function projectCreate(){
	
	$('#loaderdiv').show();
	$("#data").empty();
	$("#data").load("create_Project_Step_1.html",function()
	{
		disableRegen();
		
		
		loadProjectTypes();
		$('#endDate').datepickerWB({
					autoclose: true,
					format: 'mm/dd/yy'
				});
		
		viewFromProjectList = false;

		$(".numbersOnly").keypress(function (e) {
			
		    //if the letter is not digit then display error and don't type anything
		    if (e.which != 8 && e.which != 0 && (e.which < 48 || e.which > 57)) {
		       //display error message
		    	 return false;
		   }
		  });
		
		if(action == 'add')
		{
			showDBAndPageTitleOnTopOfReports("Project List","Create New Project","projectListLoad()");
			document.getElementById('projectId').value = "";
			projectId = 0;
			$('#startDate').datepickerWB({
				autoclose: true,
				format: 'mm/dd/yy'
			});
			$('#loaderdiv').hide();
		}else 
		{
			if(action == 'copy')
			{
				showDBAndPageTitleOnTopOfReports("Project List","Create New Project","projectListLoad()");
				$('#startDate').datepickerWB({
					autoclose: true,
					format: 'mm/dd/yy'
				});
			}else
			{
				showDBAndPageTitleOnTopOfReports("Project List","Edit Project","projectListLoad()");
				$('#createProjectHeading').empty();
				$('#createProjectSubHeading').empty();
				$('#createProjectHeading').append("Edit Project");
				$('#createProjectSubHeading').append("Edit Project Configuration: ");
				$('#copyBtn').hide();
				action = "edit";
				if(document.getElementById("projectType").value == 3){
					enableRegen();
				}else{
					disableRegen();
				}
				if(projectStatus == 'Active')
				{
					$('#regenerate').attr("disabled", true) ;
					$('#regenerateTimes').attr("disabled", true) ;
					$('#startDate').attr("disabled", true) ;
					$('#startDate').css("background-color","#F0F0F0") ;
				}else
				{
					$('#startDate').datepickerWB({
						autoclose: true,
						format: 'mm/dd/yy'
					});
				}
			}
			
			
			document.getElementById('mainLable').setAttribute("style","width: 100%;padding-left: 20px;");
			loadEditProject();
		}
		
	});
	}

function enableRegen()
{
	if((document.getElementById("projectType").value == 3 || document.getElementById("projectType").value == 5 || document.getElementById("projectType").value == 6 || document.getElementById("projectType").value == 7 )   && document.getElementById("regen") != null)
	{
		var nodes = document.getElementById("regen").getElementsByTagName('*');
		for(var i = 0; i < nodes.length; i++)
		{
			nodes[i].disabled = false;
		}
	}else{
		disableRegen();
	}
}

function disableRegen(){
	if((document.getElementById("projectType").value != 3 || document.getElementById("projectType").value != 5 || document.getElementById("projectType").value != 6 || document.getElementById("projectType").value != 7) && document.getElementById("regen") != null){
		document.getElementById("regenerate").checked = false;
	var nodes = document.getElementById("regen").getElementsByTagName('*');
	for(var i = 0; i < nodes.length; i++)
	{
		 nodes[i].disabled = true;
	}
 }
}


function loadProjectTypes()
{
	$('#loaderdiv').show();
	$.ajax({
		type : "POST",
		dataType : 'json',
		async : false,
		url : "../CreateProjectServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "getProjectTypes"
			  },
		success : function(data, textStatus) 
		{
			projectTypeList = data.projectTypeList.projectTypeList;
			loadProjectType(projectTypeList);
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


function loadProjectType(listValues,selectedValue)
{
	var elm = document.getElementById('projectType');
	$(elm).empty();
	
	/*if(selectedOperator == '' || selectedOperator == null){
		selectOption.setAttribute("selected", "yes");
	}*/
	//elm.appendChild(selectOption);
	//elm.onchange = function (){saveColumnActionConditionProperty(this, "OPERATION_NAME", conditionId);};
	
	//var valueArr = conditionalFmtOperators.split(',');		
	if(listValues){
		for(var i=0;i<listValues.length;i++){
			var option = document.createElement("OPTION");
			/*if(selectedValue == '' || selectedValue == null){
				option.setAttribute("selected", "yes");
			}*/
			option.setAttribute("value", listValues[i].cycleTypeId);
			option.innerHTML = listValues[i].cycleType;
			elm.appendChild(option);
		}
	}
	
	$(document.getElementById('projectType')).multipleSelect({
        filter: true,
        selectAll: false,
        allSelected: false,
        maxHeight: 250,
        single: true,
        placeholder:  'Select Project Type',
        position: {
            my: 'center',
            at: 'center'
            
           // only include the "of" property if you want to position
           // the menu against an element other than the button.
           // multiselect automatically sets "of" unless you explictly
           // pass in a value.
         }
    });
	$(document.getElementById('projectType')).multipleSelect('uncheckAll');
	$(".ms-search").css("width","100%"); 
	
}


function loadEditProject()
{
	$.ajax({
		type : "POST",
		dataType : 'json',
		async : false,
		url : "../CreateProjectServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "getProjectInfo",
			   "projectId" : projectId
			  },
		success : function(data, textStatus) 
		{
			projectInfo = data.projInfo.projInfo[0];
			
			document.getElementById('projectId').value= projectInfo.projectId;
			document.getElementById('projectType').value = projectInfo.projectTypeId;
			document.getElementById('projectName').value =projectInfo.projectName;
			document.getElementById('startDate').value=projectInfo.startDate;
			document.getElementById('endDate').value=projectInfo.endDate;
			document.getElementById('estimatedCompletedTime').value=projectInfo.estimatedCompletedTime;
			document.getElementById('regenerateTimes').value=projectInfo.regeneratedTimes;
			document.getElementById('boxUrl').value=projectInfo.boxUrl;
			document.getElementById('instructions').value=projectInfo.instructions;
			
			$("#projectType").multipleSelect("setSelects", [projectInfo.projectTypeId]);
			
			if(projectInfo.regenerated == 'Y')
			{
				$("#regenerate").prop("checked", 'checked');
			}
			
			if(projectInfo.publicAccess == 'Y')
			{
				$("#publicUrl").prop("checked", 'checked');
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
}


function saveProject()
{
	$('#loaderdiv').show();
	var projectId = document.getElementById('projectId').value;
	var projectTypeId = document.getElementById('projectType').value;
	var projectName = document.getElementById('projectName').value;
	var startDate = document.getElementById('startDate').value;
	var endDate = document.getElementById('endDate').value;
	var estimatedCompletedTime = document.getElementById('estimatedCompletedTime').value;
	var regenerate = 'N';
	if($("#regenerate").prop('checked') == true){
		regenerate = 'Y';
	}
	var regenerateTimes = document.getElementById('regenerateTimes').value;
	var boxUrl = document.getElementById('boxUrl').value;
	
	var publicAccess = 'N';
	if($("#publicUrl").prop('checked') == true){
		publicAccess = 'Y';
	}
	var instructions = document.getElementById('instructions').value;
	
	
	if(projectName != null && projectName.trim().length != "" && projectName != undefined)
	{
		if(projectTypeId != null && projectTypeId.trim().length != "" && projectTypeId != undefined)
		{
			
			if(instructions != null && instructions.trim().length != "" && instructions != undefined)
			{
				var proceed = false;
				if(startDate == '' && endDate == '')
				{
					proceed = true;
				}else
				{
					if(startDate != '' && endDate != '')
					{
						var startdt = GetDate(startDate);
			            var enddt = GetDate(endDate); 
						proceed = true;
						if ((Date.parse(enddt) <= Date.parse(startdt))) 
						{
							$('#loaderdiv').hide();
				            jAlert("End date should be greater than start date",'Warning');
				            proceed = false;
				            return false;
				        } else
			        	{
				        	proceed = true;
			        	}
					}
					else if(startDate != '' && endDate == '')
					{
						proceed = true;
					}else if(startDate == '' && endDate != '')
					{
						$('#loaderdiv').hide();
			            jAlert("Please enter start date",'Warning');
			            proceed = false;
			            return false;
					}
				}
				
				if(proceed)
				{
					$.ajax({
						type : "POST",
						dataType : 'json',
						async : true,
						url : "../CreateProjectServlet",
						headers : {
							"cache-control" : "no-cache"
						},
						 data: {
							   "action" : action,
							   "projectId" : projectId,
							   "projectTypeId" : projectTypeId,
							   "projectName" : encodeURIComponent(projectName),
							   "startDate" : startDate,
							   "endDate" : endDate,
							   "estimatedCompletedTime" : estimatedCompletedTime,
							   "regenerate" : regenerate,
							   "regenerateTimes" : regenerateTimes,
							   "boxUrl" : encodeURIComponent(boxUrl),
							   "publicAccess":publicAccess,
							   "instructions" : encodeURIComponent(instructions)
							  },
						success : function(data, textStatus) 
						{
							//assignStoresLoading(data.projectId.projectId);
							projectId = data.projectId;
							document.getElementById('projectIdHidden').value = data.projectId;
							assignStores();
							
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
				}else
				{
					$('#loaderdiv').hide();
					return false;
				}
			}else
			{
					alert('Please enter instructions');
					$('#loaderdiv').hide();
			}
		
		}else
		{
				alert('Please select project type');
				$('#loaderdiv').hide();
		}
	}else
	{
		alert('Project name cannot be null');
		$('#loaderdiv').hide();
	}
	
	
}
 



/* Step 2  */


function c(projectId)
{
	$('#loaderdiv').show();
	$("#data").load("create_Project_Step_2.html",function()
	{
		//loadProjectTypes();
		$('.wbDatePicker').datepickerWB({
					autoclose: true,
					format: 'dd-M-yyyy',
				});
		$('#loaderdiv').hide();
		
		if(action == 'new')
		{
			showDBAndPageTitleOnTopOfReports("Create New Project");
			//document.getElementById('projectId').value = projectId;
			
		}
		
		
				
		});
}



function GetDate(str) {
    debugger; 
            var arr = str.split('-');
           var months = ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun','Jul', 'Aug', 'Sep', 'Oct', 'Nov', 'Dec'];
           var i = 1; 
           for (i; i <= months.length; i++) { 
                  if (months[i-1] == arr[1])
                   {                   
                     break;                     
                   } 
              }
              var formatddate = i  + '/' + arr[0] + '/' + arr[2]; 
              return formatddate;
        }


