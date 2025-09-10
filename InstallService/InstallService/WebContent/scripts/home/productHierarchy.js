var val= "";

function loadProductHierarchy()
{
	
	$('#loaderdiv').show();
	$("#data").load("productHierarchy.html",function()
	{
		
		showDBAndPageTitleOnTopOfReports("View Product Hierarchy","","loadProductHierarchy()");
		loadTabsInProductHierarchy();
		
		loadProductHierarchyDropDowns();
		
	});
}

function loadTabsInProductHierarchy()
{
	$('#designerTab').hide();
	$('#developerTab').hide();
	$('#promosTab').hide();
	$('#dataSourceTabs div:first').show();
	
	$('#dataSourceTabs ul li:first').addClass('active');
	$('#dataSourceTabs ul li a').click(function(){
	$('#dataSourceTabs ul li').removeClass('active');
	$(this).parent().addClass('active');
	var currentTab = $(this).attr('href');
	$('#designerTab').hide();
	$('#developerTab').hide();
	$('#promosTab').hide();
	if(currentTab == '#developerTab')
	{
		$('#developerTab').show();
		$('#designerTab').hide();
		$('#promosTab').hide();
	}
	else if(currentTab == '#designerTab')
	{
		$('#developerTab').hide();
		$('#designerTab').show();
		$('#promosTab').hide();
	}else{
		$('#developerTab').hide();
		$('#designerTab').hide();
		$('#promosTab').show();
	}
	
	return false;
	});
}

