//Page Metadata Webservice hit logic will go here...metadata response(success / failure) also will be caught here
function renderPage(pageId) {
	//pageId = 7;
	//alert("page id "+pageId);
	if(pageId == 1)
	{
		projectListLoad();
		//terrirtoryListLoad();
		
	}
	else if(pageId == 2){
		projectId = 0;
		action="add";
		adjustWindowSize();
		projectCreate();
		
	}
	else if(pageId == 3){
		adjustWindowSize();
		projectCopy();
	}
	else if(pageId == 4){
		adjustWindowSize();
		surveyList();
	}
	else if(pageId == 10){
		adjustWindowSize();
		createSurvey2();
	}
	else if(pageId == 7)
		{
		adjustWindowSize();
		renderTemplateList();
		
		}
	else if(pageId == 8)
	{
		adjustWindowSize();
		loadProductHierarchy();
	
	}
	else if(pageId == 9)
	{
		adjustWindowSize();
		uploadProductHierarchy();
	
	}
	else if(pageId == 11)
	{
		adjustWindowSize();
		showStoreList();
	
	}
	else if(pageId == 20)
	{
		adjustWindowSize();
		modelListLoad();
	}
	else if(pageId == 21)
	{
		adjustWindowSize();
		merchantListLoad();
	}
	else if(pageId == 22){
		adjustWindowSize();
		tagList("Image_Tag","Photo Tag List");
	}
	else if(pageId == 23){
		adjustWindowSize();
		tagList("Reporting_Tag","Reporting Tag List");
	}
	else if(pageId == 24){
		adjustWindowSize();
		tagList("Product_Tag","Product Tag List");
	}
	/*else if(pageId == 12)
	{
		
	
	}*/
	/*else if(pageId == 13)
	{
		
		storeCreate();
	
	}*/
	/*else if(pageId == 14)
	{
		alert("Store Traits");
	
	}*/
	/*else if(pageId == 15)
	{
		
		uploadStores();
	
	}*/else if(pageId == 16)
	{
		adjustWindowSize();
		terrirtoryListLoad();
	
	}
/*	else if(pageId == 17)
	{
		alert("Store Uploads");
		
	
	}*/
	else if(pageId == 18)
	{
		adjustWindowSize();
		peopleList();
	}
	else
		{
		//editTemplate();
		adjustWindowSize();
	//	peopleList();
		//createPeople3();
		//createSurveyPreview();
		//createTemplate();
		//createSurvey();
		}
/*	alert('manish');
	//Resetting existing prompts string if we have any
	//globalPromptsSlctd	=	promptsSlctd;
	$("#lightBoxFade1").fadeOut();
    $("#light1").fadeOut();
	//Sending CarryFwd Prompts only
    if($("#detailsTabbedView") != null && $("#detailsTabbedView").getNiceScroll()){
    	$("#detailsTabbedView").getNiceScroll().hide();
    }
    if($(".fht-body") != null && $(".fht-body").getNiceScroll()){
    	var tbodyArray = document.getElementsByClassName('fht-tbody');
    	if(tbodyArray != null)
    	{
    		for(var ind = 0;ind<tbodyArray.length;ind++){
    				$(tbodyArray[ind]).getNiceScroll().hide();
    		}
    	}
    }
    if($("#masterReport") != null && $("#masterReport").getNiceScroll()){
        $("#masterReport").getNiceScroll().hide();
    }
    if($("#actionsDiv") != null && $("#actionsDiv").getNiceScroll()){
        $("#actionsDiv").getNiceScroll().hide();
    }
    if($("#dbListLeftPanelDiv") != null && $("#dbListLeftPanelDiv").getNiceScroll() != null)
    {
    	$("#dbListLeftPanelDiv").getNiceScroll().show().resize();
    }
    if($(".dynamicWBReport") != null && $(".dynamicWBReport").getNiceScroll() != null)
    {
    	$(".dynamicWBReport").getNiceScroll().hide();
    }
    if($(".actionsDiv") != null && $(".actionsDiv").getNiceScroll() != null)
    {
    	$(".actionsDiv").getNiceScroll().hide();
    }
    
    $("#masterReport").getNiceScroll().resize();//actionsDiv
	$("#actionsDiv").getNiceScroll().resize();
	
	
	globalPageId=pageId;
	
	//showDBAndPageTitleOnTopOfReports(pageName);
	//clearPromptsContent();
	//showLoader();
	
	
	//showLoader();
	$.ajax({
		type : "GET",
		dataType : 'json',
		async : true,
		url : "../PageMetadataServlet",
	//	data: "pageId=" + pageId,
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			alert('success');
			//document.getElementById('data').innerHTML = "Manish";
			if(data.msg == "Session Expired"){
				document.location.href="./SessionExpiredLogout.html";
			}
			else{
				globalPageJson = data.msg.page;
				selectinDashboardPanel(globalPageJson.pageId);
				showDBAndPageTitleOnTopOfReports(globalPageJson.name);//Show page name on bread crumb
				//alert(globalPageJson.pageId);
				renderPromptandReports();				
			}
		},
		error : function(xhr, textStatus, errorThrown) {
			save = "false";
			errorMessage = "<table style='width:100%; height:100%;background-color:#fff; border-radius:15px;'><tr><td styel='width:100%; height:100%;' align='center' valign='center'><span style='color:red'>Sorry, Requested action cannot be performed.</span></td></tr></table>";
			//alert("fail...");
			document.getElementById('data').innerHTML = errorMessage;
			//displayMsg();
		}
	});*/
}
/*function projectlist(){
	document.getElementById('data').innerHTML = "In ProjectList";
}*/


