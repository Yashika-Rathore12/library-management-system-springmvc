<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Search Books</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/book-search.css">
</head>

<body>

<div class="container">

    <h2>Search Books</h2>

    <form action="${pageContext.request.contextPath}/book/search/result"
          method="get">

        <input type="text"
               name="keyword"
               placeholder="Enter Book Title"
               value="${keyword}"
               required>

        <button type="submit">
            Search
        </button>

    </form>

    <core:if test="${param.error == 'notAvailable'}">
        <p style="color:red;">
            Sorry! This book is currently not available.
        </p>
    </core:if>

    <core:if test="${books != null}">

        <h3>Search Result</h3>

        <table>

            <thead>
            <tr>
                <th>Book</th>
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

                        <core:choose>

                            <core:when test="${availableBookIds.contains(book.bookId)}">

                                <form action="${pageContext.request.contextPath}/issue/student-issue"
                                      method="post">

                                    <input type="hidden"
                                           name="bookId"
                                           value="${book.bookId}">

                                    <button type="submit">
                                        Issue Book
                                    </button>

                                </form>

                            </core:when>

                            <core:otherwise>

                                <span style="color:red;">
                                    Not Available
                                </span>

                                <br>

                                <a href="${pageContext.request.contextPath}/reservation/form?bookId=${book.bookId}">
                                    Reserve Book
                                </a>

                            </core:otherwise>

                        </core:choose>

                    </td>

                </tr>

            </core:forEach>

            </tbody>

        </table>

    </core:if>

</div>

</body>
</html>