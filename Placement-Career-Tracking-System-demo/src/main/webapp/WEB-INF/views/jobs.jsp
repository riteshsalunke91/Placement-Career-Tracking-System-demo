<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Jobs</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<h2>Job List</h2>

<form action="/jobs/save" method="post">
    Title: <input type="text" name="title" required>
    Salary: <input type="number" name="salary" required>
    <button type="submit">Add Job</button>
</form>

<table>
    <tr>
        <th>ID</th>
        <th>Title</th>
        <th>Salary</th>
    </tr>

    <c:forEach var="job" items="${jobs}">
        <tr>
            <td>${job.id}</td>
            <td>${job.title}</td>
            <td>${job.salary}</td>
        </tr>
    </c:forEach>
</table>

<a href="/">⬅ Back to Home</a>

</body>
</html>