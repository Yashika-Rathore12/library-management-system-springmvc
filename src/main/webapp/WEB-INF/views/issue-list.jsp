<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib uri="jakarta.tags.core" prefix="core" %>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>Issued Books</title>

    <link rel="stylesheet"
          href="<core:url value='/css/issue-list.css'/>">

</head>

<body>

<div class="container">

    <h2>Issued Books</h2>

    <a href="<core:url value='/issue/form'/>">
        Issue New Book
    </a>

    <br>
    <br>

    <table>

        <thead>

            <tr>
                <th>Issue ID</th>
                <th>Student</th>
                <th>Book</th>
                <th>Copy ID</th>
                <th>Issue Date</th>
                <th>Due Date</th>
                <th>Return Date</th>
                <th>Status</th>
                <th>Fine</th>
                <th>Fine Status</th>
                <th>Payment Date</th>
                <th>Actions</th>
            </tr>

        </thead>

        <tbody>

            <core:forEach var="issue" items="${issues}">

                <tr>

                    <td>
                        ${issue.issueId}
                    </td>

                    <td>
                        ${issue.student.name}
                    </td>

                    <td>
                        ${issue.bookCopy.book.title}
                    </td>

                    <td>
                        ${issue.bookCopy.copyId}
                    </td>

                    <td>
                        ${issue.issueDate}
                    </td>

                    <td>
                        ${issue.dueDate}
                    </td>

                    <td>
                        ${issue.returnDate}
                    </td>

                    <td>
                        ${issue.status}
                    </td>

                    <td>
                        ₹${issue.fine}
                    </td>

                    <td>
                        <core:choose>
                            <core:when test="${issue.finePaid}">
                                PAID
                            </core:when>
                            <core:when test="${issue.fine > 0}">
                                <form action="<core:url value='/fine/pay'/>"
                                      method="post">

                                    <input type="hidden"
                                           name="issueId"
                                           value="${issue.issueId}">

                                    <button type="submit">
                                        Mark Paid
                                    </button>

                                </form>
                            </core:when>
                            <core:otherwise>
                                NO FINE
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

                    <td>

                        <a href="<core:url value='/issue/edit?id=${issue.issueId}'/>">
                            Edit
                        </a>

                        &nbsp;

                        <a href="<core:url value='/issue/delete?id=${issue.issueId}'/>"
                           onclick="return confirm('Are you sure you want to delete this issue?');">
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