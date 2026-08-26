<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib uri="jakarta.tags.core" prefix="core" %>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>Category Management</title>

    <link rel="stylesheet"
          href="<core:url value='/css/category-form.css'/>">

</head>

<body>

    <div class="container">

        <h2>Category Management</h2>


        <!-- UPDATE CATEGORY -->

        <core:if test="${category.categoryId > 0}">

            <h3>Update Category</h3>

            <form action="<core:url value='/category/update'/>"
                  method="post">

                <input type="hidden"
                       name="categoryId"
                       value="${category.categoryId}">


                <label>Name</label>

                <input type="text"
                       name="name"
                       value="${category.name}"
                       required>


                <label>Description</label>

                <textarea name="description"
                          required>${category.description}</textarea>


                <button type="submit">
                    Update Category
                </button>

            </form>

        </core:if>


        <!-- ADD CATEGORY -->

        <core:if test="${category.categoryId == 0}">

            <h3>Add New Category</h3>

            <form action="<core:url value='/category/save'/>"
                  method="post">


                <label>Name</label>

                <input type="text"
                       name="name"
                       placeholder="Enter Category Name"
                       required>


                <label>Description</label>

                <textarea name="description"
                          placeholder="Enter Category Description"
                          required></textarea>


                <button type="submit">
                    Add Category
                </button>

            </form>

        </core:if>

    </div>

</body>

</html>
