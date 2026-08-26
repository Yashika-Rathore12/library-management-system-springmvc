<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="core" %>

<!DOCTYPE html>
<html>

<head>

    <meta charset="UTF-8">

    <title>Available Books</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/student-available-books.css">

</head>

<body>

<div class="container">

    <h2>Available Books</h2>

    <p>
        Browse books available in the library.
    </p>

    <table>

        <thead>

        <tr>

            <th>Book Name</th>
            <th>Author</th>
            <th>Category</th>
            <th>Language</th>
            <th>Action</th>

        </tr>

        </thead>

        <tbody>

        <core:forEach items="${books}" var="book">

            <tr>

                <td>
                    ${book.title}
                </td>

                <td>
                    ${book.author.name}
                </td>

                <td>
                    ${book.category.name}
                </td>

                <td>
                    ${book.language}
                </td>

                <td>

                    <a href="${pageContext.request.contextPath}/reservation/form?bookId=${book.bookId}"
                       class="reserve-btn">

                        Reserve

                    </a>

                </td>

            </tr>

        </core:forEach>

        </tbody>

    </table>

    <br>

    <a href="${pageContext.request.contextPath}/student/dashboard"
       class="back-btn">

        Back to Dashboard

    </a>

</div>

</body>

</html>