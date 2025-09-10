function showLoaderInReports(srcDiv) {
	var baseDiv = document.getElementById(srcDiv);
	
	var loader = document.createElement("img");
	loader.setAttribute("src","../images/home/loader_square.gif");
	baseDiv.innerHTML = "";
	
	var table 	= document.createElement("table");
	var tr 		= document.createElement("tr");
	var td 		= document.createElement("td");
	
	table.setAttribute("style","width:100%; height:100%;");
	td.setAttribute("style","width:100%; height:100%;");
	
	td.setAttribute("valign","center");
	td.setAttribute("align","center");
	
	td.appendChild(loader);
	tr.appendChild(td);
	table.appendChild(tr);
	
	baseDiv.appendChild(table);
}