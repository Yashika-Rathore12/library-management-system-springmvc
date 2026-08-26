<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib uri="jakarta.tags.core" prefix="core" %>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>Category Details</title>

    <link rel="stylesheet"
          href="<core:url value='/css/category-details.css'/>">

</head>

<body>

    <div class="container">

        <h2>Category Details</h2>

        <div class="details">

            <p>
                <strong>Category ID:</strong>
                ${category.categoryId}
            </p>

            <p>
                <strong>Name:</strong>
                ${category.name}
            </p>

            <p>
                <strong>Description:</strong>
                ${category.description}
            </p>

        </div>

        <div class="actions">

            <a href="<core:url value='/category/edit?id=${category.categoryId}'/>">
                Edit Category
            </a>

            <a href="<core:url value='/category/list'/>">
                Back to Category List
            </a>

        </div>

    </div>

</body>

</html>