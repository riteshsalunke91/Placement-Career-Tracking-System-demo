<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Jobs</title>
</head>
<body>

<h2>Post Job</h2>

<form action="/jobs/save" method="post">
    Title: <input type="text" name="title"/><br><br>
    Required Skills: <input type="text" name="requiredSkills"/><br><br>
    Salary: <input type="text" name="salary"/><br><br>

    Company:
    <select name="companyId">
        <c:forEach var="c" items="${companies}">
            <option value="${c.id}">${c.name}</option>
        </c:forEach>
    </select>
    <br><br>

    <button type="submit">Post Job</button>
</form>

<hr>

<h2>Search Job</h2>
<form action="/jobs/search" method="get">
    Skill: <input type="text" name="skill"/>
    <button type="submit">Search</button>
</form>

<hr>

<h2>All Jobs</h2>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Title</th>
        <th>Skills</th>
        <th>Salary</th>
        <th>Company</th>
        <th>Action</th>
    </tr>

    <c:forEach var="j" items="${jobs}">
        <tr>
            <td>${j.id}</td>
            <td>${j.title}</td>
            <td>${j.requiredSkills}</td>
            <td>${j.salary}</td>
            <td>${j.company.name}</td>
            <td>
                <a href="/jobs/delete/${j.id}">Delete</a>
            </td>
        </tr>
    </c:forEach>

</table>

</body>
</html>