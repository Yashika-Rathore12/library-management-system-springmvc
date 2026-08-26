<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib uri="jakarta.tags.core" prefix="core" %>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>Author Management</title>

    <link rel="stylesheet"
          href="<core:url value='/css/author-form.css'/>">

</head>

<body>

    <div class="container">

        <h2>Author Management</h2>


        <!-- UPDATE FORM -->

        <core:if test="${author.authorId > 0}">

            <h3>Update Author</h3>

            <form action="<core:url value='/author/update'/>"
                  method="post">

                <input type="hidden"
                       name="authorId"
                       value="${author.authorId}">


                <label>Name</label>

                <input type="text"
                       name="name"
                       value="${author.name}"
                       required>


                <label>Biography</label>

                <textarea name="biography"
                          required>${author.biography}</textarea>


                <label>Date of Birth</label>

                <input type="date"
                       name="dateOfBirth"
                       value="${author.dateOfBirth}"
                       required>


                <button type="submit">
                    Update Author
                </button>

            </form>

        </core:if>


        <!-- REGISTER FORM -->

        <core:if test="${author.authorId == 0}">

            <h3>Add New Author</h3>

            <form action="<core:url value='/author/save'/>"
                  method="post">


                <label>Name</label>

                <input type="text"
                       name="name"
                       placeholder="Enter Author Name"
                       required>


                <label>Biography</label>

                <textarea name="biography"
                          placeholder="Enter Author Biography"
                          required></textarea>


                <label>Date of Birth</label>

                <input type="date"
                       name="dateOfBirth"
                       required>


                <button type="submit">
                    Add Author
                </button>

            </form>

        </core:if>

    </div>

</body>

</html>