<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Student Applications</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<h2>📄 Student Applications</h2>

<table border="1" cellpadding="10" cellspacing="0" width="80%">
    <tr>
        <th>Application ID</th>
        <th>Job Title</th>
        <th>Company</th>
        <th>Status</th>
        <th>Update Status</th>
    </tr>

    <c:forEach var="app" items="${applications}">
        <tr>
            <td>${app.id}</td>
            <td>${app.job.title}</td>
            <td>${app.job.company.name}</td>
            <td>${app.status}</td>

            <td>
                <form action="/applications/updateStatus" method="post">
                    <input type="hidden" name="applicationId" value="${app.id}" />
                    <input type="hidden" name="studentId" value="${app.student.id}" />

                    <select name="status">
                        <option value="APPLIED">APPLIED</option>
                        <option value="SELECTED">SELECTED</option>
                        <option value="REJECTED">REJECTED</option>
                    </select>

                    <button type="submit">Update</button>
                </form>
            </td>
        </tr>
    </c:forEach>

</table>

<br>
<a href="/dashboard">⬅ Back to Dashboard</a>

</body>
</html>