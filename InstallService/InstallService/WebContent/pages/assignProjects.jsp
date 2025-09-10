<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=0" />
    <meta name="HandheldFriendly" content="true" />
    <title>Submission Form</title>
    <link href='' rel='stylesheet' type='text/css'>
   <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.3.1/jquery.min.js"></script>
    <style type="text/css">
      @import url();
      * {
        -moz-box-sizing:border-box;
        -webkit-box-sizing:border-box;
        box-sizing:border-box;
        *behavior:url(js/boxsizing.htc);
      }
      html, body { width:100%; margin:0px; padding:0px; }
      body {
        background:  #f5f5f5;
        background-repeat: repeat;
        background-attachment: scroll;
        background-position: center top;
        background-size: auto;
        
        font-family: Lucida Grande, sans-serif;
        font-size: 14px;
        color: #555;
        text-align:center;
      }
      .form-all {
        background:  #fff;
        background-repeat: repeat;
        background-attachment: scroll;
        background-position: center top;
        background-size: auto;
        
        width: 100%;
        max-width: 690px;
        margin: 36px auto;
        padding: 35px 29px ;
        -webkit-box-shadow: 0 4px 4px -1px rgba(0,0,0,0.1);
        box-shadow: 0 4px 4px -1px rgba(0,0,0,0.1);
      }

      #footer {
        text-align: left;
        margin: -35px auto 0;
        font-size: 14px;
        width: 690px;
      }

      #footer > div {
        box-shadow: 0 4px 4px -1px rgba(0,0,0,0.1);
        background-color: #fff;
        padding: 12px 15px;
        overflow: hidden;
      }

      #footer > div > div { padding: 10px 0 10px 5px }

      .thankYouPage-footerJFLink span { display: none }

      @media screen and (max-width: 690px), screen and (max-device-width: 768px) and (orientation: portrait), screen and (max-device-width: 415px) and (orientation: landscape) {
        body {
          background-color: #fff;
        }
        .form-all {
          margin: 12px 3%;
          border: 0;
          -webkit-box-shadow: none;
          box-shadow: none;
          width: 94%;
          max-width: initial;
        }

        .thankYouPage-footerJFLink img { display: none }
        .thankYouPage-footerJFLink span { display: inline-block }

        #footer {
          width: 94%;
          margin-top: 0;
        }
        #footer > div.summer-sale-2018 > div a { padding: 3px 0 0 1px; font-size: 10px; }
        #footer > div > div { padding: 3px 0 0 5px; font-size: 12px; }


        #footer > div > div span { display: block }
        #footer > div > div span.footer-dash { display: none }
      }
      @media print {
       body {
        background: white;
        color: black;
       }

       .form-all {
        margin:0 auto;
        max-width: 100%;
        box-shadow: none;
        background:white;
        float:none;
        width: 690px;
       } 
       img {
        max-width: 100% !important;
        page-break-inside: avoid;
       }

      }
    </style>
	
	
<script >

 
function submitProfileToDB(isLinkUsed, requestedDate) {
	$.ajax({
		type : "GET",
		dataType : 'json',
		async : true,
		url : "../StoreProjectExportServlet?token=" + "trvLUi" + "&emailId=" + "achintyaj@kloudgin.com"+ "&emailId=" + "wo24234",
		headers : {
			"cache-control" : "no-cache"
		},
		success : function(data, textStatus) {
			alert("success");
			var reportJson = data.msg;
			alert(reportJson);
		},
		error : function(xhr, textStatus, errorThrown) {
			alert(url);
		}
	});
}

		function SomeFunction(){
		var select = document.getElementById("day");
		select.options.length = 0;
		addDay();
		}
		function validateForm() {
		//alert(document.getElementById("day").value);
		//alert(document.getElementById("hour").value);
		if(document.getElementById("day").value == "Select") {
			//document.getElementById('passwordUpdated').innerHTML = "Please select day;
			//document.getElementById('passwordUpdated').setAttribute("class", "err_msg");
			alert('Please select day');
			return false;
		}
		
		if(document.getElementById("hour").value == "Select") {
			//document.getElementById('passwordUpdated').innerHTML = "Please enter password";
			//document.getElementById('passwordUpdated').setAttribute("class", "err_msg");
				alert('Please select hour');
			return false;
		}
		
		//validate date
		
	 
		//alert('done');
		//String token, boolean isLinkUsed, String submissiondate, String requestedDate
		
		var day = document.getElementById("day").value;
		var hour = document.getElementById("hour").value;
		var month = document.getElementById("month").value;
		var year = document.getElementById("year").value;
		var requestedDate = hour + day + month + year;
		submitProfileToDB(true, requestedDate);
		
		
		
		
		window.location.href = "http://localhost:8080/ROAMAdmin/pages/thankYou.html";
		return true;
	}
	
	
	function addDay() {
		var x = document.getElementById("day");
		var option = document.createElement("option");
		//add for loop and add data
		option.text = "Kiwi";
		x.add(option);
	}
	
	//document.getElementById("day").addEventListener("onmouseover", addDay);

