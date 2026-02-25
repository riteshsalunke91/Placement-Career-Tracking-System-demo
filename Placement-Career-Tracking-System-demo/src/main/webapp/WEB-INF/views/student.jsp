<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Students</title>
</head>
<body>

<h2>Add Student</h2>

<form action="/students/save" method="post">
    Name: <input type="text" name="name"/><br><br>
    Email: <input type="text" name="email"/><br><br>
    Skill: <input type="text" name="skill"/><br><br>
    Branch: <input type="text" name="branch"/><br><br>
    <button type="submit">Save</button>
</form>

<hr>

<h2>All Students</h2>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
        <th>Skill</th>
        <th>Branch</th>
        <th>Action</th>
    </tr>

    <c:forEach var="s" items="${students}">
        <tr>
            <td>${s.id}</td>
            <td>${s.name}</td>
            <td>${s.email}</td>
            <td>${s.skill}</td>
            <td>${s.branch}</td>
            <td>
                <a href="/students/delete/${s.id}">Delete</a> |
                <a href="/applications/student/${s.id}">View Applications</a>
            </td>
        </tr>
    </c:forEach>

</table>

</body>
</html>