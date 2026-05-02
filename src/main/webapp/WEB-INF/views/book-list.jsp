<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Books List</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/style.css">
</head>
<body>
<div class="container">
    <h1>📖 All Books (with Authors via INNER JOIN)</h1>
    <div class="nav">
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/books/new">+ Add Book</a>
        <a href="${pageContext.request.contextPath}/authors">View Authors</a>
    </div>

    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Book Title</th>
            <th>Genre</th>
            <th>Price (₹)</th>
            <th>Author</th>
            <th>Country</th>
            <th>Action</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="b" items="${booksWithAuthors}">
            <tr>
                <td>${b.bookId}</td>
                <td>${b.bookTitle}</td>
                <td>${b.genre}</td>
                <td>${b.price}</td>
                <td>${b.authorName}</td>
                <td>${b.authorCountry}</td>
                <td>
                    <a class="btn btn-edit" href="${pageContext.request.contextPath}/books/edit/${b.bookId}">Edit</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>
