<%@ page contentType="text/html;charset=UTF-8" language="java"%>

<%@ taglib uri="jakarta.tags.core" prefix="core"%>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>Student List</title>

    <link rel="stylesheet"
          href="<core:url value='/css/style.css'/>">

    <link rel="stylesheet"
          href="<core:url value='/css/student-list.css'/>">

</head>

<body>

    <div class="container">

        <h2>Registered Students</h2>

        <table>

            <tr>

                <th>Student ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Phone</th>
                <th>Action</th>

            </tr>


            <core:forEach items="${students}" var="student">

                <tr>

                    <td>${student.studentId}</td>

                    <td>${student.name}</td>

                    <td>${student.email}</td>

                    <td>${student.phone}</td>

                    <td>

                        <a href="<core:url value='/student/view?id=${student.studentId}'/>">
                            View
                        </a>

                        |

                        <a href="<core:url value='/student/edit?id=${student.studentId}'/>">
                            Edit
                        </a>

                        |

                        <a href="<core:url value='/student/delete?id=${student.studentId}'/>">
                            Delete
                        </a>

                    </td>

                </tr>

            </core:forEach>

        </table>

    </div>

</body>

</html>