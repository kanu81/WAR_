var productionUrl = "https://secure.salescentral.enterprisesignal.com/ESCloud";
var sandboxUrl = "http://sandbox.cloud.enterprisesignal.com/ESCloud";
//var qaUrl = "http://50.56.243.38:10002/ESCloud";
//var qaUrl = "http://104.130.138.150:8081/ESCloud";
var qaUrl = "http://uat.rme.enterprisesignal.com/ESCloud";

function applyProfileImage(flag) {
	//alert(flag);
	document.getElementById('production').src	=	"../images/login/img_tick_white.png";
	document.getElementById('sandbox').src	=	"../images/login/img_tick_white.png";
	document.getElementById('qa').src	=	"../images/login/img_tick_white.png";
	//document.getElementById('demo').src	=	"../images/login/img_tick_white.png";
	
	if(flag == "production") {
		document.getElementById('production').src	=	"../images/login/img_tick.png";
		document.getElementById('profileip').value	=	productionUrl;
		document.getElementById('tenant').value		=	"Sales Central";
	}
	if(flag == "sandbox") {
		document.getElementById('sandbox').src	=	"../images/login/img_tick.png";	
		document.getElementById('profileip').value	=	sandboxUrl;
		document.getElementById('tenant').value		=	"Sales Central";
	}
	if(flag == "qa") {
		document.getElementById('qa').src	=	"../images/login/img_tick.png";
		document.getElementById('profileip').value	=	qaUrl;
		document.getElementById('tenant').value		=	"RMEDEV";
		//document.getElementById('profileip').value	=	"http://192.168.8.22:8555/ESCloud";
	}
	/*if(flag == "demo") {
		document.getElementById('demo').src	=	"../images/login/img_tick.png";
	}*/
}

function getTimeZone(){
	var timezone = jstz.determine();
	var name = timezone.name();
	document.getElementById('timezone').value	=	name;
	//alert("Location/TimeZone is :" + document.getElementById('timezone').value);
}

function getDefaultTenant()
{
	var defTenant = "SCEAUS";
	
	$.ajax({
		type : "POST",
		dataType : 'text',
		url : "../DefaultTenantServlet",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) 
		{			
			if(data != null && data.trim() != "") {
				defTenant = data;				
				document.getElementById('tenant').value		=	defTenant;
			}
		},
		error : function(xhr, textStatus, errorThrown) {
			
		},
		complete : function(){
			
		}
	});
}