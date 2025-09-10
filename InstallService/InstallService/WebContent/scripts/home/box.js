function getBoxLoginDetails() {
	//alert("bachi....");
	$.ajax({
	    type: 'POST',
		dataType: 'json',
		headers : { "cache-control": "no-cache" },
		url: "../BoxLoginDetailsServlet",												
        async: false,
        success : function(data) {
        	//alert(JSON.stringify(data));
			if(data && !data.success && data.code === 1000){
				jAlert("Unable to  fetch the Dropbox URL. Please Try again!", dialog_failure, function(r) {
					window.location = "";
				});
			}
			else if(data && data.success){
				if(data.boxUserName != null && data.boxUserName != "") {
					showBoxOptionsOnTopBar('Y');
					document.getElementById("boxUserName").innerHTML 	=	"Logged in as " + data.boxUserName;
				}
				else {
					showBoxOptionsOnTopBar('N');
					document.getElementById("boxUserName").innerHTML 	=	"";
				}
			}
		},
		error : function(xhr, textStatus, errorThrown) {
			alert("testing....");
		}
	});
}

function treeViewBox(requestType, boxAuthCode, isFreshLogin, folderOrFileId)
{
	//$("#LoadingImage").show();
	//dashboardTitle= document.getElementById('dashboardTitleTextBox').value;
	//alert("bachi....");
	if(requestType == "CreateJSON" && boxAuthCode == "") {
		boxAuthCode	= localStorage.getItem("boxAuthCode");
	}
	
	document.getElementById("boxInnerIcon").src	=	"../images/home/box_loader.gif";
	
	//alert(isFreshLogin);
	
	$.ajax({
	    type: 'POST',
		dataType: 'json',
		headers : { "cache-control": "no-cache" },
		url: "../BoxServlet?requestType="+requestType+	"&boxAuthCode=" + boxAuthCode +	"&sourceType=box&isFreshLogin="+isFreshLogin+"&folderOrFileId="+folderOrFileId,												
        async: false,
        success : function(data) {
        	
					if(data && !data.success && data.code === 1000){
						jAlert("Unable to  fetch the Dropbox URL. Please Try again!", dialog_failure, function(r) {
							window.location = "";
						});
					}else if(data && data.success){
						//alert(JSON.stringify(data));		
						if(data.URL != null && data.URL != ""){
							dropboxURL =data.URL; 
							window.open (dropboxURL,'_self',false);
							//mywindow = window.open(dropboxURL, "Dropbox", "location=1,status=1,scrollbars=1,  width=600,height=600");
							//$('#openDropBoxPopup').hide();
						}
						else if(data.boxUserInfo != null && data.boxUserInfo != "" && data.boxUserInfo != "null") {
							//alert("Bachi....");
							//alert(data.boxUserInfo);
							document.getElementById("boxInnerIcon").src	=	"../images/home/box_img.jpg";
							//document.getElementById("loaderImg").style.display	=	"none";
							document.getElementById("boxUserName").innerHTML 	=	"Logged in as " + data.boxUserInfo;
						}
						else if(data.boxResp != null && data.boxResp != ""){
							//alert(JSON.stringify(data.boxResp)); 
							document.getElementById("boxInnerIcon").src	=	"../images/home/box_img.jpg";
							document.getElementById("loaderImg").style.display	=	"none";
							showBoxOptionsOnTopBar('Y');
							showPopUpTreeView();
							//showTree(data.boxResp);//This method can be used to show data in treeview
							//alert(JSON.stringify(data.boxResp));
							showBoxFilesAndFolders(data.boxResp);
							//mywindow = window.open(dropboxURL, "Dropbox", "location=1,status=1,scrollbars=1,  width=600,height=600");
							//$('#openDropBoxPopup').hide();
						}
						else{
							alert("test: " + JSON.stringify(data.boxResp)); 
							//alert(data.boxResp); 
						}
					}
				}
		});	 
}