function adjustWindowSize()
{
	 /*var height = $("#data").height();
	 if($(window).height() > height)
	  {
		 
		 // $('#data').css({'height': height+ 'px'});
	  }*/
	var height =$(window).height();
	  $('#loaderdiv').css({'height': height +100+ 'px'}); 
	  $('#dbListLeft').css({'height': height +50+ 'px'});
	  $('#dbListLeftPanelDiv').css({'height': height +50+ 'px'});
}
function refresh(){
	frombackPageMenu = true;
	renderPage(globalPageId);
}
function showLoader(){
	var baseDiv = document.getElementById('data');
	var pageTitleDiv = document.getElementById('dbTitle');
	
	baseDiv.innerHTML = "";
	pageTitleDiv.innerHTML = "";
	
	showLoaderInReports('data');
}
function selectinDashboardPanel(selectedPageId){
	for (dx in dlist) {
		var pages = dlist[dx].dashboardPages;
		for ( var itr = 0; itr < pages.length; itr++) {
			if(selectedPageId == pages[itr].pageId){
				onSelectingPage(dx, itr);
				return;
			}
		}
	}
	onSelectingPage(-1, -1);
}
function getDashboardId(givenPageId){
	
	var dashboarIdforPage = ""; 
	for (dx in dlist) {
		var pages = dlist[dx].dashboardPages;
		for ( var itr = 0; itr < pages.length; itr++) {
			if(givenPageId == pages[itr].pageId){
				dashboarIdforPage = dlist[dx].id;
				return dashboarIdforPage;
			}
		}
	}
	return dashboarIdforPage;
}

function renderTemplateTitle()
{
	var titleDiv = document.getElementById('dbTitle');
	
	var firstDiv = document.createElement("div");
	firstDiv.setAttribute("style", "width:100%;");
	var firstTable = document.createElement("table");
	firstTable.setAttribute("style", "width:100%;");
	var firstTr = document.createElement("tr");
	var firstTd = document.createElement("td");
	 
	var newlabel = createLabel("Create Template");
	//newlabel.style.fontFamily="Impact,Charcoal,sans-serif";
	newlabel.setAttribute("style", "width:100%;height:8%;font-weight:auto;padding-left: 5px; font-size:25px;");
	//newlabel.style.fontSize="180%";
	firstTd.setAttribute("style", "width:100%;");
	firstTd.setAttribute("align", "left");
	firstTd.appendChild(newlabel);
	firstTr.appendChild(firstTd);
	firstTable.appendChild(firstTr);
	firstDiv.appendChild(firstTable);
	titleDiv.appendChild(firstDiv);
}

function renderTemplatebuttons()
{
	var firstDiv = document.createElement("div");
	firstDiv.setAttribute("style", "width:100%;");
	var firstTable = document.createElement("table");
	firstTable.setAttribute("style", "width:100%;");
	var firstTr = document.createElement("tr");
	var firstTd = document.createElement("td");
	firstTd.setAttribute("style", "width:85%;");
	firstTd.setAttribute("align", "right");
	var secondTd = document.createElement("td");
	secondTd.setAttribute("style", "width:15%;");
	secondTd.setAttribute("align", "left");
	secondTd.appendChild(createButton("Cancel"));
	secondTd.appendChild(createButton("Save"));
	
	firstTr.appendChild(firstTd);
	firstTr.appendChild(secondTd);
	firstTable.appendChild(firstTr);
	firstDiv.appendChild(firstTable);
	return firstDiv;
	
}

