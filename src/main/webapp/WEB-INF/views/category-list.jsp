<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib uri="jakarta.tags.core" prefix="core" %>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>Category List</title>

    <link rel="stylesheet"
          href="<core:url value='/css/category-list.css'/>">

</head>

<body>

    <div class="container">

        <h2>Category Management</h2>

        <a href="<core:url value='/category/form'/>">
            Add New Category
        </a>


        <table>

            <thead>

                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Description</th>
                    <th>Actions</th>
                </tr>

            </thead>


            <tbody>

                <core:forEach var="category"
                              items="${categories}">

                    <tr>

                        <td>
                            ${category.categoryId}
                        </td>

                        <td>
                            ${category.name}
                        </td>

                        <td>
                            ${category.description}
                        </td>

                        <td>

                            <a href="<core:url value='/category/view?id=${category.categoryId}'/>">
                                View
                            </a>

                            <a href="<core:url value='/category/edit?id=${category.categoryId}'/>">
                                Edit
                            </a>

                            <a href="<core:url value='/category/delete?id=${category.categoryId}'/>">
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