function showBoxFilesAndFoldersInPublishProjectDiv(boxRespString) {
	 //alert(JSON.stringify(boxRespString));
	 
	 var BoxContentDiv = document.getElementById("boxFiles");
	 
	 var filesAndFoldersDiv = document.createElement("table"); 
	 var hr = document.createElement("hr");
	 filesAndFoldersDiv.setAttribute("style", "width:95%; margin-left:10px;margin-right:10px;margin-top:10px;border-radius:10px;border: solid 1px #000;");
	 hr.setAttribute("style", "width:100%;display: block;margin-top: 0.5em;margin-bottom: 0.5em;margin-left: auto;margin-right: auto;border-style: inset;border-width: 1px;background: #000;");
	 
	 for (x in boxRespString.entries) 
	 {
	  var tr = document.createElement("tr");
	  var tdFolderOrFileIcon = document.createElement("td");
	  var tdFolderOrFileName = document.createElement("td");
	  
	  tdFolderOrFileIcon.setAttribute("style", "width:7%; padding: 10px; border-bottom: solid 1px #6D7B8D;");
	  tdFolderOrFileName.setAttribute("style", "width:88%; padding: 5px; color:#000;border-bottom: solid 1px #6D7B8D; cursor: pointer;");
	  
	  tdFolderOrFileIcon.setAttribute("onmouseover", "this.style.backgroundColor = '#f1f1f1';");
	  tdFolderOrFileName.setAttribute("onmouseover", "this.style.backgroundColor = '#f1f1f1';");
	  
	  tdFolderOrFileIcon.setAttribute("onmouseout", "this.style.backgroundColor = '#fff';");
	  tdFolderOrFileName.setAttribute("onmouseout", "this.style.backgroundColor = '#fff';");
	  
	  var img = document.createElement("img");
	  
	  
	  tdFolderOrFileIcon.appendChild(img);
	  tdFolderOrFileName.innerHTML = boxRespString.entries[x].name;
	  
	  if(boxRespString.entries[x].type == "file") {
	   var imgName = getImageName(boxRespString.entries[x].name);
	   img.setAttribute("src", "../images/boxIcons/" + imgName);
	   //tdFolderOrFileName.setAttribute("onClick", "downloadFile('"+boxRespString.entries[x].id+ "')");
	  }
	  else {
	   img.setAttribute("src", "../images/boxIcons/folder-closed.jpg");
	   //tdFolderOrFileName.setAttribute("onClick", "showFolderContent('"+boxRespString.entries[x].id+ "', '"+boxRespString.entries[x].name+ "')");
	  }
	  
	  tr.appendChild(tdFolderOrFileIcon);
	  tr.appendChild(tdFolderOrFileName);
	  
	  filesAndFoldersDiv.appendChild(tr);
	 }
	 
	 
	 BoxContentDiv.appendChild(filesAndFoldersDiv);
	 //dataDiv.appendChild(hr);
	 
	}

function showBoxFilesAndFolders(boxRespString) {
	//alert(boxRespString.total_count);
	//$("#BoxContentDiv").html("");
	var dataDiv = document.getElementById("BoxContentDiv");
	dataDiv.innerHTML	=	"";
	
	var filesAndFoldersDiv = document.createElement("table"); 
	var hr = document.createElement("hr");
	filesAndFoldersDiv.setAttribute("style", "width:95%; margin-left:10px;margin-right:10px;");
	hr.setAttribute("style", "width:100%;display: block;margin-top: 0.5em;margin-bottom: 0.5em;margin-left: auto;margin-right: auto;border-style: inset;border-width: 1px;background: #000;");
	
	for (x in boxRespString.entries) 
	{
		var tr = document.createElement("tr");
		var tdFolderOrFileIcon = document.createElement("td");
		var tdFolderOrFileName = document.createElement("td");
		
		tdFolderOrFileIcon.setAttribute("style", "width:7%; padding: 10px; border-bottom: solid 1px #6D7B8D;");
		tdFolderOrFileName.setAttribute("style", "width:88%; padding: 5px; color:#000;border-bottom: solid 1px #6D7B8D; cursor: pointer;");
		
		tdFolderOrFileIcon.setAttribute("onmouseover", "this.style.backgroundColor = '#f1f1f1';");
		tdFolderOrFileName.setAttribute("onmouseover", "this.style.backgroundColor = '#f1f1f1';");
		
		tdFolderOrFileIcon.setAttribute("onmouseout", "this.style.backgroundColor = '#fff';");
		tdFolderOrFileName.setAttribute("onmouseout", "this.style.backgroundColor = '#fff';");
		
		var img = document.createElement("img");
		
		
		tdFolderOrFileIcon.appendChild(img);
		tdFolderOrFileName.innerHTML = boxRespString.entries[x].name;
		
		if(boxRespString.entries[x].type == "file") {
			var imgName	=	getImageName(boxRespString.entries[x].name);
			img.setAttribute("src", "../images/boxIcons/" + imgName);
			tdFolderOrFileName.setAttribute("onClick", "downloadFile('"+boxRespString.entries[x].id+ "')");
		}
		else {
			img.setAttribute("src", "../images/boxIcons/folder-closed.jpg");
			tdFolderOrFileName.setAttribute("onClick", "showFolderContent('"+boxRespString.entries[x].id+ "', '"+boxRespString.entries[x].name+ "')");
		}
		
		tr.appendChild(tdFolderOrFileIcon);
		tr.appendChild(tdFolderOrFileName);
		
		filesAndFoldersDiv.appendChild(tr);
	}
	
	
	dataDiv.appendChild(filesAndFoldersDiv);
	//dataDiv.appendChild(hr);
	
}

