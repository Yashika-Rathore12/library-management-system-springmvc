<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="core" %>

<!DOCTYPE html>
<html>

<head>

    <meta charset="UTF-8">

    <title>Book List</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/book-list.css">

</head>

<body>

<div class="container">

    <h2>Book Management</h2>

    <a href="${pageContext.request.contextPath}/book/form">
        Add New Book
    </a>

    <br>
    <br>

    <a href="${pageContext.request.contextPath}/book/search">
        Search Books
    </a>

    <table>

        <thead>

        <tr>

            <th>ID</th>

            <th>Book Name</th>

            <th>Author</th>

            <th>Category</th>

            <th>Language</th>

            <th>Action</th>

        </tr>

        </thead>

        <tbody>

        <core:forEach
                var="book"
                items="${books}">

            <tr>

                <td>
                    ${book.bookId}
                </td>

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

                    <a href="${pageContext.request.contextPath}/book/view?id=${book.bookId}">
                        View
                    </a>

                    <a href="${pageContext.request.contextPath}/book/edit?id=${book.bookId}">
                        Edit
                    </a>

                    <a href="${pageContext.request.contextPath}/book/delete?id=${book.bookId}"
                       onclick="return confirm('Are you sure you want to delete this book?');">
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