function loadProductList()
{
	$('#loaderdiv').show();
	
    $.ajax({
		type : "POST",
		dataType : 'json',
		async : false,
		url : "../ProductHierarchyServlet",
		headers : {
			"cache-control" : "no-cache"
		},		
		data: {
			"action" : "getProducts",
			"platform": encodeURIComponent($("#platformPd").multipleSelect("getSelects")),
			"type": encodeURIComponent($("#typePd").multipleSelect("getSelects")),
			"product": encodeURIComponent($("#productPd").multipleSelect("getSelects")),
			"title": encodeURIComponent($("#titlePd").multipleSelect("getSelects"))
		},
		success : function(data, textStatus) 
		{
			$('#table_id').dataTable().fnDestroy();
			var elm = document.getElementById('tableBody');
			$(elm).empty();
			if(data.productList != null)
			{
				loadProductTable(data.productList.productList,'tableBody');
			}
			
			$('#table_id').DataTable({
				    responsive: true,
				    "iDisplayLength":25,
				    "bFilter": false
			});
			 
			$("#table_id_wrapper").css({"width":"100%","margin":"5px"});
			$( "table.reference th" ).addClass( "tableHeader" );
			$(".dataTables_scroll").css({"width":"100%"});
			$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
			$("a .current").css({"background-color":"#0770FF"});
			//$("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
			$(".gradeX td").css({"fongt-size":"16px"});
			 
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

function loadInteractiveList()
{
	$('#loaderdiv').show();
	
    $.ajax({
		type : "POST",
		dataType : 'json',
		async : false,
		url : "../ProductHierarchyServlet",
		headers : {
			"cache-control" : "no-cache"
		},		
		data: {
				"action" : "getInteractives",
				"platform": encodeURIComponent($("#platformIn").multipleSelect("getSelects")),
				"model": encodeURIComponent($("#modelIn").multipleSelect("getSelects")),
				"disFeature": encodeURIComponent($("#displayFeatureIn").multipleSelect("getSelects")),
				"title": encodeURIComponent($("#titleIn").multipleSelect("getSelects")),
				"part": encodeURIComponent($("#partIn").multipleSelect("getSelects"))
		},
		success : function(data, textStatus) 
		{
			
			$('#table_id_1').dataTable().fnDestroy();
			var elm = document.getElementById('tableBody1');
			$(elm).empty();
			if(data.interactiveList != null)
			{
				loadInteractiveTable(data.interactiveList.interactiveList,'tableBody1');
			}			
			
			$('#table_id_1').DataTable({
				    responsive: true,
				    "iDisplayLength":25,
				    "bFilter": false
			});
			 
			$("#table_id_1_wrapper").css({"width":"100%","margin":"5px"});
			$( "table.reference th" ).addClass( "tableHeader" );
			$(".dataTables_scroll").css({"width":"100%"});
			$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
			$("a .current").css({"background-color":"#0770FF"});
			//$("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
			$(".gradeX td").css({"fongt-size":"16px"});
			 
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

function loadPromosList()
{
	$('#loaderdiv').show();
	
    $.ajax({
		type : "POST",
		dataType : 'json',
		async : false,
		url : "../ProductHierarchyServlet",
		headers : {
			"cache-control" : "no-cache"
		},		
		data: {
				"action" : "getPromos",
				"platform": encodeURIComponent($("#platformPr").multipleSelect("getSelects")),
				"disArea": encodeURIComponent($("#displayAreaPr").multipleSelect("getSelects")),
				"promo": encodeURIComponent($("#promoPr").multipleSelect("getSelects")),
				"title": encodeURIComponent($("#titlePr").multipleSelect("getSelects"))
		},
		success : function(data, textStatus) 
		{
			$('#table_id_2').dataTable().fnDestroy();
			var elm = document.getElementById('tableBody2');
			$(elm).empty();
			if(data.promoList != null)
			{
				loadPromoTable(data.promoList.promoList,'tableBody2');
			}
			
			$('#table_id_2').DataTable({
				    responsive: true,
				    "iDisplayLength":25,
				    "bFilter": false
			});
			 
			$("#table_id_2_wrapper").css({"width":"100%","margin":"5px"});
			$( "table.reference th" ).addClass( "tableHeader" );
			$(".dataTables_scroll").css({"width":"100%"});
			$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
			$("a .current").css({"background-color":"#0770FF"});
			//$("TH").click($(".dataTables_scrollBody table").find('#thead').css({"height":"0px"}));
			$(".gradeX td").css({"fongt-size":"16px"});
			 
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

function loadProductTable(productList, tbody)
{
	var elm = document.getElementById(tbody);
	$(elm).empty();
	if(productList != null)
	{
		for(var i = 0; productList.length && productList[i]; i++)
		{
			$(elm).append("<tr class='odd gradeX tblTr' style='width:100%'><td class='tblTd'>"+productList[i].platform+"</td> <td class='tblTd'>"+productList[i].type+"</td> <td class='tblTd'>"+productList[i].item+"</td> <td class='tblTd'>"+productList[i].title+"</td></tr>");
		}
	}	
}

function loadInteractiveTable(interactiveList, tbody)
{
	
	var elm = document.getElementById(tbody);
	$(elm).empty();
	if(interactiveList != null)
	{
		for(var i = 0; interactiveList.length && interactiveList[i]; i++)
		{
			$(elm).append("<tr class='odd gradeX tblTr' style='width:100%'><td class='tblTd'>"+interactiveList[i].platform+"</td> <td class='tblTd'>"+interactiveList[i].model+"</td> <td class='tblTd'>"+interactiveList[i].displayFeature+"</td> <td class='tblTd'>"+interactiveList[i].item+"</td> <td class='tblTd'>"+interactiveList[i].title+"</td></tr>");
		}
	}	
}

function loadPromoTable(promoList, tbody)
{
	var elm = document.getElementById(tbody);
	$(elm).empty();
	if(promoList != null)
	{
		for(var i = 0; promoList.length && promoList[i]; i++)
		{
			$(elm).append("<tr class='odd gradeX tblTr' style='width:100%'><td class='tblTd'>"+promoList[i].platform+"</td> <td class='tblTd'>"+promoList[i].displyArea+"</td> <td class='tblTd'>"+promoList[i].item+"</td> <td class='tblTd'>"+promoList[i].title+"</td></tr>");
		}
	}	
}

function loadProductHierarchyDropDowns(){
	$('#loaderdiv').show();
	$.ajax({
		type : "POST",
		dataType : 'json',
		url : "../ProductHierarchyServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		 data: {
			   "action" : "getSearchDropDowns"
			  },
		success : function(data, textStatus) 
		{
			
			
			if(data.platformList != null)
			{
				loadDropDownListInHierarcy('platformPr',data.platformList.platformList);
			}else
			{
				loadDropDownListInHierarcy('platformPr',[]);
			}
			
			if(data.platformList != null)
			{
				loadDropDownListInHierarcy('platformIn',data.platformList.platformList);
			}else
			{
				loadDropDownListInHierarcy('platformIn',[]);
			}
			
			if(data.platformList != null)
			{
				loadDropDownListInHierarcy('platformPd',data.platformList.platformList);
			}else
			{
				loadDropDownListInHierarcy('platformPd',[]);
			}
			
			if(data.modelList != null)
			{
				loadDropDownListInHierarcy('modelIn',data.modelList.modelList);
			}else
			{
				loadDropDownListInHierarcy('modelIn',[]);
			}
			
			if(data.promoList != null)
			{
				loadDropDownListInHierarcy('promoPr',data.promoList.promoList);
			}else
			{
				loadDropDownListInHierarcy('promoPr',[]);
			}
			
			if(data.productList != null)
			{
				loadDropDownListInHierarcy('productPd',data.productList.productList);
			}else
			{
				loadDropDownListInHierarcy('productPd',[]);
			}
			
			if(data.typeList != null)
			{
				loadDropDownListInHierarcy('typePd',data.typeList.typeList);
			}else
			{
				loadDropDownListInHierarcy('typePd',[]);
			}
			
			if(data.titleList != null)
			{
				loadDropDownListInHierarcy('titlePd',data.titleList.titleList);
			}else
			{
				loadDropDownListInHierarcy('titlePd',[]);
			}

			if(data.titleList != null)
			{
				loadDropDownListInHierarcy('titleIn',data.titleList.titleList);
			}else
			{
				loadDropDownListInHierarcy('titleIn',[]);
			}
			
			if(data.titleList != null)
			{
				loadDropDownListInHierarcy('titlePr',data.titleList.titleList);
			}else
			{
				loadDropDownListInHierarcy('titlePr',[]);
			}
			
			if(data.displayAreaList != null)
			{
				loadDropDownListInHierarcy('displayAreaPr',data.displayAreaList.displayAreaList);
			}else
			{
				loadDropDownListInHierarcy('displayAreaPr',[]);
			}
			
			if(data.displayFeatureList != null)
			{
				loadDropDownListInHierarcy('displayFeatureIn',data.displayFeatureList.displayFeatureList);
			}else
			{
				loadDropDownListInHierarcy('displayFeatureIn',[]);
			}
			
			if(data.partList != null)
			{
				loadDropDownListInHierarcy('partIn',data.partList.partList);
			}else
			{
				loadDropDownListInHierarcy('partIn',[]);
			}
			
			
			
			loadProductList();
			loadInteractiveList();
			loadPromosList();
			
			$('#loaderdiv').hide();
			
		},
		error : function(xhr, textStatus, errorThrown) {
			jAlert('Unable to load data', 'Error');
			$('#loaderdiv').hide();
			
		}
	});
}

function onClearOnProductList()
{
	
	$(document.getElementById('platformPd')).multipleSelect('uncheckAll');
	$(document.getElementById('typePd')).multipleSelect('uncheckAll');
	$(document.getElementById('productPd')).multipleSelect('uncheckAll');
	$(document.getElementById('titlePd')).multipleSelect('uncheckAll');
	
	loadProductList();
}

function onClearOnInteractiveList()
{
	
	$(document.getElementById('platformIn')).multipleSelect('uncheckAll');
	$(document.getElementById('typePd')).multipleSelect('uncheckAll');
	$(document.getElementById('displayFeatureIn')).multipleSelect('uncheckAll');
	$(document.getElementById('titleIn')).multipleSelect('uncheckAll');
	$(document.getElementById('partIn')).multipleSelect('uncheckAll');
	
	loadInteractiveList()();
}

function onClearOnPromoList()
{
	
	$(document.getElementById('platformPr')).multipleSelect('uncheckAll');
	$(document.getElementById('displayAreaPr')).multipleSelect('uncheckAll');
	$(document.getElementById('promoPr')).multipleSelect('uncheckAll');
	$(document.getElementById('titleIn')).multipleSelect('uncheckAll');
	$(document.getElementById('titlePr')).multipleSelect('uncheckAll');
	
	loadPromosList()();
}

function loadDropDownListInHierarcy(dropDownType,listValues,placeHolder)
{
	var elm = document.getElementById(dropDownType);
	$(elm).empty();
	var selectOption = document.createElement("OPTION");
	selectOption.setAttribute("value", "");
	selectOption.innerHTML = "All";
	/*if(selectedOperator == '' || selectedOperator == null){
		selectOption.setAttribute("selected", "yes");
	}*/
	//elm.appendChild(selectOption);
	//elm.onchange = function (){saveColumnActionConditionProperty(this, "OPERATION_NAME", conditionId);};
	
	//var valueArr = conditionalFmtOperators.split(',');		
	if(listValues){
		for(var i=0;i<listValues.length;i++){
			var option = document.createElement("OPTION");
			
			option.setAttribute("value", listValues[i].value);
			option.innerHTML = listValues[i].value;
			elm.appendChild(option);
		}
	}
	var placeholder = "Select";
	if((dropDownType == "platformPr") || (dropDownType == "platformIn") || dropDownType == "platformPd" ){
		placeholder = "Platform";
	}else if(dropDownType == "modelIn"){
		placeholder = "Model";
	}else if(dropDownType == "promoPr"){
		placeholder = "Promo";
	}else if(dropDownType == "productPd"){
		placeholder = "Product";
	}else if((dropDownType == "typePd")){
		placeholder = "Type";
	}else if((dropDownType == "titlePd") || (dropDownType == "titleIn") || (dropDownType == "titlePr")){
		placeholder = "Title";
	}else if(dropDownType == "displayAreaPr"){
		placeholder = "Display Area";
	}else if((dropDownType == "displayFeatureIn")){
		placeholder = "Display Feature";
	}else if((dropDownType == "partIn")){
		placeholder = "Part";
	}
	
	$(document.getElementById(dropDownType)).multipleSelect({
        filter: true,
        selectAll: true,
        allSelected: false,
        single: true,
        maxHeight: 250,
        placeholder:  placeholder,
        position: {
            my: 'center',
            at: 'center'
            
           // only include the "of" property if you want to position
           // the menu against an element other than the button.
           // multiselect automatically sets "of" unless you explictly
           // pass in a value.
         }
    });
	$(document.getElementById(dropDownType)).multipleSelect('uncheckAll');
	$(".ms-search").css("width","100%"); 
	
}



