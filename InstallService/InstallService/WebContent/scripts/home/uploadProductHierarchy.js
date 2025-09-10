var projectTypeList;
var projectInfo;
var selectedStores;
function uploadProductHierarchy(){
	
	$('#loaderdiv').show();
	$("#data").load("uploadProductHierarchy.html",function()
	{
		showDBAndPageTitleOnTopOfReports("Upload Product Hierarchy","","uploadProductHierarchy()");
		$('#loaderdiv').hide();
	});
}

function onDownloadExcelTemplate()
{
	window.open("../DownloadExcelTemplate?fileName=ProductHierarchyTemplate.xlsx","_blank");
}

function onUploadExcelHierarchy()
{
	$('#loaderdiv').show();
	
	var uploadedFiles = new FormData();
	
	uploadedFiles.append('fileName', document.getElementById("uploadStoreExcel").value);
	uploadedFiles.append('file',$("#uploadStoreExcel")[0].files[0]);
		
	
    $.ajax({
		type : "POST",
		dataType : 'json',
		async : true,
		url : "../UploadHierarchyServlet",
		headers : {
			"cache-control" : "no-cache"
		},		
		processData: false,
		contentType: false,
		data: uploadedFiles,		
		success : function(data, textStatus) 
		{
			$('#loaderdiv').hide();
			jAlert("File uploaded successfully.",'Success');
		},
		error : function(xhr, textStatus, errorThrown) {
			//save = "false";
			//errorMessage = "<table style='width:100%; height:100%;background-color:#fff; border-radius:15px;'><tr><td styel='width:100%; height:100%;' align='center' valign='center'><span style='color:red'>Sorry, Requested action cannot be performed.</span></td></tr></table>";
			alert("File upload failed.. plz try again.");
			//document.getElementById('data').innerHTML = errorMessage;
			//displayMsg();
		}
	});
}



