<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="core" %>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>Book Copy Management</title>

    <link rel="stylesheet"
          href="<core:url value='/css/bookcopy-form.css'/>">

</head>

<body>

<div class="container">

    <h2>Book Copy Management</h2>

    <!-- ADD BOOK COPY -->

    <core:if test="${bookCopy.copyId == 0}">

        <h3>Add New Book Copy</h3>

        <form action="<core:url value='/bookcopy/save'/>"
              method="post">

            <!-- BOOK -->

            <label>Book</label>

            <select name="book.bookId" required>

                <option value="">
                    Select Book
                </option>

                <core:forEach var="book" items="${books}">

                    <option value="${book.bookId}">
                        ${book.title}
                    </option>

                </core:forEach>

            </select>

            <!-- STATUS -->

            <label>Status</label>

            <select name="status" required>

                <option value="">
                    Select Status
                </option>

                <option value="AVAILABLE">
                    Available
                </option>

                <option value="ISSUED">
                    Issued
                </option>

                <option value="RESERVED">
                    Reserved
                </option>

            </select>

            <button type="submit">
                Add Book Copy
            </button>

        </form>

    </core:if>


    <!-- UPDATE BOOK COPY -->

    <core:if test="${bookCopy.copyId > 0}">

        <h3>Update Book Copy</h3>

        <form action="<core:url value='/bookcopy/update'/>"
              method="post">

            <input type="hidden"
                   name="copyId"
                   value="${bookCopy.copyId}">

            <!-- BOOK -->

            <label>Book</label>

            <select name="book.bookId" required>

                <core:forEach var="book" items="${books}">

                    <option value="${book.bookId}"
                        ${bookCopy.book.bookId == book.bookId ? 'selected' : ''}>

                        ${book.title}

                    </option>

                </core:forEach>

            </select>

            <!-- STATUS -->

            <label>Status</label>

            <select name="status" required>

                <option value="AVAILABLE"
                    ${bookCopy.status == 'AVAILABLE' ? 'selected' : ''}>
                    Available
                </option>

                <option value="ISSUED"
                    ${bookCopy.status == 'ISSUED' ? 'selected' : ''}>
                    Issued
                </option>

                <option value="RESERVED"
                    ${bookCopy.status == 'RESERVED' ? 'selected' : ''}>
                    Reserved
                </option>

            </select>

            <button type="submit">
                Update Book Copy
            </button>

        </form>

    </core:if>

</div>

</body>

</html>