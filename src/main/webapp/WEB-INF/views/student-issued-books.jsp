<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="core" %>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>My Issued Books</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/student-issued-books.css">

</head>

<body>

<div class="container">

    <h1>My Issued Books</h1>

    <a href="${pageContext.request.contextPath}/student/dashboard"
       class="back-btn">
        Back to Dashboard
    </a>

    <table>

        <thead>

        <tr>

            <th>Issue ID</th>

            <th>Book</th>

            <th>Copy ID</th>

            <th>Issue Date</th>

            <th>Due Date</th>

            <th>Return Date</th>

            <th>Status</th>

            <th>Fine</th>

        </tr>

        </thead>

        <tbody>

        <core:forEach
                var="issue"
                items="${issues}">

            <tr>

                <td>
                    ${issue.issueId}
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

            </tr>

        </core:forEach>

        </tbody>

    </table>


    <core:if test="${empty issues}">

        <div class="empty">

            No books issued to you.

        </div>

    </core:if>


</div>

</body>

</html>