function myFunction() {
  document.getElementById("demo").innerHTML = "YOU CLICKED ME!";
}
	
	function addHour() {
		var x = document.getElementById("hour");
		var option = document.createElement("option");
		//add for loop and add data
		option.text = "Kiwi";
		x.add(option);
	}


  </script>
  </head>
  
  <!--
  <body class="thankyou" onload="javascript:SomeFunction()">
   -->
  <body class="thankyou">
    <div id="stage" class="form-all">
      <p style="text-align:center;"><img src="<%=request.getContextPath()%>/images/oneTimeURL/kg-Logo.png" alt="" width="200" height="65" /></p><div style="text-align:center;"><h1 style="text-align:center;">Welcome to KloudGin Slot Booking Service</h1>
      <p style="text-align:center;">Please select time for installation based on your availability(if it exists). </p>
	  
	  </div>
	  
	  <select name="year"  id="year">
	  <option value="Select">Select</option>
	  <option value="2019">2019</option>
		<option value="2020">2020</option>
		<option value="2021">2021</option>
		<option value="2022">2022</option>
		<option value="2023">2023</option>
		<option value="2024">2024</option>
		
	</select>
	  <select name="month"  id="month">
	  <option value="Select">Select</option>
		<option value="January">January</option>
		<option value="Feburary">Feburary</option>
		<option value="March">March</option>
		<option value="April">April</option>
		<option value="May">May</option>
		<option value="June">June</option>
		<option value="July">July</option>
		<option value="August">August</option>
		<option value="September">September</option>
		<option value="October">October</option>
		<option value="November">November</option>
		<option value="December">December</option>
	</select>
	  
	  <select name="day"  id="day">
	  <option value="Select">Select</option>
		<option value="Monday">Monday</option>
		<option value="Tuesday">Tuesday</option>
		<option value="opel">Wednesday</option>
		<option value="Wednesday">Thursday</option>
		<option value="Friday">Friday</option>
		<option value="Saturday">Saturday</option>
		<option value="Sunday">Sunday</option>
	</select>

	<select name="hour"  id="hour" onclick="addHour">
	<option value="Select">Select</option>
		<option value="10:00 - 11:00">10:00 - 11:00</option>
		<option value="11:00 - 12:00">11:00 - 12:00</option>
		<option value="12:00 - 1:00">12:00 - 1:00</option>
		<option value="1:00 - 2:00">1:00 - 2:00</option>
		<option value="2:00 - 3:00">2:00 - 3:00</option>
		<option value="3:00 - 4:00">3:00 - 4:00</option>
		<option value="4:00 - 5:00">4:00 - 5:00</option>
	</select>

 <p style="text-align:center;"> <button type="submit" id="loginBtn" name="submit" onclick="return validateForm();"> Submit </button></p>
 
 <input type="button" id="token" name="token" value=<%=request.getAttribute("token")%>>
 
    </div>
    <div id="footer" class="form-footer">
     

    </div>
  </body>
  <script type="text/javascript">
    if (window.parent !== window) {
      var stageMarginTop = ($('stage')) ? parseInt($('stage').getStyle('marginTop')) : 0;
      var height = $$('body').first().getHeight() + stageMarginTop;
      window.parent.postMessage('setHeight:' + height, '*');
      window.parent.postMessage({ action: 'submission-completed' }, '*');
    }
  </script>
</html>
