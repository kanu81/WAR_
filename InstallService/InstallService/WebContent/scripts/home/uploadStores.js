function uploadStores(){
	
	$('#loaderdiv').show();
	$("#data").empty();
	$("#data").load("uploadStores.html",function()
	{
		$('.content').hide();

		$('#upload_table').dataTable().fnDestroy();
		var elm = document.getElementById('uploadBody');
		 $(elm).empty();
		//projectId = 13111;
		$('.wbDatePicker').datepickerWB({
			autoclose: true,
			format: 'mm/dd/yy',
		});
		//showDBAndPageTitleOnTopOfReports("Stores","View Stores Activity","showStoreList()");
		//$("#endDate").datepicker.regional[""].dateFormat = 'dd-M-yyyy';
		$("#endDate").datepickerWB("setDate", new Date());
		var today = new Date();
		var targetDate= new Date();
		targetDate.setDate(today.getDate()- 30);
		$("#startDate").datepickerWB("setDate", targetDate);
		
			 showDBAndPageTitleOnTopOfReports("Stores","Store Upload","showStoreList()");
		
		//$( "#tabs" ).tabs();
	/*	 loadProjectInfoInPublish();
		 loadAssignedStoreListInPublish();
		 loadAssignedSurveyListInPublish();
		 loadFilesAndFoldersFromBox();
		 $('#table_id').dataTable().fnDestroy();*/
		uploadStatus();
		$('#loaderdiv').hide();
		
		
		});
	}

function uploadStatus(){
	$('#loaderdiv').show();
	getUploadedValues();
	$('#loaderdiv').hide();
}

function getUploadedValues(){
	$('#loaderdiv').show();
	var startDate = document.getElementById('startDate').value;
	var endDate = document.getElementById('endDate').value;
	$.ajax({
		type : "POST",
		dataType : 'json',
		url : "../CreateStoreServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "getUploadStatusInfo",
			   "startDate" : startDate,
			   "endDate" : endDate
			   
			  },
		success : function(data, textStatus) 
		{
			 $('#upload_table').dataTable().fnDestroy();
			 var elm = document.getElementById('uploadBody');
			 $(elm).empty();
			
			 if(data.uploadStatusValuesList != null)
			 {
				 loadUploadTable(data.uploadStatusValuesList.uploadStatusValuesList,'uploadBody');
			 }
			
			 
	/*		 $('#table_id').DataTable({
				    responsive: true,
				    "bFilter": false,
				    "scrollX": true,
				    "iDisplayLength":10,
				    "fnDrawCallback": function () {
				    	$(".dataTables_scrollBody table").find('#thead1').css({"height":"0px"});
				    }
			 });
			 
			 $("#table_id").css({"width":"100%","margin":"5px"});
			 $(".dataTables_scrollHeadInner").css({"padding-right":"100%","margin":"0px"});
			 
			$("#table_id").css({"margin":"0px"});
			$( "table.reference th" ).addClass( "tableHeader" );
			$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
			$("a .current").css({"background-color":"#0770FF"});
			$(".gradeX td").css({"fongt-size":"16px"});*/
			
			
			$('#upload_table').DataTable({
			    responsive: true,
			    "bFilter": false,
			    "scrollX": true,
			//    "sDom": '<"top"flp>rt<"bottom"i><"clear">',
			    "iDisplayLength":10,
			    "aoColumnDefs": [
			                     { 'bSortable': false, 'aTargets': [ 0 ] }
			                  ],
			    "fnDrawCallback": function () {
			    	$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
			    }
		 });
		 
		 $("#table_id_wrapper").css({"width":"100%","margin":"0px"});

	
		// $("#upload_table").css({"width":"100%","margin":"5px"});
		// $(".dataTables_scrollHeadInner").css({"padding-right":"100%","margin":"5px"});
		// $("#upload_table").css({"width":"100%","margin":"0px"});
		// $("#upload_table").css({"margin":"0px"});
		 
		 $( "table.reference th" ).addClass( "tableHeader" );
		 $(".dataTables_scroll").css({"width":"100%"});
		 $(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
		 $("a .current").css({"background-color":"#0770FF"});
		
		// $("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
		 $(".gradeX td").css({"fongt-size":"16px"});
			

			
			 
			$('#loaderdiv').hide();
		},
		error : function(xhr, textStatus, errorThrown) {
			jAlert('Unable to load data', 'Error');
			$('#loaderdiv').hide();
			
		}
	});
	$('#loaderdiv').hide();
}

