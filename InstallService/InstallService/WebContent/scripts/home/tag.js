function tagList(tagType,reportTitle)
{
	showDBAndPageTitleOnTopOfReports("Surveys",reportTitle,"tagList('"+tagType+"','"+reportTitle+"')");
	$('#loaderdiv').show();
	$("#data").empty();
	
	$("#data").load("tagList.html",function(){
		$('.wbDatePicker').datepickerWB({
			autoclose: true,
			format: 'mm/dd/yy',
		});
		/*var currentDate = new Date();
		$("#creationDate").datepicker("setDate", currentDate);*/
		$("#tagType").data("tagType",tagType);
		$("#tagType").data("reportTitle",reportTitle);
		$('.content').hide();
		
		$('#tag_table').dataTable().fnDestroy();
	
	});
	$('#loaderdiv').hide();
	loadTagList(tagType);
}

function loadTagList (tagType){

	$('#loaderdiv').show();
    $.ajax({
		type : "POST",
		dataType : 'json',
		url : "../TagServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		async:true,
		data: {
			   "action" : "getTagTable",
			   "tagType" : tagType,
			  },
		success : function(data, textStatus) 
		{
		
			 $('#tag_table').dataTable().fnDestroy();
			 var elm = document.getElementById('tableBody');
			 $(elm).empty();
			 if(data.tagTable != null)
			 {
				 loadTagTable(data.tagTable.tagTable,'tableBody');
			 }
			 
			 $('#tag_table').DataTable({
				    responsive: true,
				    "bFilter": false,
				    "scrollX": true,
				    "iDisplayLength":25,
				    "aoColumnDefs": [
				                     { 'bSortable': false, 'aTargets': [ 0 ] }
				                  ],
				    "fnDrawCallback": function () {
				    	$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
				    }
			 });
			 
			 $("#tag_table_wrapper").css({"width":"100%","margin":"5px"});
			 
			 $( "table.reference th" ).addClass( "tableHeader" );
			 $(".dataTables_scroll").css({"width":"100%"});
			 $(".dataTables_scrollBody table").find('#mthead').css({"height":"0px"});
			 $("a .current").css({"background-color":"#0770FF"});
			 $(".gradeX td").css({"fongt-size":"16px"});
			 $('#loaderdiv').hide();
			 $("#tagType").data("tagType",tagType);
		},
		error : function(xhr, textStatus, errorThrown) {
			jAlert('Unable to load data', 'Error');
			$('#loaderdiv').hide();
		}
	});
	   

}

