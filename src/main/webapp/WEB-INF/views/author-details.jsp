<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib uri="jakarta.tags.core" prefix="core" %>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>Author Details</title>

    <link rel="stylesheet"
          href="<core:url value='/css/author-details.css'/>">

</head>

<body>

    <div class="container">

        <h2>Author Details</h2>

        <div class="details">

            <p>
                <strong>Author ID:</strong>
                ${author.authorId}
            </p>

            <p>
                <strong>Name:</strong>
                ${author.name}
            </p>

            <p>
                <strong>Biography:</strong>
                ${author.biography}
            </p>

            <p>
                <strong>Date of Birth:</strong>
                ${author.dateOfBirth}
            </p>

        </div>

        <div class="actions">

            <a href="<core:url value='/author/edit?id=${author.authorId}'/>">
                Edit Author
            </a>

            <a href="<core:url value='/author/list'/>">
                Back to Author List
            </a>

        </div>

    </div>

</body>

</html>