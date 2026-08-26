<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib uri="jakarta.tags.core" prefix="core" %>

<!DOCTYPE html>
<html>

<head>

    <meta charset="UTF-8">

    <title>My Fine</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

<div class="container">

    <h2>My Fine</h2>


    <h3>
        Total Fine: ₹${fine}
    </h3>


    <br>


    <table>

        <tr>

            <th>Issue ID</th>

            <th>Book</th>

            <th>Fine</th>

            <th>Payment Status</th>

            <th>Payment Date</th>

        </tr>


        <core:forEach var="issue"
                      items="${issues}">

            <tr>

                <td>
                    ${issue.issueId}
                </td>


                <td>
                    ${issue.bookCopy.book.title}
                </td>


                <td>
                    ₹${issue.fine}
                </td>


                <td>

                    <core:choose>

                        <core:when test="${issue.finePaid}">

                            PAID

                        </core:when>

                        <core:otherwise>

                            <core:choose>

                                <core:when test="${issue.fine > 0}">

                                    UNPAID

                                </core:when>

                                <core:otherwise>

                                    NO FINE

                                </core:otherwise>

                            </core:choose>

                        </core:otherwise>

                    </core:choose>

                </td>


                <td>

                    <core:choose>

                        <core:when test="${issue.finePaid}">

                            ${issue.finePaymentDate}

                        </core:when>

                        <core:otherwise>

                            -

                        </core:otherwise>

                    </core:choose>

                </td>

            </tr>

        </core:forEach>

    </table>


    <br>


    <a href="${pageContext.request.contextPath}/student/dashboard">

        Back to Dashboard

    </a>

</div>

</body>

</html>