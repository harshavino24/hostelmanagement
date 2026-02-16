<%@ page import="com.wipro.hostel.bean.HostelBean" %>

<html>
<head>
    <title>Display Hostel Record</title>
</head>
<body>

<h2>Hostel Record Details</h2>

<%
HostelBean bean = (HostelBean) request.getAttribute("record");

if(bean == null){
%>
    <h3>No matching records exists! Please try again!</h3>
<%
}else{
%>

Record ID: <%= bean.getRecordId() %><br><br>
Student Name: <%= bean.getStudentName() %><br><br>
Room No: <%= bean.getRoomNo() %><br><br>
Join Date: <%= bean.getJoinDate() %><br><br>
Rent Amount: <%= bean.getRentAmount() %><br><br>
Remarks: <%= bean.getRemarks() %><br><br>

<%
}
%>

<br>
<a href="menu.html">Back to Menu</a>

</body>
</html>
