<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="jakarta.tags.core" prefix="core"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Student Login</title>

<link rel="stylesheet"
      href="<core:url value='/css/student-login.css'/>">

</head>

<body>

<div class="container">

<h2>Student Login</h2>

<core:if test="${error != null}">
<p class="error">${error}</p>
</core:if>

<form action="<core:url value='/student/authenticate'/>"
      method="post">

<label>Email</label>

<input type="email"
       name="email"
       required>

<label>Password</label>

<input type="password"
       name="password"
       required>

<button type="submit">

Login

</button>

</form>

<p class="register">

New Student?

<a href="<core:url value='/student/form'/>">

Register Here

</a>

</p>

</div>

</body>

</html>