function showPopUpTreeView() {
	
	document.getElementById("filesDiv").style.display = "block";
	var parentNode = document.getElementById("filesDiv").parentNode;
	
	var divEle = document.getElementById("filesDiv");
	 
	document.getElementById("light1").style.top =  "18%";
	document.getElementById("light1").style.maxWidth =  "50%";
	document.getElementById("light1").style.height =  "80%";
	document.getElementById("light1").style.left =  "25%";
	 
	document.getElementById("commentsDiv").style.height =  "100%";
	document.getElementById("commentsDiv").innerHTML = "";
	document.getElementById("commentsDiv").appendChild(divEle);

	$("#lightBoxFade1").fadeIn();
    $("#light1").fadeIn();

    document.getElementById('commentClose').onclick=function()
    {
    	//alert("close..");
    	parentNode.appendChild(divEle);
    	document.getElementById("filesDiv").style.display = "none";
    	document.getElementById("light1").style.height =  "";
    	$("#light1").fadeOut();
		lightbox_close();
    };
    document.getElementById('lightBoxFade1').onclick=function()
    {
    	parentNode.appendChild(divEle);
    	document.getElementById("filesDiv").style.display = "none";
    	document.getElementById("light1").style.height =  "";
    	$("#light1").fadeOut(10);
		lightbox_close();
    };
   
    $("#filesDiv").niceScroll({touchbehavior:false,cursorcolor:"#6D7B8D",cursoropacitymax:0.6,cursorwidth:15,cursorminheight:20,background:'transparent'});
	 
    function lightbox_close()
    {
    	
    	$("#light1").fadeOut(10);
    	$("#lightBoxFade1").fadeOut(10);
    }	 	
}


function showFolderContent(folderId, folderName) {
	var folderNameActual	=	folderName;
	if(folderName.length > 20)
    {
		folderName = folderName.substring(0, 18)+"..";
    }
	
	//============ Enable process indication(Loader) ==============//
	//document.getElementById("loaderImg").style.display	=	"block";
	
	//++++++++++++ Reset existing breadcrumb context ++++++++++++++//
	if(document.getElementById("breadCrumbChild_"+folderId) != null) {
		removeNextSiblings("breadCrumbChild_"+folderId);
	}
	//=============================================================//
	
	//+++++++ Reset existing folder content since we have clicked on other folder +++++++++++//
	var dataDiv = document.getElementById("BoxContentDiv");
	dataDiv.innerHTML	=	"";
	var bodyDiv = document.createElement("table");
	var tr = document.createElement("tr");
	var td = document.createElement("td");
	
	bodyDiv.setAttribute("style", "width:100%; height: 100%;");
	td.setAttribute("style", "width:100%; height: 100%;	vertical-align: middle;");
	td.setAttribute("align", "center");
	td.setAttribute("valign", "middle");
	
	var img = document.createElement("img");
	img.setAttribute("src", "../images/home/ajax-loader.gif");
	td.appendChild(img);
	tr.appendChild(td);
	bodyDiv.appendChild(tr);
	dataDiv.appendChild(bodyDiv);
	//=============================================================//
	
	var boxFoldersNameContainer	=	document.getElementById("breadCrumDiv");
	
	var folderNameLocal	=	"";
	if(folderName == "") {//Very first tab of breadcrumb clicked
		boxFoldersNameContainer.innerHTML	=	"";		
		folderNameLocal	=	"&nbsp;&nbsp;All Files";
	}
	else {//Clicked on other than First tab of breadcrumb tab clicked
		folderNameLocal	=	"&nbsp;" + folderName;
	}
	
	//======= Create and Add new Breadcrumb tab for clicked folder ==========// 	
	var boxFolderName = document.createElement("span");
	boxFolderName.setAttribute("class", "breadCrumDiv");
	boxFolderName.setAttribute("onClick", "showFolderContent('"+folderId+ "', '"+folderName+ "')");
	boxFolderName.setAttribute("id", "breadCrumbChild_"+folderId);
	boxFolderName.setAttribute("title", folderNameActual);
	boxFolderName.innerHTML	=	folderNameLocal;	
	boxFoldersNameContainer.appendChild(boxFolderName);
	//=================================================================//
	
	//=======	Actual folder content fetching logic goes here ========//
	treeViewBox('getBoxURL', '', 'N', folderId);
	//================================================================//
	
}

