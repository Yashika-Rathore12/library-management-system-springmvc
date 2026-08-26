<%@ page contentType="text/html;charset=UTF-8" language="java"%>

<%@ taglib uri="jakarta.tags.core" prefix="core"%>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>Student Details</title>

    <link rel="stylesheet"
          href="<core:url value='/css/student-details.css'/>">

</head>

<body>

    <div class="container">

        <h2>Student Details</h2>

        <div class="details">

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

        </div>

        <a href="<core:url value='/student/list'/>"
           class="back-button">
            Back to Student List
        </a>

    </div>

</body>

</html>