function rendercreateTemplate()
{
	var firstDiv = document.createElement("div");
	firstDiv.setAttribute("style", "width:100%;");
	var firstTable = document.createElement("table");
	firstTable.setAttribute("style", "width:70%;");
	var firstTr = document.createElement("tr");
	var spaceTr = document.createElement("tr");
	spaceTr.setAttribute("style", "height:10px;");

	
	var firstTd = document.createElement("td");
	firstTd.setAttribute("style", "width:30%;");
	firstTd.setAttribute("align", "right");
	firstTd.appendChild(createLabel("*Template Name:"));
	firstTd.setAttribute("style", "padding:10px; width:10%;");
	
	var firstTd1 = document.createElement("td");
	firstTd1.setAttribute("style", "width:10%;");
	firstTd1.setAttribute("align", "left");
	var elm = document.createElement("INPUT");
	elm.setAttribute("type", "text");
	elm.setAttribute("style", "width:400px;");
	
	firstTd1.appendChild(elm);
	firstTr.appendChild(firstTd);
	firstTr.appendChild(firstTd1);
	
	
	
	var secondTr = document.createElement("tr");
	var secondTd = document.createElement("td");
	secondTd.setAttribute("style", "width:35%;");
	secondTd.setAttribute("align", "right");
	secondTd.appendChild(createLabel("*Template Users:"));
	secondTd.setAttribute("style", "padding:10px;");
	var secondTd1 = document.createElement("td");
	secondTd1.setAttribute("style", "width:10%;");
	secondTd1.setAttribute("align", "left");
	var checkbox1 = document.createElement('input');
	checkbox1.type = "checkbox";
	
	secondTd1.appendChild(checkbox1);
	var label1 = document.createElement("Label");
	label1.innerHTML = "Platform";
	label1.setAttribute("style", "padding:10px;");
	

	secondTd1.appendChild(label1);
	
	secondTd1.setAttribute("style", "width:10%;");
	secondTd1.setAttribute("align", "left");
	
	var checkbox2 = document.createElement('input');
	checkbox2.type = "checkbox";
	secondTd1.appendChild(checkbox2);
	//secondTd2.setAttribute("style", "padding:10px;");
	secondTd1.setAttribute("align", "left");
	var label2 = document.createElement("Label");
	label2.innerHTML = "Product";
	label2.setAttribute("style", "padding:10px;");
	secondTd1.appendChild(label2);
	
	var checkbox3 = document.createElement('input');
	checkbox3.type = "checkbox";
	secondTd1.appendChild(checkbox3);
	//secondTd2.setAttribute("style", "padding:10px;");
	secondTd1.setAttribute("align", "left");
	var label3 = document.createElement("Label");
	label3.innerHTML = "Title";
	label3.setAttribute("style", "padding:10px;");
	secondTd1.appendChild(label3);
	
	
	secondTr.appendChild(secondTd);
	
	secondTr.appendChild(secondTd1);
	
	
	
	var thirdTr = document.createElement("tr");
	var thirdTd = document.createElement("td");
	thirdTd.setAttribute("style", "width:10%;");
	thirdTd.setAttribute("align", "left");
	var checkbox4 = document.createElement('input');
	checkbox4.type = "checkbox";
	
	thirdTd.appendChild(checkbox4);
	var label4 = document.createElement("Label");
	label4.innerHTML = "Interactive";
	label4.setAttribute("style", "padding:10px;");
	

	thirdTd.appendChild(label4);
	
	var checkbox5 = document.createElement('input');
	checkbox5.type = "checkbox";
	thirdTd.appendChild(checkbox5);
	//secondTd2.setAttribute("style", "padding:10px;");
	thirdTd.setAttribute("align", "left");
	var label5 = document.createElement("Label");
	label5.innerHTML = "Parts";
	label5.setAttribute("style", "padding:10px;");
	thirdTd.appendChild(label5);
	
	var checkbox6 = document.createElement('input');
	checkbox6.type = "checkbox";
	thirdTd.appendChild(checkbox6);
	//secondTd2.setAttribute("style", "padding:10px;");
	thirdTd.setAttribute("align", "left");
	var label6 = document.createElement("Label");
	label6.innerHTML = "Promotional Items";
	label6.setAttribute("style", "padding:10px;");
	thirdTd.appendChild(label6);
	var checkbox7 = document.createElement('input');
	checkbox7.type = "checkbox";
	thirdTd.appendChild(checkbox7);
	//secondTd2.setAttribute("style", "padding:10px;");
	thirdTd.setAttribute("align", "left");
	var label7 = document.createElement("Label");
	label7.innerHTML = "DisplayArea";
	label7.setAttribute("style", "padding:10px;");
	thirdTd.appendChild(label7);
	var spaceTd = document.createElement("td");
	spaceTd.setAttribute("style", "width:10%;");
	
	thirdTr.appendChild(spaceTd);
	thirdTr.appendChild(thirdTd);
	
	
	
	
	
	//secondTr.appendChild(secondTd2);
	
	firstTable.appendChild(firstTr);

	firstTable.appendChild(secondTr);
	
	firstTable.appendChild(thirdTr);
	
	firstDiv.appendChild(firstTable);
	return firstDiv;
	
}

