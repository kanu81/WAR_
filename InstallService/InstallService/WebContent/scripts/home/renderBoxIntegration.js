function renderBoxIntegration(){
	var quickActionContent	=	document.getElementById('boxIntegration');
	quickActionContent.innerHTML = "";
	var BoxDiv=document.createElement('BoxDiv');	
	BoxDiv.innerHTML	=	
				"<table style=\"width:100%; height:100%;\">" +
					"<tr>" +
						"<td style=\"width:100%;\" align=\"center\"><img id=\"boxInnerIcon\" src=\"../images/home/box_img.jpg\" /></td>" +
					"</tr>" +
					"<tr>" +
						"<td id=\"boxShowFiles\" style=\"width:100%;height:100%;\" align=\"center\" valign=\"middle\"><!--a href='#' onclick=\"treeViewBox('getBoxURL', '', 'N', '0');\" style=\"margin-left:10px;\">Show Files</a-->" +
						"<span id=\"boxUserName\" />" +
						"</td>" +
						"<td id=\"boxSignIn\" style=\"width:100%;height:100%;display:none;\" align=\"center\" valign=\"middle\"><a href='#' onclick=\"treeViewBox('getBoxURL', '', 'Y', '0');\" style=\"margin-left:10px;\">Sign In</a></td>" +
					"</tr>" +
					"<tr>" +
						"<td id=\"boxDiffAcc\" style=\"width:100%;height:100%;display:none;\" align=\"center\" valign=\"middle\"><a href='#'onclick=\"treeViewBox('getBoxURL', '', 'Y', '0');\">Sign in as different User ? </a></td>" +
					"</tr>" +
				"</table>";
	var filesDiv = document.createElement("div");
	filesDiv.setAttribute("id","filesDiv");
	filesDiv.setAttribute("style","display:none; border: 2px solid #0d73ff; height: 100%;overflow:'';");//height: 400px; overflow:scroll;
	filesDiv.innerHTML = '<div id="MainContainer"><div id=\"StudentTree\"><div id=\"BoxHeaderDiv\" style="height: 45px;background-color:#0d73ff;"><table style="width:100%;height:113%;color:#fff;"><tr id="boxFoldersBreadCrumb"><td style="height:100%;" valign=\"middle\" id=\"breadCrumDiv\" ><span id=\"breadCrumbChild_0\" onclick=\"showFolderContent(\'0\', \'\');\" class=\"breadCrumDiv\">&nbsp;&nbsp;All Files</span><td></tr></table></div><div id=\"BoxContentDiv\"></div></div></div>';
	
	BoxDiv.appendChild(filesDiv);
	quickActionContent.appendChild(BoxDiv);
	//showTree();
}