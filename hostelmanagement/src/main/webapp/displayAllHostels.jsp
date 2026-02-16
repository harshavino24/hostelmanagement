<%@ page import="java.util.*, com.wipro.hostel.bean.HostelBean" %>

<html>
<head>
    <title>All Hostel Records</title>
</head>
<body>

<h2>All Hostel Records</h2>

<%
List<HostelBean> list =
    (List<HostelBean>) request.getAttribute("records");

if(list == null || list.isEmpty()){
%>
    <h3>No records available!</h3>
<%
}else{
    for(HostelBean bean : list){
%>

<hr>
Record ID: <%= bean.getRecordId() %><br>
Student Name: <%= bean.getStudentName() %><br>
Room No: <%= bean.getRoomNo() %><br>
Join Date: <%= bean.getJoinDate() %><br>
Rent Amount: <%= bean.getRentAmount() %><br>
Remarks: <%= bean.getRemarks() %><br>

<%
    }
}
%>

<br>
<a href="menu.html">Back to Menu</a>

</body>
</html>