function loadTagTable(tagTable,tbody)
{
	$('#loaderdiv').show();
	var elm = document.getElementById(tbody);
	$(elm).empty();
	var tagName ="";
    var isVisibleId ="";
    var isVisibleValue = "";    
	if(tagTable != null)
	{
        var tagType = tagTable[0].tagType;
        if(tagType != null && tagType != 'Image_Tag' ){
            document.getElementById( 'isPhotoTagVisible' ).style.display = 'none';
        }
		for(var i = 0; tagTable.length && tagTable[i]; i++)
		{			
			tagName = "tagName" + tagTable[i].id ;
		
            //$(elm).append("<tr class='odd gradeX ' style='width:100%;height: 30px'><td align='center'><img id='edit_"+tagTable[i].id+"' alt='Edit' src='../images/projects/edit_icon_new.png' height='' width='' style='cursor:pointer' onclick=\"editTag('"+tagTable[i].id+"','"+tagTable[i].tagName+"','"+tagTable[i].tagType+"')\" /><img id='view_"+tagTable[i].id+"' alt='Delete' src='../images/home/delete_icon.jpg' height='' width='20px' style='cursor:pointer; margin-left: 4px;' onclick=\"tagDelete('"+tagTable[i].id+"','"+tagTable[i].tagName+"','"+tagTable[i].tagType+"')\" /></td> <td><input id="+tagName+" type='text' class='textBox'  style='width: 245px' value='"+tagTable[i].tagName+"' ></td><td >"+tagTable[i].creationDate+"</td></tr>");
            isVisibleId = "isVisible" +  tagTable[i].id ;
            
            if(tagTable[i].tagType != null && tagTable[i].tagType == 'Image_Tag' ){
                $(elm).append("<tr class='odd gradeX ' style='width:100%;height: 30px'><td align='center'><img id='edit_"+tagTable[i].id+"' alt='Edit' src='../images/projects/edit_icon_new.png' height='' width='' style='cursor:pointer' onclick=\"enableEditTag('"+tagTable[i].id+"')\" /><img id='view_"+tagTable[i].id+"' alt='Delete' src='../images/home/delete_icon.jpg' height='' width='20px' style='cursor:pointer; margin-left: 4px;' onclick=\"tagDelete('"+tagTable[i].id+"','"+tagTable[i].tagName+"','"+tagTable[i].tagType+"')\" /><img id='save_'"+tagTable[i].id+" alt='Save' src='../images/home/activate.png' height='' width='' style='padding-left:10px;cursor:pointer' onclick=\"editTag('"+tagTable[i].id+"','"+tagTable[i].tagName+"','"+tagTable[i].tagType+"')\"></td> <td><input id="+tagName+" type='text' class='textBox'  style='width: 245px' value='"+tagTable[i].tagName+"' ></td><td><input id="+isVisibleId+" type='checkbox'  style='width: 245px'  ></td><td >"+tagTable[i].creationDate+"</td></tr>");
                document.getElementById(isVisibleId).disabled = true;
            }else
                $(elm).append("<tr class='odd gradeX ' style='width:100%;height: 30px'><td align='center'><img id='edit_"+tagTable[i].id+"' alt='Edit' src='../images/projects/edit_icon_new.png' height='' width='' style='cursor:pointer' onclick=\"enableEditTag('"+tagTable[i].id+"')\" /><img id='view_"+tagTable[i].id+"' alt='Delete' src='../images/home/delete_icon.jpg' height='' width='20px' style='cursor:pointer; margin-left: 4px;' onclick=\"tagDelete('"+tagTable[i].id+"','"+tagTable[i].tagName+"','"+tagTable[i].tagType+"')\" /><img id='save_'"+tagTable[i].id+" alt='Save' src='../images/home/activate.png' height='' width='' style='padding-left:10px;cursor:pointer' onclick=\"editTag('"+tagTable[i].id+"','"+tagTable[i].tagName+"','"+tagTable[i].tagType+"')\"></td> <td><input id="+tagName+" type='text' class='textBox'  style='width: 245px' value='"+tagTable[i].tagName+"' ></td><td  style='display:none;'><input id="+isVisibleId+" type='checkbox'  style='width: 245px;'  ></td><td >"+tagTable[i].creationDate+"</td></tr>");
            
            if(tagTable[i].isVisible == "YES"){
                $("#"+isVisibleId).prop("checked", true);
            }else{
                $("#"+isVisibleId).prop("checked", false);
            }
			document.getElementById(tagName).disabled = true;
		}
	}
	$('#loaderdiv').hide();	
}

