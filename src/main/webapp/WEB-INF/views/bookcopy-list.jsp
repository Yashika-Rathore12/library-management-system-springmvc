<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="core" %>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>Book Copy List</title>

    <link rel="stylesheet"
          href="<core:url value='/css/bookcopy-list.css'/>">

</head>

<body>

<div class="container">

    <h2>Book Copies</h2>

    <a href="<core:url value='/bookcopy/form'/>">
        Add New Book Copy
    </a>

    <table>

        <thead>

            <tr>
                <th>Copy ID</th>
                <th>Book</th>
                <th>Status</th>
                <th>Actions</th>
            </tr>

        </thead>

        <tbody>

            <core:forEach var="bookCopy" items="${bookCopies}">

                <tr>

                    <td>
                        ${bookCopy.copyId}
                    </td>

                    <td>
                        ${bookCopy.book.title}
                    </td>

                    <td>
                        ${bookCopy.status}
                    </td>

                    <td>

                        <a href="<core:url value='/bookcopy/edit?id=${bookCopy.copyId}'/>">
                            Edit
                        </a>

                        <a href="<core:url value='/bookcopy/delete?id=${bookCopy.copyId}'/>"
                           onclick="return confirm('Are you sure you want to delete this copy?');">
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