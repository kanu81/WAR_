function showOrHideDBList(flag) {
	//alert(flag + ", " + document.getElementById('dbListLeft').style.width);
	//alert(document.getElementById('dbListLeft').style.width);
	//$(".DTFC_LeftBodyLiner").css({"width":"auto","height":"675px","overflow":"hidden"});
	if(flag == "db") {
		if(document.getElementById('dbListLeft').style.width == "5%") {
			document.getElementById('dbListLeft').style.width = "20%";
			document.getElementById('reportsListRight').style.width = "80%";
			document.getElementById('collapsedTable').style.display = "none";
			document.getElementById('expandedTable').style.display = "block";
			document.getElementById('expandedTable').style.display = "";
			$("#dbListLeftPanelDiv").getNiceScroll().resize();
			//resizeScrollBar();
		}
	}
	else {
		if (document.getElementById('dbListLeft').style.width == "20%") {
			document.getElementById('dbListLeft').style.width = "5%";
			document.getElementById('reportsListRight').style.width = "95%";
			document.getElementById('collapsedTable').style.display = "block";
			document.getElementById('expandedTable').style.display = "none";
			//$("#dbListLeftPanelDiv").getNiceScroll().resize();
			if($("#dbListLeftPanelDiv") != null && $("#dbListLeftPanelDiv").getNiceScroll()){
		        $("#dbListLeftPanelDiv").getNiceScroll().hide();
		    }
			showOrHideDBTitles('none');
			//resizeScrollBar();
			
		} else {
			
			document.getElementById('dbListLeft').style.width = "20%";
			document.getElementById('reportsListRight').style.width = "80%";
			document.getElementById('collapsedTable').style.display = "none";
			document.getElementById('expandedTable').style.display = "block";
			document.getElementById('expandedTable').style.display = "";
			$("#dbListLeftPanelDiv").getNiceScroll().show();
			//$("#dbListLeftPanelDiv").getNiceScroll().resize();
			showOrHideDBTitles('');
			//resizeScrollBar();
			
		}
	}
}

menu_status = new Array();
function showHideDBPages(theid) {
	if (document.getElementById) {
		var switch_id = document.getElementById(theid);
			document.getElementById('dbListLeft').style.width = "20%";
			document.getElementById('reportsListRight').style.width = "80%";
			document.getElementById('collapsedTable').style.display = "none";
			document.getElementById('expandedTable').style.display = "block";
			document.getElementById('expandedTable').style.display = "";
			$("#dbListLeftPanelDiv").getNiceScroll().resize();
			
			showOrHideDBTitles('');
		if (menu_status[theid] != 'show') {
			switch_id.className = 'show';
			menu_status[theid] = 'show';
			document.getElementById(theid + 'PlusOrMinus').src = "../images/home/minus.png";
		} else {
			switch_id.className = 'hide';
			menu_status[theid] = 'hide';
			document.getElementById(theid + 'PlusOrMinus').src = "../images/home/plus.png";
		}
	}
}

function showOrHideDBTitles(flag) {
	var prmtColBtnDiv	=	document.getElementsByClassName('dashBoardDivBlock2');
	var prmtColBtnDiv1	=	document.getElementsByClassName('dashBoardDivBlock3');
	var prmtColBtnSubDiv=   document.getElementsByClassName('submenu');
	
	for(var ctr = 0; ctr < prmtColBtnDiv.length; ctr++) {
		prmtColBtnDiv[ctr].style.display	=	flag;
	}
		
	for(var ctr1 = 0; ctr1 < prmtColBtnDiv1.length; ctr1++) {
		prmtColBtnDiv1[ctr1].style.display	=	flag;
	}
	
	for(var ctr2 = 0; ctr2 < prmtColBtnSubDiv.length; ctr2++) {
		prmtColBtnSubDiv[ctr2].style.display	=	flag;
	}
}

function resizeScrollBar(){
	var reports = localPageJson.reports;
	for(reportInd in reports){
		var reportId = reports[reportInd].reportId;
		var reportViewType = reports[reportInd].reportViewType;
		var divId = "#div_"+reportId+"_"+reportViewType;
		$(divId).getNiceScroll().resize();
	}
	$(".fht-tbody").getNiceScroll().resize();
	$("#detailsTabbedView").getNiceScroll().resize();
	$("#masterReport").getNiceScroll().resize();//actionsDiv
	$("#actionsDiv").getNiceScroll().resize();
}
