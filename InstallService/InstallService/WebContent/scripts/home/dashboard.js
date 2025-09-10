function getDashboardsList() {
	//alert("getDashboardsList");
	$.ajax({
		type : "GET",
		dataType : 'json',
		url : "../DashboardMetadataServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			if(data.msg == "Session Expired"){
				document.location.href="./SessionExpiredLogout.html";
			}
			var dashboardList = data.msg.dashboards;
			createDashboardDiv(dashboardList);
			showUserNameOnTopBar(data.userName);
			//showBoxOptionsOnTopBar(data.msg.isBoxLoggedIn);
			//showBoxUserNameOnTopbar(data.msg.boxUserName);
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "Unable to save Dashboard";
			//alert("fail...");
		}
	});
}



function createDashboardDiv(dl) {
	var baseDiv = document.getElementById('dbListLeftPanelDiv');
	$("#dbListLeftPanelDiv").niceScroll({touchbehavior:false,cursorcolor:"#6D7B8D",cursoropacitymax:0.6,cursorwidth:15,cursorminheight:20});
	var innerDiv = document.createElement("div");
	dlist = dl;
	/*<table class="dashBoardDiv" onclick="showHideDBPages('mymenu1')"><tr><td class="dashBoardDivBlock1"><img alt="" src="../images/home/db_icon_1.png" style="margin-right:5px;" /></td><td class="dashBoardDivBlock2">Menu 1</td><td class="dashBoardDivBlock3"><img id="mymenu1PlusOrMinus" src="../images/home/plus.png" /></td></tr></table>
	<div id="mymenu1" class="hide">
	        <a style="text-decoration: none;" class="submenu"><img src="../images/home/img_arrow_small.png" /> &nbsp;  Link One here</a>	        
	    </div>
		<img style="margin-top: 5px; margin-bottom: 5px;" src="../images/home/db_seperation_list.png">*/
	var loadFirstPage = false;
	for (x in dl) {
		var table = document.createElement("table");
		var tr = document.createElement("tr");
		var td1 = document.createElement("td");
		var td2 = document.createElement("td");
		var td3 = document.createElement("td");
		var imgDBIcon = document.createElement("img");
		var imgPlusOrMinus = document.createElement("img");
		var divPages = document.createElement("div");
		var imgPageLeftArrow = document.createElement("img");
		var imgDBSeparator = document.createElement("img");
		var hr = document.createElement("hr");
		table.setAttribute("class", "dashBoardDivShow");
		table.setAttribute("onclick", "showHideDBPages('db_" + dl[x].id
				+ "', showOrHideDBList('db'))");
		
		td1.setAttribute("class", "dashBoardDivBlock1");//DB icon
		td2.setAttribute("class", "dashBoardDivBlock2");//DB name
		td3.setAttribute("class", "dashBoardDivBlock3");//Plus or Minus Symbol

		td2.setAttribute("id", "dbname_" + x);

		imgDBIcon.setAttribute("src", "../images/home/" + dl[x].imgName);
		imgPlusOrMinus.setAttribute("src", "../images/home/plus.png");
		imgPlusOrMinus.setAttribute("id", "db_" + dl[x].id + "PlusOrMinus");

		imgDBSeparator.setAttribute("style",
				"margin-top: 5px; margin-bottom: 5px;");
		imgDBSeparator.setAttribute("src",
				"../images/home/db_seperation_list.png");

		td1.appendChild(imgDBIcon);
		td2.setAttribute("title",dl[x].name);
		var dashboardName = dl[x].name;
		if(dashboardName.length > 20)
        {
			dashboardName = dashboardName.substring(0, 17)+"...";
        }
		
		td2.innerHTML = dashboardName;
		td3.appendChild(imgPlusOrMinus);

		tr.appendChild(td1);
		tr.appendChild(td2);
		tr.appendChild(td3);

		table.appendChild(tr);


		divPages.setAttribute("id", "db_" + dl[x].id);
		divPages.setAttribute("class", "hide");

		
		var pages = dl[x].dashboardPages;
		for ( var itr = 0; itr < pages.length; itr++) {

			var a = document.createElement("a");
			var pageLeftArrow = document.createElement("img");
			var span = document.createElement("span");

			a.setAttribute("style", "text-decoration: none;cursor: pointer;");
			a.setAttribute("class", "submenu");
			if(pages[itr].pageName.length > 25){
				a.setAttribute("style", "height : 40px;text-decoration: none;cursor: pointer;");
			}
			a.setAttribute("id", "db_" + x + "page_" + itr + "_a");
			
			a.setAttribute("title",pages[itr].pageName);
			a.setAttribute("onclick", "renderPage('" + pages[itr].pageId
					+ "'), onSelectingPage('" + x
					+ "','" + itr + "')");
			pageLeftArrow.setAttribute("src",
					"../images/home/img_arrow_small.png");

			pageLeftArrow.setAttribute("id", "db_" + x + "page_" + itr
					+ "_img");

			if(pages[itr].pageName != null && pages[itr].pageName.length > 25){
				span.innerHTML = "&nbsp; " + pages[itr].pageName.substring(0,22)+ "...";
			}else{
				span.innerHTML = "&nbsp; " + pages[itr].pageName;
			}
			//alert("Adding page "+pages[itr].pageName + " to dashboard "+dl[x].name);
			a.appendChild(pageLeftArrow);
			a.appendChild(span);

			divPages.appendChild(a);
			//Render very first page in first dashboard report
			if (!loadFirstPage) {//Will check this boolean flag to render first visible page in dashboard metadata
				loadFirstPage = true;
				renderPage(pages[itr].pageId);//Call render report method
			}

		}
		//alert("dashboardName:"+pages.length);
		
		if(pages.length > 0){
			innerDiv.appendChild(table);
			innerDiv.appendChild(divPages);
			innerDiv.appendChild(hr);
			//innerDiv.appendChild(imgDBSeparator);
		}		
	}
	
	baseDiv.appendChild(innerDiv);
	onSelectingPage(0, 0);
}





function onSelectingPage(dbId, pagePos) {

	for (dx in dlist) {

		var pages = dlist[dx].dashboardPages;
		if(pages.length > 0){
		var dbNameTd = document.getElementById("dbname_" + dx);
		if (dx == dbId) {
			dbNameTd.style.color = '#006bff';
			dbNameTd.setAttribute("onmouseover","this.style.color = '#006bff';");
			dbNameTd.setAttribute("onmouseout","this.style.color = '#006bff';");
		} else {
			dbNameTd.style.color = '#000000';
			dbNameTd.setAttribute("onmouseover","this.style.color = '#006bff';");
			dbNameTd.setAttribute("onmouseout","this.style.color = '#000000';");
		}
		for ( var itr = 0; itr < pages.length; itr++) {

			var baseAnchor = document.getElementById("db_" + dx + "page_" + itr + "_a");
			if(baseAnchor != null) {
				var baseImage = document.getElementById("db_" + dx + "page_" + itr + "_img");
				if (dx == dbId && itr == pagePos) {
					baseAnchor.style.color = '#006bff';
					baseAnchor.setAttribute("onmouseover","this.style.color = '#006bff';");
					baseAnchor.setAttribute("onmouseout","this.style.color = '#006bff';");
					baseImage.setAttribute("src","../images/home/img_forward_arrow.png");
				} else {
					baseAnchor.style.color = '#000000';
					baseAnchor.setAttribute("onmouseover","this.style.color = '#006bff';");
					baseAnchor.setAttribute("onmouseout","this.style.color = '#000000';");
					baseImage.setAttribute("src","../images/home/img_forward_arrow.png");
				}
			}
		}
	}
	}
}