function merchantListLoad()
{
	showDBAndPageTitleOnTopOfReports("Retailer List","","merchantListLoad()");
	$('#loaderdiv').show();
	$("#data").empty();
	
	$("#data").load("merchantList.html",function(){
		
		$('.wbDatePicker').datepickerWB({
			autoclose: true,
			format: 'mm/dd/yy',
		});
		/*var currentDate = new Date();
		$("#creationDate").datepicker("setDate", currentDate);*/
		$('.content').hide();
		
		$('#merchant_table').dataTable().fnDestroy();
	
	});
	$('#loaderdiv').hide();
	loadMerchantList();
}

function loadMerchantList (){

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
			   "action" : "getMerchantTable",
			  },
		success : function(data, textStatus) 
		{
		
			 $('#merchant_table').dataTable().fnDestroy();
			 var elm = document.getElementById('tableBody');
			 $(elm).empty();
			 if(data.merchantTable != null)
			 {
				 loadMerchantTable(data.merchantTable.merchantTable,'tableBody');
			 }
			 
			 $('#merchant_table').DataTable({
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
			 
			 $("#merchant_table_wrapper").css({"width":"100%","margin":"5px"});
			 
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

function loadMerchantTable(merchantTable,tbody)
{
	$('#loaderdiv').show();
	var elm = document.getElementById(tbody);
	$(elm).empty();
	var merchName ="";
	if(merchantTable != null)
	{
		for(var i = 0; merchantTable.length && merchantTable[i]; i++)
		{
			var status = merchantTable[i].status;
			var active = "";
			merchName = "merchName" + merchantTable[i].id ;
			if(status == 'InActive')
			{
				active = "../images/home/activate.png";
			}
			else if(status == 'Active')
			{
				active = "../images/home/delete_icon.jpg";
			}
			$(elm).append("<tr class='odd gradeX ' style='width:100%;height: 30px'><td align='center'><img id='edit_"+merchantTable[i].id+"' alt='Edit' src='../images/projects/edit_icon_new.png' height='' width='' style='cursor:pointer' onclick=\"editMerchant('"+merchantTable[i].id+"','"+merchantTable[i].merchant+"')\" /><img id='view_"+merchantTable[i].id+"' alt='Delete' src="+active+" height='' width='20px' style='cursor:pointer; margin-left: 4px;' onclick=\"merchantDelete('"+merchantTable[i].id+"','"+merchantTable[i].merchant+"','"+merchantTable[i].status+"')\" /></td> <td><input id="+merchName+" type='text' class='textBox'  style='width: 245px' value='"+merchantTable[i].merchant+"' ></td><td >"+merchantTable[i].stores+"</td><td >"+merchantTable[i].date+"</td></tr>");
			document.getElementById(merchName).disabled = true;
		}
	}
	$('#loaderdiv').hide();	
}

function merchantDelete(merchantId,merchantName,status){
	var message = "";
	var confirm = "";
	if(status == "InActive" ){
		message = "Are you sure you want to activate ";
		confirm = "Confirm Retailer Activation";
	}
	if(status == "Active" ){
		message = "Are you sure you want to inactivate ";
		confirm = "Confirm Retailer Closure";
	}
	$('#loaderdiv').show();
//	alert("delStoreId---- " + delStoreId)
	jConfirm(message +merchantName +' ?', confirm, function(r) {
	  //  jAlert('Confirmed: ' + r, 'Confirmation Results');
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
				   "action" : "merchantInactive",
				   "status" : status,
				   "merchantId" : merchantId
			     },
			success : function(data, textStatus) 
			{
				
				$('#loaderdiv').hide();
				loadMerchantList();
				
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

function editMerchant(merchantId,merchantName){
//	var id = "merchantName"+merchantId;
//	alert(" Hello " + id);
	
	document.getElementById("merchName"+merchantId).disabled = false;
	document.getElementById("merchName"+merchantId).onchange = function() {
		var name = document.getElementById("merchName"+merchantId).value;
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
				   "action" : "editMerchant",
				   "name" : encodeURIComponent(name),
				   "merchantId": merchantId
				 },
			success : function(data, textStatus) 
					{
					loadMerchantList();						 
					$('#loaderdiv').hide();
					},
			error : function(xhr, textStatus, errorThrown) {
						alert("fail...");
						$('#loaderdiv').hide();
						
					}
				});
		//loadMerchantList();	
	};

	
		
//	document.getElementById("edit_"+merchantId).src="../images/home/move_icon.png";
}

function saveMerchant(){
	var currentDate = new Date();
	$("#creationDate").datepickerWB("setDate", currentDate);

	 $( "#dialog" ).dialog({
		 resizable: false,
		 height:400,
		 width:560,
		 modal: true,
		 open: function(event, ui) { $(".ui-dialog-titlebar-close").hide();
		 	$(document.getElementById('repDropDown')).multipleSelect('uncheckAll');
		 	$(document.getElementById('terDropDown')).multipleSelect('uncheckAll');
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
		            	   createMerchant();
		            	   $( this ).dialog('destroy');
		               }
		           }
		       ]
		 });
	
}

function createMerchant(){
	var merchantName = "";
	var creationDate = "";
	var date = new Date();
	var dateString = (date.getMonth() + 1) + "/" + date.getDate() + "/" + date.getFullYear().toString().substr(2,2);

	merchantName = document.getElementById('merchantName').value;
	creationDate = document.getElementById('creationDate').value;
	if(creationDate != null && creationDate.trim().length != "" && creationDate != undefined){
		
	}
	else{
		creationDate = dateString;
	}
	if(merchantName != null && merchantName.trim().length != "" && merchantName != undefined){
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
				   "action" : "saveMerchant",
				   "name" : encodeURIComponent(merchantName),
				   "date": encodeURIComponent(creationDate)
				 },
			success : function(data, textStatus) 
					{
					loadMerchantList();						 
					$('#loaderdiv').hide();
					},
			error : function(xhr, textStatus, errorThrown) {
						alert("fail...");
						$('#loaderdiv').hide();
						
					}
				});
		
	}else{
		$('#loaderdiv').show();
		alert('Please enter Retailer name');
		$('#loaderdiv').hide();
	}
		
}
