var action;
var projectId;
var projectStatus;
var moveLeft = 20;
var moveDown = 10;
var viewFromProjectList = false;

var territoryId;
var viewFromTerritoryList = false;

function adjustHeaderRow()
{
	$(".dataTables_scrollBody table").find('#thead').css({"height":"0px"});
}