function tagDelete(tagId,tagName,tagType){
	var message = "";
	var confirm = "";
	message = "Are you sure you want to delete  ";
	$('#loaderdiv').show();
//	alert("delStoreId---- " + delStoreId)
	jConfirm(message +tagName +' ?', confirm, function(r) {
	  //  jAlert('Confirmed: ' + r, 'Confirmation Results');
	if(r == true){
		$.ajax({
			type : "POST",
			dataType : 'json',
			async : true,
			url : "../TagServlet",
			headers : {
				"cache-control" : "no-cache"
			},
			 data: {
				   "action" : "tagDelete",
				   "tagId" : tagId
			     },
			success : function(data, textStatus) 
			{
				jAlert('Tag deleted successfully');
				$('#loaderdiv').hide();
				loadTagList(tagType);
				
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
	function saveTag(){
		var currentDate = new Date();
		$("#creationDate").datepickerWB("setDate", currentDate);
		document.getElementById('tagName').value = "";
		var tagType = $("#tagType").data("tagType");
		 $( "#dialog" ).dialog({
			 resizable: false,
			 height:400,
			 width:560,
			 modal: true,
			 open: function(event, ui) { $(".ui-dialog-titlebar-close").hide();
			 	$(document.getElementById('repDropDown')).multipleSelect('uncheckAll');
			 	$(document.getElementById('terDropDown')).multipleSelect('uncheckAll');
                if(tagType != null && tagType != 'Image_Tag' ){
                    document.getElementById( 'isVisibleTagId' ).style.display = 'none';
                }
			 	},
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
			               "style": 'background-color:#FFFFFF;height:35px;color:#000000;font-family: helvetica;font-weight: bold;text-decoration:underline;border:0px;outline: 0px;',
			               click: function() {
			            	   createTag(tagType);
			            	   $( this ).dialog('destroy');
			               }
			           }
			       ]
			 });
		
	}

	function createTag(tagType){
		var tagName = "";
		var creationDate = "";
		var date = new Date();
		var dateString = (date.getMonth() + 1) + "/" + date.getDate() + "/" + date.getFullYear().toString().substr(2,2);

		tagName = document.getElementById('tagName').value;
		creationDate = document.getElementById('creationDate').value;
        var isVisible = "";
        if($("#isVisibleTag").prop('checked') == true){
            isVisible = "YES";
        }else{
            isVisible = "NO";
        }
		if(creationDate != null && creationDate.trim().length != "" && creationDate != undefined){
			
		}
		else{
			creationDate = dateString;
		}
		if(tagName != null && tagName.trim().length != "" && tagName != undefined){
			$('#loaderdiv').show();
			$.ajax({
				type : "POST",
				dataType : 'json',
				async : true,
				url : "../TagServlet",
				headers : {
					"cache-control" : "no-cache"
				},
				 data: {
					   "action" : "saveTag",
					   "name" : encodeURIComponent(tagName),
					   "date": encodeURIComponent(creationDate),
                       "tagType": tagType,
                       "isVisible": isVisible
					 },
				success : function(data, textStatus) 
						{
						loadTagList(tagType);						 
						$('#loaderdiv').hide();
						},
				error : function(xhr, textStatus, errorThrown) {
							alert("fail...");
							$('#loaderdiv').hide();
							
						}
					});
			
		}else{
			$('#loaderdiv').show();
			alert('Please enter Tag name');
			$('#loaderdiv').hide();
		}
		
	}
	
    function enableEditTag(tagId){
		document.getElementById("tagName"+tagId).disabled = false;
        document.getElementById("isVisible"+tagId).disabled = false;
    }
    
    function editTag(tagId,tagName,tagType){
        //document.getElementById("tagName"+tagId).disabled = false;
        //document.getElementById("tagName"+tagId).onchange = function() {
        var isVisible = document.getElementById("isVisible"+tagId).value;

        if($("#isVisible"+tagId).prop('checked') == true){
            isVisible = "YES";
        }else{
            isVisible = "NO";
        }
			var name = document.getElementById("tagName"+tagId).value;
			$('#loaderdiv').show();
			$.ajax({
				type : "POST",
				dataType : 'json',
				async : true,
				url : "../TagServlet",
				headers : {
					"cache-control" : "no-cache"
				},
				 data: {
					   "action" : "editTag",
					   "name" : encodeURIComponent(name),
                       "tagId": tagId,
                       "isVisible" : isVisible
					 },
				success : function(data, textStatus) 
						{
						loadTagList(tagType);						 
						$('#loaderdiv').hide();
						},
				error : function(xhr, textStatus, errorThrown) {
							alert("fail...");
							$('#loaderdiv').hide();
							
						}
					});
	        //};

		
			
//		document.getElementById("edit_"+merchantId).src="../images/home/move_icon.png";
	}
	
	function onDownloadExcelTagTemplate()
	{
		window.open("../DownloadExcelTemplate?fileName=TagUploadTemplate.xls","_blank");
	}
	
	function uploadTags(){
		var data = $("#tagType").data("tagType");
		var rptTitle = $("#tagType").data("reportTitle");
		$('#loaderdiv').show();
		$("#data").empty();
		$("#data").load("uploadTags.html",function()
		{
			$('.content').hide();
			$("#tagType").data("tagType",data);
			$('#upload_table').dataTable().fnDestroy();
			var elm = document.getElementById('uploadBody');
			$(elm).empty();
			//projectId = 13111;
			$('.wbDatePicker').datepickerWB({
				autoclose: true,
				format: 'mm/dd/yy',
			});		
		   showDBAndPageTitleOnTopOfReports("Surveys","Tag Upload","tagList('"+data+"','"+rptTitle+"')");
			$('#loaderdiv').hide();
			});
		}
	
	function onUploadExcelTag()
	{
		$('#loaderdiv').show();
		if(document.getElementById("fileName").value)
		{
		var uploadedFiles = new FormData();
		var tagType = $("#tagType").data("tagType");
		
		uploadedFiles.append('tagType',tagType);
		uploadedFiles.append('fileName', document.getElementById("uploadTagExcel").value);
		uploadedFiles.append('file',$("#uploadTagExcel")[0].files[0]);
		
		
	    $.ajax({
			type : "POST",
			dataType : 'json',
			async : true,
			url : "../UploadTagServlet",
			headers : {
				"cache-control" : "no-cache"
			},		
			processData: false,
			contentType: false,
			data:uploadedFiles,		
			success : function(data, textStatus) 
			{
				//getUploadedValues();
				
				jAlert("File uploaded successfully.",'Success');
				//loadTagList(tagType);
				$('#loaderdiv').hide();
					
			},
			error : function(xhr, textStatus, errorThrown) {
				alert("File upload failed.. plz try again.");
				$('#loaderdiv').hide();
			}
		});
		}
		else 
			{
			$('#loaderdiv').hide();
			return;
			}
	}