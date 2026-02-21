<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Students</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<h2>Student List</h2>

<form action="/students/save" method="post">
    Name: <input type="text" name="name" required>
    Email: <input type="email" name="email" required>
    Department: <input type="text" name="department" required>
    <button type="submit">Add Student</button>
</form>

<table>
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
        <th>Department</th>
    </tr>

    <c:forEach var="student" items="${students}">
        <tr>
            <td>${student.id}</td>
            <td>${student.name}</td>
            <td>${student.email}</td>
            <td>${student.department}</td>
        </tr>
    </c:forEach>
</table>

<a href="/">⬅ Back to Home</a>

</body>
</html>