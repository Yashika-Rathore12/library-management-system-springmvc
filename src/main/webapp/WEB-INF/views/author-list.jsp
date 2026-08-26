<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib uri="jakarta.tags.core" prefix="core" %>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>Author List</title>

    <link rel="stylesheet"
          href="<core:url value='/css/author-list.css'/>">

</head>

<body>

    <div class="container">

        <h2>Author Management</h2>

        <a href="<core:url value='/author/form'/>">
            Add New Author
        </a>


        <table>

            <thead>

                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Date of Birth</th>
                    <th>Actions</th>
                </tr>

            </thead>


            <tbody>

                <core:forEach var="author"
                              items="${authors}">

                    <tr>

                        <td>
                            ${author.authorId}
                        </td>

                        <td>
                            ${author.name}
                        </td>

                        <td>
                            ${author.dateOfBirth}
                        </td>

                        <td>

                            <a href="<core:url value='/author/view?id=${author.authorId}'/>">
                                View
                            </a>

                            <a href="<core:url value='/author/edit?id=${author.authorId}'/>">
                                Edit
                            </a>

                            <a href="<core:url value='/author/delete?id=${author.authorId}'/>">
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