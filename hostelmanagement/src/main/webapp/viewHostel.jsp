<html>
<head>
    <title>View Hostel Record</title>
</head>
<body>

<h2>View Hostel Record</h2>

<form action="MainServlet" method="post">

Student Name:
<input type="text" name="studentName" required><br><br>

Join Date:
<input type="date" name="joinDate" required><br><br>

<input type="hidden" name="operation" value="viewRecord">

<input type="submit" value="Search">

</form>

<br>
<a href="menu.html">Back to Menu</a>

</body>
</html>
