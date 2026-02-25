<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Applications</title>
</head>
<body>

<h2>Student Applications</h2>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Job</th>
        <th>Status</th>
        <th>Update</th>
    </tr>

    <c:forEach var="a" items="${applications}">
        <tr>
            <td>${a.id}</td>
            <td>${a.job.title}</td>
            <td>${a.status}</td>
            <td>
                <form action="/applications/updateStatus" method="post">
                    <input type="hidden" name="applicationId" value="${a.id}"/>
                    <input type="hidden" name="studentId" value="${a.student.id}"/>

                    <select name="status">
                        <option>APPLIED</option>
                        <option>SHORTLISTED</option>
                        <option>REJECTED</option>
                        <option>SELECTED</option>
                    </select>

                    <button type="submit">Update</button>
                </form>
            </td>
        </tr>
    </c:forEach>

</table>

</body>
</html>