function renderShowQuestionaire()
{
	var div = document.createElement("div");
	//firstTd.setAttribute("style", "height:20%;");
	var firstTable = document.createElement("table");
	firstTable.setAttribute("style", "width:100%;");
	var tr1 = document.createElement("tr");
	var td1 = document.createElement("td");
	td1.setAttribute("style", "width:15%;");
	td1.setAttribute("align", "left");
	var lab = createLabel("Questionnaire");
	lab.setAttribute("style", "width:100%;height:8%;padding-left: 5px; font-size:20px;");
	td1.appendChild(lab);
	
	tr1.appendChild(td1);
	firstTable.appendChild(tr1);
	div.appendChild(firstTable);
	return div;
}

function renderAddQuestionaire()
{
	var div = document.createElement("div");
	//firstTd.setAttribute("style", "height:20%;");
	
	var firstTable = document.createElement("table");
	firstTable.setAttribute("style", "width:100%;");
	var firstTr = document.createElement("tr");
	var firstTd = document.createElement("td");
	firstTd.setAttribute("style", "width:15%;");
	firstTd.setAttribute("align", "left");
	firstTd.appendChild(createButton("Add Question"));
	
	var secondTd = document.createElement("td");
	secondTd.setAttribute("style", "width:85%;");
	secondTd.setAttribute("align", "left");
	//secondTd.appendChild(createButton("Add Question"));
	
	firstTr.appendChild(firstTd);
	firstTr.appendChild(secondTd);
	//firstTr.appendChild(secondTd);
	firstTable.appendChild(firstTr);
	
	var tr1 = document.createElement("tr");
	var td1 = document.createElement("td");
	td1.setAttribute("style", "width:85%;");
	td1.setAttribute("align", "left");
	td1.appendChild(createLabel("Enter Question:"));
	td1.setAttribute("style", "padding:10px; text-indent:10px");
	
	var td2 = document.createElement("td");
	td2.setAttribute("style", "width:10%;");
	td2.setAttribute("align", "left");
	var elm = document.createElement("INPUT");
	elm.setAttribute("type", "text");
	elm.setAttribute("style", "width:800px;");
	td2.appendChild(elm);
	tr1.appendChild(td1);
	tr1.appendChild(td2);
	
	
	var tr2 = document.createElement("tr");
	var td21 = document.createElement("td");
	td21.setAttribute("style", "width:85%;");
	td21.setAttribute("align", "left");
	td21.appendChild(createLabel("Response Type:"));
	td21.setAttribute("style", "padding:10px; text-indent:10px");
	
	var td22 = document.createElement("td");
	td22.setAttribute("style", "width:10%;");
	td22.setAttribute("align", "left");
	var elm = createOperatorDropdown();
	td22.appendChild(elm);
	tr2.appendChild(td21);
	tr2.appendChild(td22);
	
	
	var tr3 = document.createElement("tr");
	var td31 = document.createElement("td");
	td31.setAttribute("style", "width:85%;");
	td31.setAttribute("align", "left");
	td31.appendChild(createLabel("Is Mandatory:"));
	td31.setAttribute("style", "padding:10px; text-indent:10px");
	
	var td32 = document.createElement("td");
	td32.setAttribute("style", "width:10%;");
	td32.setAttribute("align", "left");
	var checkbox1 = document.createElement('input');
	checkbox1.type = "checkbox";
	
	td32.appendChild(checkbox1);
	td32.appendChild(createLabel("Yes"));
	//td32.appendChild(document.createElement('&nbsp;'));
	var checkbox2 = document.createElement('input');
	checkbox2.type = "checkbox";
	td32.appendChild(checkbox2);
	
		
	td32.appendChild(createLabel("No"));
	tr3.appendChild(td31);
	//tr3.appendChild(td33);
	tr3.appendChild(td32);
	
	
	var tr4 = document.createElement("tr");
	var td41 = document.createElement("td");
	td41.setAttribute("style", "width:85%;");
	td41.setAttribute("align", "left");
	td41.appendChild(createLabel("Visiblity:"));
	td41.setAttribute("style", "padding:10px; text-indent:10px");
	
	var td42 = document.createElement("td");
	td42.setAttribute("style", "width:10%;");
	td42.setAttribute("align", "left");
	var checkbox1 = document.createElement('input');
	checkbox1.type = "checkbox";
	
	td42.appendChild(checkbox1);
	td42.appendChild(createLabel("Show Always"));
	//td32.appendChild(document.createElement('&nbsp;'));
	var checkbox2 = document.createElement('input');
	checkbox2.type = "checkbox";
	td42.appendChild(checkbox2);
	
		
	td42.appendChild(createLabel("Hidden"));
	tr4.appendChild(td41);
	//tr3.appendChild(td33);
	tr4.appendChild(td42);
	
	var tr5 = document.createElement("tr");
	var td51 = document.createElement("td");
	td51.setAttribute("style", "width:85%;");
	td51.setAttribute("align", "left");
	//4td51.appendChild(createLabel("Visiblity:"));
	td51.setAttribute("style", "padding:10px; text-indent:10px");
	
	var td52 = document.createElement("td");
	td52.setAttribute("style", "width:10%;");
	td52.setAttribute("align", "left");
	var checkbox1 = document.createElement('input');
	checkbox1.type = "checkbox";
	
	td52.appendChild(checkbox1);
	td52.appendChild(createLabel("Show Only If"));
	//td32.appendChild(document.createElement('&nbsp;'));
	
	tr5.appendChild(td51);
	//tr3.appendChild(td33);
	tr5.appendChild(td52);
	


	var tr6 = document.createElement("tr");
	var td61 = document.createElement("td");
	td61.setAttribute("style", "width:85%;");
	td61.setAttribute("align", "left");
	td61.appendChild(createLabel("Question Tags:"));
	td61.setAttribute("style", "padding:10px; text-indent:10px");
	
	var td62 = document.createElement("td");
	td62.setAttribute("style", "width:10%;");
	td62.setAttribute("align", "left");
	var checkbox1 = document.createElement('input');
	checkbox1.type = "checkbox";
	
	td62.appendChild(checkbox1);
	td62.appendChild(createLabel("Placement"));
	//td32.appendChild(document.createElement('&nbsp;'));
	var checkbox2 = document.createElement('input');
	checkbox2.type = "checkbox";
	td62.appendChild(checkbox2);
	
		
	td62.appendChild(createLabel("Associates Engaged"));
	var checkbox3 = document.createElement('input');
	checkbox3.type = "checkbox";
	td62.appendChild(checkbox3);
	
		
	td62.appendChild(createLabel("Content Refresh"));
	tr6.appendChild(td61);
	//tr3.appendChild(td33);
	tr6.appendChild(td62);
	
	

	var tr7 = document.createElement("tr");
	var td71 = document.createElement("td");
	td71.setAttribute("style", "width:85%;");
	td71.setAttribute("align", "left");
	//td71.appendChild(createLabel("Question Tags:"));
	td71.setAttribute("style", "padding:10px; text-indent:10px");
	
	var td72 = document.createElement("td");
	td72.setAttribute("style", "width:10%;");
	td72.setAttribute("align", "left");
	var checkbox7 = document.createElement('input');
	checkbox7.type = "checkbox";
	
	td72.appendChild(checkbox7);
	td72.appendChild(createLabel("Funded Display"));
	//td32.appendChild(document.createElement('&nbsp;'));
	var checkbox8 = document.createElement('input');
	checkbox8.type = "checkbox";
	td72.appendChild(checkbox8);
	
		
	td72.appendChild(createLabel("Associates Trained"));
	
	tr7.appendChild(td71);
	//tr3.appendChild(td33);
	tr7.appendChild(td72);
	
	
	
	var tr8 = document.createElement("tr");
	var td81 = document.createElement("td");
	td81.setAttribute("style", "width:85%;");
	td81.setAttribute("align", "left");
	//td71.appendChild(createLabel("Question Tags:"));
	td81.setAttribute("style", "padding:10px; text-indent:10px");
	
	var td82 = document.createElement("td");
	td82.setAttribute("style", "width:10%;");
	td82.setAttribute("align", "left");
	var checkbox7 = document.createElement('input');
	checkbox7.type = "checkbox";
	
	td82.appendChild(checkbox7);
	td82.appendChild(createLabel("Customer Demos"));
	//td32.appendChild(document.createElement('&nbsp;'));
	var checkbox8 = document.createElement('input');
	checkbox8.type = "checkbox";
	td82.appendChild(checkbox8);
	
		
	td82.appendChild(createLabel("Placed Items Count"));
	
	tr8.appendChild(td81);
	//tr3.appendChild(td33);
	tr8.appendChild(td82);
	
	
	firstTable.appendChild(tr1);
	firstTable.appendChild(tr2);
	firstTable.appendChild(tr3);
	firstTable.appendChild(tr4);
	firstTable.appendChild(tr5);
	firstTable.appendChild(tr6);
	firstTable.appendChild(tr7);
	firstTable.appendChild(tr8);
	div.appendChild(firstTable);
	return div;
}