function loadUploadTable(storesList,tbody){
	$('#loaderdiv').show();
	var elm = document.getElementById(tbody);
	$(elm).empty();
	if(storesList != null)
	{
		for(var i = 0; storesList.length && storesList[i]; i++)
		{
			var status = storesList[i].status;
			var image = "../images/home/draft_icon.png";
			if(status == 'Upload failed')
			{
				image = "../images/home/closed_icon.png";
			}
			else if(status == 'Upload Success')
			{
				image = "../images/home/progress_icon.png";
			}
			$(elm).append("<tr class='odd gradeX tblTr' style='width:100%'><td align='center'><img  alt='Edit' src='../images/home/download_icon.png' height='' width='20px' style='cursor:pointer;margin-left: 8px;' onclick='downloadExcel("+storesList[i].id+")' /><img alt='Edit' src='../images/home/view_report_icon.png' height='' width='' style='cursor:pointer;padding-left: 10px;' onclick=\"pop('"+storesList[i].id+"','"+storesList[i].fileName+"','"+storesList[i].uploadedOn+"')\" /></td><td class='tblTd'>"+storesList[i].fileName+"</td> <td class='tblTd'>"+storesList[i].uploadedBy+"</td><td class='tblTd'>"+storesList[i].uploadedOn+"</td><td class='tblTd' align='center'><img id='status' alt='status' src="+image+" height='14px' width='10px'></td></tr>");
		}
	}
	$('#loaderdiv').hide();
}

function getReports(id,fileName){
	//alert(fileName +" getReports "+id)
	$('#loaderdiv').show();
	$.ajax({
		type : "POST",
		dataType : 'json',
		url : "../CreateStoreServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "getUploadReportInfo",
			   "id" : id,
			   "fileName" : fileName
			   
			  },
		success : function(data, textStatus) 
		{
			 if(data.uploadedReportInfoList != null)
			 {
				// loadUploadTable(data.uploadedReportInfoList.uploadedReportInfoList,'tableBody');
				 loadErrorSummary(data.uploadedReportInfoList.uploadedReportInfoList[0].insert,data.uploadedReportInfoList.uploadedReportInfoList[0].update,data.uploadedReportInfoList.uploadedReportInfoList[0].deleted,data.uploadedReportInfoList.uploadedReportInfoList[0].bug);
				 loadStoreInfoError(data.uploadedReportInfoList.uploadedReportInfoList[0].store);
				 loadInteractiveError(data.uploadedReportInfoList.uploadedReportInfoList[0].interactive);
				 loadProfileChangesError(data.uploadedReportInfoList.uploadedReportInfoList[0].profile);
				 loadTransitChangesError(data.uploadedReportInfoList.uploadedReportInfoList[0].transit);
				/* var t = JSON.parse(s);
				 alert("errst : " + t['store']);*/
			 }
			
			document.getElementById('hidden').style.display = 'block';
			//document.getElementById('hide').style.display = 'block';
			$('#loaderdiv').hide();
		},
		error : function(xhr, textStatus, errorThrown) {
			jAlert('Unable to load data', 'Error');
			$('#loaderdiv').hide();
			
		}
	});
	$('#loaderdiv').show();
}
function hideReport(){
	//document.getElementById("hidden").title = "";
	document.getElementById("hidden").removeAttribute("title");
	var t = document.getElementById('ui-id-1');
	t.innerHTML = '';
//	alert(t.innerHTML);
	var elem1 = document.getElementById('store');
	while(elem1.hasChildNodes()){
		elem1.removeChild(elem1.childNodes[0]);
		}
	var elem2 = document.getElementById('interactive');
	while(elem2.hasChildNodes()){
		elem2.removeChild(elem2.childNodes[0]);
		}
	var elem3 = document.getElementById('profile');
	while(elem3.hasChildNodes()){
		elem3.removeChild(elem3.childNodes[0]);
		}
	var elem4 = document.getElementById('transit');
	while(elem4.hasChildNodes()){
		elem4.removeChild(elem4.childNodes[0]);
		}
	//(document.getElementById('store')).children().remove();
	//(document.getElementById('interactive')).html('');
	//(document.getElementById('profile')).html('');
	//(document.getElementById('transit')).html('');
	document.getElementById('hidden').style.display = 'none';
	//document.getElementById('hide').style.display = 'none';

}

function loadTable(){
	//alert("Go");
	$('#loaderdiv').show();
	getUploadedValues();
	$('#loaderdiv').hide();
}

function loadErrorSummary(insert,update,deleted,bug){
	document.getElementById('ins').innerHTML = insert;
	document.getElementById('upd').innerHTML = update;
	document.getElementById('del').innerHTML = deleted;
	document.getElementById('unp').innerHTML = bug;
}
function loadStoreInfoError(store){
	var list = document.getElementById('store');
	var str = store;
	if(str){
	var str_array = str.split(':');
	for(var i = 0; i < str_array.length; i++) {
	  if(str_array[i]){
	   var node = document.createElement("LI");
	   var re = /null/gi;
       var str = str_array[i];
       var newstr = str.replace(re, " ");
	   var textnode = document.createTextNode(newstr);
	   node.appendChild(textnode);
	   list.appendChild(node);
	   }
   }
	}
	/*else{
		var node = document.createElement("LI");
		   var textnode = document.createTextNode(" Successfully Processed ");
		   node.appendChild(textnode);
		   list.appendChild(node);
	}*/
}

