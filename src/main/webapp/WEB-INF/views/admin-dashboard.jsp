<%@ page contentType="text/html;charset=UTF-8" language="java"%>

<%@ taglib uri="jakarta.tags.core" prefix="core"%>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>Admin Dashboard</title>

    <link rel="stylesheet"
          href="<core:url value='/css/admin-dashboard.css'/>">

</head>

<body>

    <div class="dashboard">

        <h1>Library Management System</h1>

        <h2>Admin Dashboard</h2>


        <div class="menu">

            <!-- Student Management -->
            <a href="<core:url value='/student/list'/>"
               class="card">
                Student Management
            </a>


            <!-- Book Management -->
            <a href="<core:url value='/book/list'/>"
               class="card">
                Book Management
            </a>


            <!-- Author Management -->
            <a href="<core:url value='/author/list'/>"
               class="card">
                Author Management
            </a>


            <!-- Category Management -->
            <a href="<core:url value='/category/list'/>"
               class="card">
                Category Management
            </a>


            <!-- Book Copy Management -->
            <a href="<core:url value='/bookcopy/list'/>"
               class="card">
                Book Copy Management
            </a>


            <!-- Issue / Return -->
            <a href="<core:url value='/issue/list'/>"
               class="card">
                Issue / Return Management
            </a>


            <!-- Reservation -->
            <a href="<core:url value='/reservation/list'/>"
               class="card">
                Reservation Management
            </a>

        </div>


        <!-- Logout -->
        <a href="<core:url value='/admin/logout'/>"
           class="logout-btn">
            Logout
        </a>

    </div>

</body>

</html>