function createOperatorDropdown() {
	var elm = document.createElement("SELECT");
	$(elm).addClass("input_width");
	elm.setAttribute("multiple","multiple");
	var selectOption = document.createElement("OPTION");
	selectOption.setAttribute("value", "-1");
	selectOption.innerHTML = "select";
	elm.appendChild(selectOption);
	
	var option = document.createElement("OPTION");
	
	option.setAttribute("value", "Single Select LOV");
	option.innerHTML = "Single Select LOV";
	elm.appendChild(option);
	var option1 = document.createElement("OPTION");
	option1.setAttribute("value", "Multi Select LOV");
	option1.innerHTML = "Multi Select LOV";
	elm.appendChild(option1);
	
	var option2 = document.createElement("OPTION");
	option2.setAttribute("value", "Number With Float");
	option2.innerHTML = "Number With Float";
	elm.appendChild(option2);
	
	var option3 = document.createElement("OPTION");
	option3.setAttribute("value", "Number With Out Float");
	option3.innerHTML = "Number With Out Float";
	elm.appendChild(option3);
	
	var option4 = document.createElement("OPTION");
	option4.setAttribute("value", "Email");
	option4.innerHTML = "Email";
	elm.appendChild(option4);
	
	var option5 = document.createElement("OPTION");
	option5.setAttribute("value", "Text");
	option5.innerHTML = "Text";
	elm.appendChild(option5);
	
	var option6 = document.createElement("OPTION");
	option6.setAttribute("value", "Text Area");
	option6.innerHTML = "Text Area";
	elm.appendChild(option6);
	
	var option7 = document.createElement("OPTION");
	option7.setAttribute("value", "Camera");
	option7.innerHTML = "Camera";
	elm.appendChild(option7);
	
	var option8 = document.createElement("OPTION");
	option8.setAttribute("value", "Date Selector");
	option8.innerHTML = "Date Selector";
	elm.appendChild(option8);
	
	
	return elm;
}