function removeNextSiblings(siblingId) {
	var obj	=	document.getElementById(siblingId);
	if(obj.nextSibling != null) {
		var nxtSibId	=	obj.nextSibling.getAttribute('id');
		obj.parentNode.removeChild(obj);
		removeNextSiblings(nxtSibId);
		
	}
	else {
		obj.parentNode.removeChild(obj);
	}
}

function getImageName(fileName) {
	//alert(fileName + " ==> " + fileName.indexOf(".jpg"));
	if(fileName.indexOf(".jpg") != -1 || fileName.indexOf(".JPG") != -1 || fileName.indexOf(".jpeg") != -1 || fileName.indexOf(".JPEG") != -1) {
		return	"jpg.png";
	}
	if(fileName.indexOf(".png") != -1 || fileName.indexOf(".PNG") != -1) {
		return	"png.png";
	}
	if(fileName.indexOf(".gif") != -1 || fileName.indexOf(".GIF") != -1) {
		return	"gif.png";
	}
	if(fileName.indexOf(".doc") != -1 || fileName.indexOf(".DOC") != -1) {
		return	"doc.png";
	}
	if(fileName.indexOf(".pdf") != -1 || fileName.indexOf(".PDF") != -1) {
		return	"pdf.png";
	}
	if(fileName.indexOf(".ppt") != -1 || fileName.indexOf(".PPT") != -1 || fileName.indexOf(".pptx") != -1 || fileName.indexOf(".PPTX") != -1) {
		return	"ppt.png";
	}
	if(fileName.indexOf(".txt") != -1 || fileName.indexOf(".TXT") != -1) {
		return	"txt.png";
	}
	if(fileName.indexOf(".xls") != -1 || fileName.indexOf(".XLS") != -1 || fileName.indexOf(".xlsx") != -1 || fileName.indexOf(".XLSX") != -1) {
		return	"xls.png";
	}	
	if(fileName.indexOf(".mp3") != -1 || fileName.indexOf(".MP3") != -1) {
		return	"audio.png";
	}
	if(fileName.indexOf(".mp4") != -1 || fileName.indexOf(".MP4") != -1 || fileName.indexOf(".mov") != -1 || fileName.indexOf(".MOV") != -1 || fileName.indexOf(".3gp") != -1 || fileName.indexOf(".3GP") != -1 || fileName.indexOf(".avi") != -1 || fileName.indexOf(".AVI") != -1) {
		return	"video.png";
	}
	if(fileName.indexOf(".jar") != -1 || fileName.indexOf(".JAR") != -1) {
		return	"jar.png";
	}
	if(fileName.indexOf(".zip") != -1 || fileName.indexOf(".ZIP") != -1 || fileName.indexOf(".tar") != -1 || fileName.indexOf(".TAR") != -1 || fileName.indexOf(".7z") != -1 || fileName.indexOf(".7Z") != -1) {
		return	"zip.png";
	}
	else {
		return	"file.jpg";
	}
}

