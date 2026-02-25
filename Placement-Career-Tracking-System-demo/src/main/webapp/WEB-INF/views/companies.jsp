<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Companies</title>
</head>
<body>

<h2>Add Company</h2>

<form action="/companies/save" method="post">
    Name: <input type="text" name="name"/><br><br>
    Address: <input type="text" name="address"/><br><br>
    Location: <input type="text" name="location"/><br><br>
    Email: <input type="text" name="email"/><br><br>
    <button type="submit">Save</button>
</form>

<hr>

<h2>All Companies</h2>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Location</th>
        <th>Email</th>
        <th>Action</th>
    </tr>

    <c:forEach var="c" items="${companies}">
        <tr>
            <td>${c.id}</td>
            <td>${c.name}</td>
            <td>${c.location}</td>
            <td>${c.email}</td>
            <td>
                <a href="/companies/delete/${c.id}">Delete</a>
            </td>
        </tr>
    </c:forEach>

</table>

</body>
</html>