function renderTemplate(pageId) {
	var baseDiv = document.getElementById('data');
	baseDiv.innerHTML = "";
	renderTemplateTitle();
	var secondDiv = renderTemplatebuttons();
	baseDiv.appendChild(secondDiv);
	baseDiv.appendChild(rendercreateTemplate());
	baseDiv.appendChild(renderShowQuestionaire());
	baseDiv.appendChild(renderAddQuestionaire());
	//var srcDiv = 'data';
	/*var baseDiv = document.getElementById('data');
	baseDiv.innerHTML = "";
	
	
	
	
	//var baseDiv = document.getElementById(srcDiv);
	var br = document.createElement('br');
	baseDiv.appendChild(br);
	
	
	baseDiv.appendChild(createLabel("*Template Name:"));
	baseDiv.appendChild(createTextBox(1));
	
	baseDiv.appendChild(document.createElement('br'));
	baseDiv.appendChild(document.createElement('br'));
	
	
	baseDiv.appendChild(createLabel("*Template Users: "));
	
	baseDiv.appendChild(createCheckBox());
	baseDiv.appendChild(createLabel("Platform   "));
	

	baseDiv.appendChild(createCheckBox());
	baseDiv.appendChild(createLabel("Product"));
	
	
	baseDiv.appendChild(createCheckBox());
	baseDiv.appendChild(createLabel("Title"));
	
	
	baseDiv.appendChild(document.createElement('br'));
	
	
	baseDiv.appendChild(createCheckBox());
	baseDiv.appendChild(createLabel("Interactive"));
	
	
	baseDiv.appendChild(createCheckBox());
	baseDiv.appendChild(createLabel("Parts"));
	
	baseDiv.appendChild(createCheckBox());
	baseDiv.appendChild(createLabel("Promotional Items"));
	
	baseDiv.appendChild(createCheckBox());
	baseDiv.appendChild(createLabel("Display Area"));
	
	baseDiv.appendChild(document.createElement('br'));
	baseDiv.appendChild(createLabel("Questionaire"));

	
	baseDiv.appendChild(document.createElement('br'));
	
	baseDiv.appendChild(createLabel("Enter Question:"));
	baseDiv.appendChild(createTextBox(2));
	
	baseDiv.appendChild(document.createElement('br'));
	
	baseDiv.appendChild(createLabel("ResponseType"));
	baseDiv.appendChild(createDropDown());
	
	baseDiv.appendChild(document.createElement('br'));
	baseDiv.appendChild(createLabel("Is Mandatory"));
	
	baseDiv.appendChild(createCheckBox());
	baseDiv.appendChild(createLabel("Yes"));
	baseDiv.appendChild(createCheckBox());
	baseDiv.appendChild(createLabel("No"));
	
	baseDiv.appendChild(document.createElement('br'));
	baseDiv.appendChild(createLabel("Visiblity"));*/
	
	
	
	
	
}

