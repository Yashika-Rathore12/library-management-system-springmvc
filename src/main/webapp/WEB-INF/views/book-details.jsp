<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="core" %>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>Book Details</title>

    <link rel="stylesheet"
          href="<core:url value='/css/book-details.css'/>">

</head>

<body>

<div class="container">

    <h2>Book Details</h2>

    <div class="details">

        <p>
            <strong>Book ID:</strong>
            ${book.bookId}
        </p>

        <p>
            <strong>Book Title:</strong>
            ${book.title}
        </p>

        <p>
            <strong>ISBN Number:</strong>
            ${book.isbn}
        </p>

        <p>
            <strong>Language:</strong>
            ${book.language}
        </p>

        <p>
            <strong>Author:</strong>
            ${book.author.name}
        </p>

        <p>
            <strong>Category:</strong>
            ${book.category.name}
        </p>

    </div>

    <div class="actions">

        <a href="<core:url value='/book/edit?id=${book.bookId}'/>">
            Edit Book
        </a>

        <a href="<core:url value='/book/list'/>">
            Back to Book List
        </a>

    </div>

</div>

</body>

</html>