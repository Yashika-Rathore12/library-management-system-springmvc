<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib uri="jakarta.tags.core" prefix="core" %>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>Reservation</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

<div class="container">

    <h2>Reservation</h2>

    <!-- ========================= -->
    <!-- STUDENT RESERVATION -->
    <!-- ========================= -->

    <core:if test="${reservation.reservationId == 0}">

        <p>
            <strong>Book:</strong>
            ${book.title}
        </p>

        <p>
            <strong>Author:</strong>
            ${book.author.name}
        </p>

        <form action="${pageContext.request.contextPath}/reservation/save"
              method="post">

            <input type="hidden"
                   name="bookId"
                   value="${book.bookId}">

            <button type="submit">
                Reserve Book
            </button>

        </form>

        <br>

        <a href="${pageContext.request.contextPath}/book/search">
            Back to Search
        </a>

    </core:if>


    <!-- ========================= -->
    <!-- ADMIN EDIT RESERVATION -->
    <!-- ========================= -->

    <core:if test="${reservation.reservationId != 0}">

        <form action="${pageContext.request.contextPath}/reservation/update"
              method="post">

            <input type="hidden"
                   name="reservationId"
                   value="${reservation.reservationId}">


            <label>Student</label>

            <select name="studentId" required>

                <core:forEach var="student"
                              items="${students}">

                    <option value="${student.studentId}"
                        ${student.studentId == reservation.student.studentId ? 'selected' : ''}>

                        ${student.name}

                    </option>

                </core:forEach>

            </select>


            <br>
            <br>


            <label>Book</label>

            <select name="bookId" required>

                <core:forEach var="bookItem"
                              items="${books}">

                    <option value="${bookItem.bookId}"
                        ${bookItem.bookId == reservation.book.bookId ? 'selected' : ''}>

                        ${bookItem.title}

                    </option>

                </core:forEach>

            </select>


            <br>
            <br>


            <label>Status</label>

            <select name="status" required>

                <option value="RESERVED"
                    ${reservation.status == 'RESERVED' ? 'selected' : ''}>

                    RESERVED

                </option>

                <option value="CANCELLED"
                    ${reservation.status == 'CANCELLED' ? 'selected' : ''}>

                    CANCELLED

                </option>

            </select>


            <br>
            <br>


            <button type="submit">
                Update Reservation
            </button>

        </form>


        <br>


        <a href="${pageContext.request.contextPath}/reservation/list">
            Back to Reservation List
        </a>

    </core:if>

</div>

</body>

</html>