<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib uri="jakarta.tags.core" prefix="core" %>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>Book Management</title>

    <link rel="stylesheet"
          href="<core:url value='/css/book-form.css'/>">

</head>

<body>

<div class="container">

    <h2>Book Management</h2>

    <!-- UPDATE BOOK -->

    <core:if test="${book.bookId > 0}">

        <h3>Update Book</h3>

        <form action="<core:url value='/book/update'/>"
              method="post">

            <input type="hidden"
                   name="bookId"
                   value="${book.bookId}">

            <label>Book Title</label>

            <input type="text"
                   name="title"
                   value="${book.title}"
                   required>

            <label>ISBN Number</label>

            <input type="text"
                   name="isbn"
                   value="${book.isbn}"
                   required>

            <label>Language</label>

            <input type="text"
                   name="language"
                   value="${book.language}"
                   required>

            <!-- AUTHOR DROPDOWN -->

            <label>Author</label>

            <select name="author.authorId" required>

                <core:forEach var="author" items="${authors}">

                    <option value="${author.authorId}"
                        ${book.author.authorId == author.authorId ? 'selected' : ''}>

                        ${author.name}

                    </option>

                </core:forEach>

            </select>

            <!-- CATEGORY DROPDOWN -->

            <label>Category</label>

            <select name="category.categoryId" required>

                <core:forEach var="category" items="${categories}">

                    <option value="${category.categoryId}"
                        ${book.category.categoryId == category.categoryId ? 'selected' : ''}>

                        ${category.name}

                    </option>

                </core:forEach>

            </select>

            <button type="submit">

                Update Book

            </button>

        </form>

    </core:if>


    <!-- ADD BOOK -->

    <core:if test="${book.bookId == 0}">

        <h3>Add New Book</h3>

        <form action="<core:url value='/book/save'/>"
              method="post">

            <label>Book Title</label>

            <input type="text"
                   name="title"
                   placeholder="Enter Book Title"
                   required>

            <label>ISBN Number</label>

            <input type="text"
                   name="isbn"
                   placeholder="Enter ISBN Number"
                   required>

            <label>Language</label>

            <input type="text"
                   name="language"
                   placeholder="Enter Language"
                   required>

            <!-- AUTHOR DROPDOWN -->

            <label>Author</label>

            <select name="author.authorId" required>

                <option value="">
                    Select Author
                </option>

                <core:forEach var="author" items="${authors}">

                    <option value="${author.authorId}">

                        ${author.name}

                    </option>

                </core:forEach>

            </select>

            <!-- CATEGORY DROPDOWN -->

            <label>Category</label>

            <select name="category.categoryId" required>

                <option value="">
                    Select Category
                </option>

                <core:forEach var="category" items="${categories}">

                    <option value="${category.categoryId}">

                        ${category.name}

                    </option>

                </core:forEach>

            </select>

            <button type="submit">

                Add Book

            </button>

        </form>

    </core:if>

</div>

</body>

</html>