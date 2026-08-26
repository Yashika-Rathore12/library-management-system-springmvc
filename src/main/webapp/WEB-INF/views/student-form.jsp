<%@ page contentType="text/html;charset=UTF-8" language="java"%>

<%@ taglib uri="jakarta.tags.core" prefix="core"%>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>Student Registration</title>

    <link rel="stylesheet"
          href="<core:url value='/css/student-form.css'/>">

</head>


<body>

    <div class="container">

        <h2>Student Registration</h2>


        <!-- UPDATE FORM -->

        <core:if test="${student.studentId > 0}">

            <form action="<core:url value='/student/update'/>"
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
                    Update Student
                </button>

            </form>

        </core:if>


        <!-- REGISTER FORM -->

        <core:if test="${student.studentId == 0}">

            <form action="<core:url value='/student/save'/>"
                  method="post">


                <label>Name</label>

                <input type="text"
                       name="name"
                       required>


                <label>Email</label>

                <input type="email"
                       name="email"
                       required>


                <label>Password</label>

                <input type="password"
                       name="password"
                       required>


                <label>Phone</label>

                <input type="text"
                       name="phone"
                       required>


                <button type="submit">
                    Register Student
                </button>

            </form>

        </core:if>

    </div>

</body>

</html>