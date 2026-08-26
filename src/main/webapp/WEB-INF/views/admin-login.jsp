<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="jakarta.tags.core" prefix="core"%>

<!DOCTYPE html>
<html>

<head>
    <meta charset="UTF-8">

    <title>Admin Login</title>

    <link rel="stylesheet"
          href="<core:url value='/css/admin-login.css'/>">
</head>

<body>

    <div class="container">

        <h2>Library Management System</h2>

        <h3>Admin Login</h3>

        <!-- Error Message -->
        <core:if test="${not empty error}">
            <p class="error">${error}</p>
        </core:if>

        <form action="<core:url value='/admin/authenticate'/>"
              method="post">

            <label>Email</label>

            <input type="email"
                   name="email"
                   placeholder="Enter Admin Email"
                   required>

            <label>Password</label>

            <input type="password"
                   name="password"
                   placeholder="Enter Password"
                   required>

            <button type="submit">
                Login
            </button>

        </form>

    </div>

</body>

</html>