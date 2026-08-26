<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib uri="jakarta.tags.core" prefix="core" %>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>Reservation Management</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/reservation-list.css">

</head>

<body>

<div class="container">

    <h2>Reservation Management</h2>

    <table>

        <thead>

        <tr>

            <th>Reservation ID</th>

            <th>Student</th>

            <th>Book</th>

            <th>Reservation Date</th>

            <th>Status</th>

            <th>Actions</th>

        </tr>

        </thead>


        <tbody>

        <core:forEach var="reservation"
                      items="${reservations}">

            <tr>

                <td>
                    ${reservation.reservationId}
                </td>

                <td>
                    ${reservation.student.name}
                </td>

                <td>
                    ${reservation.book.title}
                </td>

                <td>
                    ${reservation.reservationDate}
                </td>

                <td>
                    ${reservation.status}
                </td>

                <td>

                    <a href="${pageContext.request.contextPath}/reservation/edit?id=${reservation.reservationId}">
                        Edit
                    </a>

                    &nbsp;

                    <a href="${pageContext.request.contextPath}/reservation/delete?id=${reservation.reservationId}"
                       onclick="return confirm('Are you sure you want to delete this reservation?');">
                        Delete
                    </a>

                </td>

            </tr>

        </core:forEach>

        </tbody>

    </table>

</div>

</body>

</html>