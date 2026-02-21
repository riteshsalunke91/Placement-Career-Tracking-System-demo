<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Companies</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<h2>Company List</h2>

<form action="/companies/save" method="post">
    Name: <input type="text" name="name" required>
    Location: <input type="text" name="location" required>
    <button type="submit">Add Company</button>
</form>

<table>
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Location</th>
    </tr>

    <c:forEach var="company" items="${companies}">
        <tr>
            <td>${company.id}</td>
            <td>${company.name}</td>
            <td>${company.location}</td>
        </tr>
    </c:forEach>
</table>

<a href="/">⬅ Back to Home</a>

</body>
</html>