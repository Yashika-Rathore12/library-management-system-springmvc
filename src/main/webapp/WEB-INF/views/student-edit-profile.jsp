<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="core" %>

<!DOCTYPE html>
<html>

<head>
    <meta charset="UTF-8">
    <title>Edit Profile</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<div class="container">

    <h2>Edit Profile</h2>

    <form action="${pageContext.request.contextPath}/student/update-profile"
          method="post">

        <input type="hidden"
               name="studentId"
               value="${student.studentId}">

        <label>Name</label>

        <input type="text"
               name="name"
               value="${student.name}"
               required>

        <label>Email</label>

        <input type="email"
               name="email"
               value="${student.email}"
               required>

        <label>Password</label>

        <input type="password"
               name="password"
               value="${student.password}"
               required>

        <label>Phone</label>

        <input type="text"
               name="phone"
               value="${student.phone}"
               required>

        <button type="submit">
            Update Profile
        </button>

    </form>

    <br>

    <a href="${pageContext.request.contextPath}/student/profile">
        Back to Profile
    </a>

</div>

</body>
</html>