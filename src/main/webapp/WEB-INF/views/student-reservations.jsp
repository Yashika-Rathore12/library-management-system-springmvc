<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib uri="jakarta.tags.core" prefix="core" %>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>My Reservations</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/reservation-list.css">

</head>

<body>

<div class="container">

    <h2>My Reservations</h2>


    <core:choose>

        <core:when test="${empty reservations}">

            <p>
                You have no reservations.
            </p>

        </core:when>


        <core:otherwise>

            <table>

                <thead>

                <tr>

                    <th>Reservation ID</th>

                    <th>Book</th>

                    <th>Reservation Date</th>

                    <th>Status</th>

                    <th>Action</th>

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
                            ${reservation.book.title}
                        </td>

                        <td>
                            ${reservation.reservationDate}
                        </td>

                        <td>
                            ${reservation.status}
                        </td>

                        <td>

                            <core:if test="${reservation.status == 'RESERVED'}">

                                <a href="${pageContext.request.contextPath}/reservation/cancel?id=${reservation.reservationId}"
                                   onclick="return confirm('Cancel this reservation?');">

                                    Cancel

                                </a>

                            </core:if>

                        </td>

                    </tr>

                </core:forEach>

                </tbody>

            </table>

        </core:otherwise>

    </core:choose>


    <br>


    <a href="${pageContext.request.contextPath}/student/dashboard">
        Back to Dashboard
    </a>

</div>

</body>

</html>