function createDropDown()
{
	textnode2 = document.createElement("select");
	var op = new Option();
	op.value = 1;
	op.text = "Single Select LOV";
	textnode2.options.add(op); 
	var op = new Option();
	op.value = 1;
	op.text = "First entry";
	textnode2.options.add(op); 
	var op = new Option();
	op.value = 1;
	op.text = "First entry";
	textnode2.options.add(op); 
	var op = new Option();
	op.value = 1;
	op.text = "First entry";
	textnode2.options.add(op); 
	var op = new Option();
	op.value = 1;
	op.text = "First entry";
	textnode2.options.add(op); 
	var op = new Option();
	op.value = 1;
	op.text = "First entry";
	textnode2.options.add(op); 
	 return textnode2;
}

function createButton(value)
{
	 var button = document.createElement("input");
	    button.type = "button";
	    button.value = value;
	   return button;
	
}

function createCheckBox()
{
	var checkbox = document.createElement('input');
	checkbox.type = "checkbox";
	checkbox.name = "name";
	checkbox.value = "value";
	checkbox.id = "id";

	var label = document.createElement('label')
	label.htmlFor = "id";
	label.appendChild(document.createTextNode('text for label after checkbox'));

	return checkbox;
	
	
}

function createLabel(name)
{
	var newlabel1 = document.createElement("Label");
	newlabel1.innerHTML = name;
	return newlabel1;
}

function createTextBox(pageId)
{
	var elm = document.createElement("INPUT");
	elm.setAttribute("type", "text");
	var id = "id_"+pageId;
	elm.setAttribute("id", id);
	
	$(elm).addClass("input_width");
	$(elm).addClass("input_width");
	//elm.setAttribute("value", "TEST");
	return elm;
}


/* Show bread crum on report title */
function showDBAndPageTitleOnTopOfReports(dashboardName,actionPage,methodName) {
	var baseDiv = document.getElementById('dbTitle');
	$(baseDiv).empty();
	var innerDiv = document.createElement("div");
	innerDiv.setAttribute("class","dbTitleDiv");
	//innerDiv.innerHTML	=	'<span style="font-size:18px;">' + dbName + '</span> -> <span style="font-size:15px;">' + pageName + '</span>';
	innerDiv.setAttribute("style", "padding-left:20px;padding-top:10px;height: 45px;margin-left:-5px;color:#FFF;");//border-radius:3px;
	innerDiv.setAttribute("class", "scroll-pane");

	var div = document.createElement("div");
	//div.setAttribute("style", "float:left;cursor: pointer;text-color = #B8B8B8;");

	div.setAttribute("class","breadCrumDiv");
	div.innerHTML = '<span><b>' //font-family:verdana;
		+ dashboardName+ '</b></span>'; 
	div.setAttribute("onmouseover","this.style.color = '#fff';");
	div.setAttribute("onmouseout","this.style.color = '#cfe7ff';");
	div.setAttribute("onClick",methodName);
	innerDiv.appendChild(div);
	
	if(actionPage != '')
	{
		var div = document.createElement("div");
		//div.setAttribute("style", "float:left;cursor: pointer;text-color = #B8B8B8;");

		div.setAttribute("class","breadCrumDivLast");
		div.innerHTML = '<span><b>' //font-family:verdana;
			+ actionPage + '</b></span>'; 
		innerDiv.appendChild(div);
		
	}
	/*if(i != pageIdsArray.length-1)
	{}else
	{
		div.setAttribute("class","breadCrumDivLast");
		div.innerHTML = '<span><b>' //font-family:verdana;
			+ pageNamesArray[i] + '</b></span>'; 
	}*/
	
	
	//innerDiv.innerHTML = '<span style="font-size:15px;font-size: 16px;"><b>' + pageName + '</b></span>';
	baseDiv.appendChild(innerDiv);
	adjustWindowSize();

}