function loadInteractiveError(interactive){
	var str = interactive;
	var list = document.getElementById('interactive');
	var str_array = str.split(':');
	if(str){
	for(var i = 0; i < str_array.length; i++) {
		if(str_array[i]){
		   var node = document.createElement("LI");
		   var re = /null/gi;
	       var str = str_array[i];
	       var newstr = str.replace(re, " ");
		   var textnode = document.createTextNode(newstr);
		   node.appendChild(textnode);
		   list.appendChild(node);
		}
	}
	}
	/*else{
		var node = document.createElement("LI");
		   var textnode = document.createTextNode(" Successfully Processed ");
		   node.appendChild(textnode);
		   list.appendChild(node);
	}*/
}
function loadProfileChangesError(profile){
	var list = document.getElementById('profile');
	var str = profile;
	var str_array = str.split(':');
	if(str){
	for(var i = 0; i < str_array.length; i++) {
		  if(str_array[i]){
		   var node = document.createElement("LI");
		   var re = /null/gi;
	       var str = str_array[i];
	       var newstr = str.replace(re, " ");
		   var textnode = document.createTextNode(newstr);
		   node.appendChild(textnode);
		   list.appendChild(node);
		  }
		}
	}
	/*else{
		var node = document.createElement("LI");
		   var textnode = document.createTextNode(" Successfully Processed ");
		   node.appendChild(textnode);
		   list.appendChild(node);
	}*/
}
function loadTransitChangesError(transit){
	var list = document.getElementById('transit');
	var str = transit;
	var str_array = str.split(':');
	if(str){
	for(var i = 0; i < str_array.length; i++) {
		if(str_array[i]){
		   var node = document.createElement("LI");
		   var re = /null/gi;
	       var str = str_array[i];
	       var newstr = str.replace(re, " ");
		   var textnode = document.createTextNode(newstr);
		   node.appendChild(textnode);
		   list.appendChild(node);
		}
	}
	}
	/*else{
		var node = document.createElement("LI");
		   var textnode = document.createTextNode(" Successfully Processed ");
		   node.appendChild(textnode);
		   list.appendChild(node);
	}*/
}
function downloadExcel(id){
	$('#loaderdiv').show();
	window.open("../UploadStoreServlet?attachmentId="+id,"_blank");
	$('#loaderdiv').hide();
	
}

function downloadTemplateStores()
{
	window.open("../DownloadExcelTemplate?requestType=uploadStores&fileName=StoreUploadTemplate.xlsx","_blank");
	//alert("Store Template");
}

function onUploadExcelStore()
{
	//alert("onUploadExcelStore");
	$('#loaderdiv').show();
//	alert(document.getElementById("fileName").value )
	if(document.getElementById("fileName").value)
	{
	var uploadedFiles = new FormData();
	
	uploadedFiles.append('fileName', document.getElementById("uploadStoreExcel").value);
	uploadedFiles.append('file',$("#uploadStoreExcel")[0].files[0]);
		
	
    $.ajax({
		type : "POST",
		dataType : 'json',
		async : true,
		url : "../UploadStoreServlet",
		headers : {
			"cache-control" : "no-cache"
		},		
		processData: false,
		contentType: false,
		data: uploadedFiles,		
		success : function(data, textStatus) 
		{
			getUploadedValues();
			jAlert("File uploaded successfully.",'Success');
			$('#loaderdiv').hide();
		},
		error : function(xhr, textStatus, errorThrown) {
			//save = "false";
			//errorMessage = "<table style='width:100%; height:100%;background-color:#fff; border-radius:15px;'><tr><td styel='width:100%; height:100%;' align='center' valign='center'><span style='color:red'>Sorry, Requested action cannot be performed.</span></td></tr></table>";
			alert("File upload failed.. plz try again.");
			$('#loaderdiv').hide();
			//document.getElementById('data').innerHTML = errorMessage;
			//displayMsg();
		}
	});
	}
	else 
		{
		$('#loaderdiv').hide();
		return;
		}
}
	function pop(id,fileName,date){
		// document.getElementById('currentDistrict').innerHTML = filename;
		// document.getElementById('terrName').innerHTML = date;
		 getReports(id, fileName);
		 document.getElementById("hidden").title = fileName + " " + date;
	//	 document.getElementById('ui-id-1').innerHTML = fileName + " " + date;
		 $( "#hidden" ).dialog({
		 resizable: false,
		 height:500,
		 width:800,
		 modal: true,
		 open: function(event, ui) { $(".ui-dialog-titlebar-close").hide();
		// $(document.getElementById('copyPrjDropDown')).multipleSelect('uncheckAll');
		 document.getElementById('ui-id-1').innerHTML = fileName + " " + date;
		 },
		 buttons: [
		           {
		               text: "Close",
		               "class": 'btn',
		               "style": 'background-color:#FFFFFF;height:35px;color:#000000;font-family: helvetica;font-weight: bold;text-decoration:underline;border:0px;outline: 0px;',
		               click: function() {
		            	 //  $(document.getElementById('districts')).multipleSelect('uncheckAll');
		            	   hideReport();
		            	   $( this ).dialog( "close" );
		               }
		           }
		       ]
		 });
}