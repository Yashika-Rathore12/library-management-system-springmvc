<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="core" %>

<!DOCTYPE html>
<html>

<head>
    <meta charset="UTF-8">
    <title>My Profile</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<div class="container">

    <h2>My Profile</h2>

    <p>
        <strong>Student ID:</strong>
        ${student.studentId}
    </p>

    <p>
        <strong>Name:</strong>
        ${student.name}
    </p>

    <p>
        <strong>Email:</strong>
        ${student.email}
    </p>

    <p>
        <strong>Phone:</strong>
        ${student.phone}
    </p>

    <br>

    <a href="${pageContext.request.contextPath}/student/edit-profile">
        Edit Profile
    </a>

    <br><br>

    <a href="${pageContext.request.contextPath}/student/dashboard">
        Back to Dashboard
    </a>

</div>

</body>
</html>