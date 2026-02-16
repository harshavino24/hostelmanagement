<html>
<head>
    <title>Add Hostel Record</title>
</head>
<body>

<h2>Add Hostel Record</h2>

<form action="MainServlet" method="post">

Student Name:
<input type="text" name="studentName" required><br><br>

Room No:
<input type="text" name="roomNo" required><br><br>

Join Date:
<input type="date" name="joinDate" required><br><br>

Rent Amount:
<input type="number" step="0.01" name="rentAmount" required><br><br>

Remarks:
<input type="text" name="remarks"><br><br>

<input type="hidden" name="operation" value="newRecord">

<input type="submit" value="Add Record">

</form>

<br>
<a href="menu.html">Back to Menu</a>

</body>
</html>
