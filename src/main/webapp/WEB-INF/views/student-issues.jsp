<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib uri="jakarta.tags.core" prefix="core" %>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>My Issued Books</title>

</head>

<body>

<div class="container">

    <h2>My Issued Books</h2>


    <core:choose>

        <core:when test="${not empty issues}">

            <table border="1">

                <tr>

                    <th>Book Name</th>

                    <th>Issue Date</th>

                    <th>Due Date</th>

                    <th>Return Date</th>

                    <th>Status</th>

                    <th>Fine</th>

                </tr>


                <core:forEach
                        items="${issues}"
                        var="issue">

                    <tr>

                        <td>
                            ${issue.bookCopy.book.title}
                        </td>

                        <td>
                            ${issue.issueDate}
                        </td>

                        <td>
                            ${issue.dueDate}
                        </td>

                        <td>
                            <core:choose>

                                <core:when
                                    test="${issue.returnDate != null}">

                                    ${issue.returnDate}

                                </core:when>

                                <core:otherwise>

                                    -

                                </core:otherwise>

                            </core:choose>
                        </td>

                        <td>
                            ${issue.status}
                        </td>

                        <td>
                            ₹${issue.fine}
                        </td>

                    </tr>

                </core:forEach>

            </table>

        </core:when>


        <core:otherwise>

            <p>
                You have not issued any books.
            </p>

        </core:otherwise>

    </core:choose>


    <br>

    <a href="${pageContext.request.contextPath}/student/dashboard">
        Back to Dashboard
    </a>

</div>

</body>

</html>