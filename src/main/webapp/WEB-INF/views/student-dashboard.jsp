<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="jakarta.tags.core" prefix="core"%>

<!DOCTYPE html>
<html>

<head>
    <meta charset="UTF-8">
    <title>Student Dashboard</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/student-dashboard.css">
</head>

<body>

    <div class="dashboard">

        <h1>Library Management System</h1>
        <h2>Student Dashboard</h2>

        <div class="menu">

            <!-- Search Books -->
            <a href="${pageContext.request.contextPath}/book/search" class="card">
                🔍 Search Books
            </a>

            <!-- Available Books -->
            <a href="${pageContext.request.contextPath}/student/available-books" class="card">
    📚 Available Books
</a>

            

            <!-- My Issued Books -->
            <a href="${pageContext.request.contextPath}/student/issues" class="card">
                📕 My Issued Books
            </a>

            <!-- My Reservations -->
            <a href="${pageContext.request.contextPath}/student/reservations" class="card">
                📌 My Reservations
            </a>

            <!-- My Fine -->
            <a href="${pageContext.request.contextPath}/student/fine" class="card">
                💰 My Fine
            </a>

            <!-- My Profile -->
            <a href="${pageContext.request.contextPath}/student/profile" class="card">
                👤 My Profile
            </a>

            <!-- Edit Profile -->
            <a href="${pageContext.request.contextPath}/student/edit-profile" class="card">
                ✏️ Edit Profile
            </a>

        </div>

        <!-- Logout -->
        <a href="${pageContext.request.contextPath}/student/logout"
           class="logout-btn">
            🚪 Logout
        </a>

    </div>

</body>

</html>