function showThirdDBAndPageTitleOnTopOfReports(dashboardName,actionPage,thirdName,methodName1,methodName2) {
	var baseDiv = document.getElementById('dbTitle');
	$(baseDiv).empty();
	var innerDiv = document.createElement("div");
	innerDiv.setAttribute("class","dbTitleDiv");
	//innerDiv.innerHTML	=	'<span style="font-size:18px;">' + dbName + '</span> -> <span style="font-size:15px;">' + pageName + '</span>';
	innerDiv.setAttribute("style", "padding-left:20px;padding-top:10px;height: 45px;margin-left:-5px;color:#FFF;");//border-radius:3px;
	innerDiv.setAttribute("class", "scroll-pane");

	var div = document.createElement("div");
	//div.setAttribute("style", "float:left;cursor: pointer;text-color = #B8B8B8;");

	div.setAttribute("class","breadCrumDiv");
	div.innerHTML = '<span><b>' //font-family:verdana;
		+ dashboardName+ '</b></span>'; 
	div.setAttribute("onmouseover","this.style.color = '#fff';");
	div.setAttribute("onmouseout","this.style.color = '#cfe7ff';");
	div.setAttribute("onClick",methodName1);
	innerDiv.appendChild(div);
	
	if(actionPage != '')
	{
		var div = document.createElement("div");
		//div.setAttribute("style", "float:left;cursor: pointer;text-color = #B8B8B8;");

		div.setAttribute("class","breadCrumDiv");
		div.setAttribute("onmouseover","this.style.color = '#fff';");
		div.setAttribute("onmouseout","this.style.color = '#cfe7ff';");
		div.setAttribute("onClick",methodName2);
		div.innerHTML = '<span><b>' //font-family:verdana;
			+ actionPage + '</b></span>'; 
		innerDiv.appendChild(div);
		
	}
	if(thirdName != '')
	{
		var div = document.createElement("div");
		//div.setAttribute("style", "float:left;cursor: pointer;text-color = #B8B8B8;");

		div.setAttribute("class","breadCrumDivLast");
		div.innerHTML = '<span><b>' //font-family:verdana;
			+ thirdName + '</b></span>'; 
		innerDiv.appendChild(div);
		
	}
	/*if(i != pageIdsArray.length-1)
	{}else
	{
		div.setAttribute("class","breadCrumDivLast");
		div.innerHTML = '<span><b>' //font-family:verdana;
			+ pageNamesArray[i] + '</b></span>'; 
	}*/
	
	
	//innerDiv.innerHTML = '<span style="font-size:15px;font-size: 16px;"><b>' + pageName + '</b></span>';
	baseDiv.appendChild(innerDiv);
	adjustWindowSize();

}




function loadTabs()
{
	//$('#dataSourceTabs div').hide();
	$('#designerTab').hide();
	$('#developerTab').hide();
	$('#dataSourceTabs div:first').show();
	$('#dataSourceTabs div:first').show();
	$('#dataSourceTabs ul li:first').addClass('active');
	//$('#panelPropTab').hide();
	$('#dataSourceTabs ul li a').click(function(){
	$('#dataSourceTabs ul li').removeClass('active');
	$(this).parent().addClass('active');
	var currentTab = $(this).attr('href');
	$('#designerTab').hide();
	$('#developerTab').hide();
	if(currentTab == '#developerTab')
	{
		$('#developerTab').show();
		$('#designerTab').hide();
	}
	else
	{
		$('#developerTab').hide();
		$('#designerTab').show();
	}
	return false;
	});
}