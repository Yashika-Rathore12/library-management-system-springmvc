<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="core" %>

<!DOCTYPE html>

<html>
<head>

    <meta charset="UTF-8">

    <title>Issue Book</title>

    <link rel="stylesheet"
          href="<core:url value='/css/issue-form.css'/>">

</head>

<body>

<div class="container">

    <h2>Issue Book Management</h2>


    <!-- ========================= -->
    <!-- ADD ISSUE -->
    <!-- ========================= -->

    <core:if test="${issue.issueId == 0}">

        <h3>Issue Book</h3>

        <form action="<core:url value='/issue/save'/>"
              method="post">


            <!-- STUDENT -->

            <label>Student</label>

            <select name="student.studentId" required>

                <option value="">
                    Select Student
                </option>

                <core:forEach var="student"
                              items="${students}">

                    <option value="${student.studentId}">

                        ${student.name}

                    </option>

                </core:forEach>

            </select>


            <!-- BOOK COPY -->

            <label>Book Copy</label>

            <select name="bookCopy.copyId" required>

                <option value="">
                    Select Book Copy
                </option>

                <core:forEach var="bookCopy"
                              items="${bookCopies}">

                    <option value="${bookCopy.copyId}">

                        Copy ${bookCopy.copyId}
                        -
                        ${bookCopy.book.title}
                        -
                        ${bookCopy.status}

                    </option>

                </core:forEach>

            </select>


            <!-- ISSUE DATE -->

            <label>Issue Date</label>

            <input type="date"
                   name="issueDate"
                   required>


            <!-- DUE DATE -->

            <label>Due Date</label>

            <input type="date"
                   name="dueDate"
                   required>


            <!-- STATUS -->

            <label>Status</label>

            <select name="status" required>

                <option value="">
                    Select Status
                </option>

                <option value="ISSUED">
                    Issued
                </option>

                <option value="RETURNED">
                    Returned
                </option>

                <option value="OVERDUE">
                    Overdue
                </option>

            </select>


            <!-- FINE -->

            <label>Fine Amount</label>

            <input type="number"
                   name="fine"
                   step="0.01"
                   min="0"
                   value="0">


            <!-- FINE PAID -->

            <label>Fine Status</label>

            <select name="finePaid">

                <option value="false">
                    No Fine / Unpaid
                </option>

                <option value="true">
                    Paid
                </option>

            </select>


            <!-- FINE PAYMENT DATE -->

            <label>Payment Date</label>

            <input type="date"
                   name="finePaymentDate">


            <button type="submit">

                Issue Book

            </button>

        </form>

    </core:if>



    <!-- ========================= -->
    <!-- UPDATE ISSUE -->
    <!-- ========================= -->

    <core:if test="${issue.issueId > 0}">

        <h3>Update Issue</h3>

        <form action="<core:url value='/issue/update'/>"
              method="post">


            <input type="hidden"
                   name="issueId"
                   value="${issue.issueId}">


            <!-- STUDENT -->

            <label>Student</label>

            <select name="student.studentId" required>

                <core:forEach var="student"
                              items="${students}">

                    <option value="${student.studentId}"
                        ${issue.student.studentId == student.studentId
                          ? 'selected' : ''}>

                        ${student.name}

                    </option>

                </core:forEach>

            </select>


            <!-- BOOK COPY -->

            <label>Book Copy</label>

            <select name="bookCopy.copyId" required>

                <core:forEach var="bookCopy"
                              items="${bookCopies}">

                    <option value="${bookCopy.copyId}"
                        ${issue.bookCopy.copyId == bookCopy.copyId
                          ? 'selected' : ''}>

                        Copy ${bookCopy.copyId}
                        -
                        ${bookCopy.book.title}
                        -
                        ${bookCopy.status}

                    </option>

                </core:forEach>

            </select>


            <!-- ISSUE DATE -->

            <label>Issue Date</label>

            <input type="date"
                   name="issueDate"
                   value="${issue.issueDate}"
                   required>


            <!-- DUE DATE -->

            <label>Due Date</label>

            <input type="date"
                   name="dueDate"
                   value="${issue.dueDate}"
                   required>


            <!-- RETURN DATE -->

            <label>Return Date</label>

            <input type="date"
                   name="returnDate"
                   value="${issue.returnDate}">


            <!-- STATUS -->

            <label>Status</label>

            <select name="status" required>

                <option value="ISSUED"
                    ${issue.status == 'ISSUED'
                      ? 'selected' : ''}>

                    Issued

                </option>

                <option value="RETURNED"
                    ${issue.status == 'RETURNED'
                      ? 'selected' : ''}>

                    Returned

                </option>

                <option value="OVERDUE"
                    ${issue.status == 'OVERDUE'
                      ? 'selected' : ''}>

                    Overdue

                </option>

            </select>


            <!-- FINE AMOUNT -->

            <label>Fine Amount</label>

            <input type="number"
                   name="fine"
                   step="0.01"
                   min="0"
                   value="${issue.fine}">


            <!-- FINE PAID -->

            <label>Fine Status</label>

            <select name="finePaid">

                <option value="false"
                    ${!issue.finePaid ? 'selected' : ''}>

                    No Fine / Unpaid

                </option>

                <option value="true"
                    ${issue.finePaid ? 'selected' : ''}>

                    Paid

                </option>

            </select>


            <!-- PAYMENT DATE -->

            <label>Payment Date</label>

            <input type="date"
                   name="finePaymentDate"
                   value="${issue.finePaymentDate}">


            <button type="submit">

                Update Issue

            </button>

        </form>

    </core:if>

</div>

</body>

</html>