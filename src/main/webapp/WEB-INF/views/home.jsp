<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Library Management System</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/style.css">
</head>
<body>
<div class="container">
    <h1>📚 Library Management System</h1>
    <div class="nav">
        <a href="${pageContext.request.contextPath}/books">View All Books</a>
        <a href="${pageContext.request.contextPath}/authors">View All Authors</a>
        <a href="${pageContext.request.contextPath}/books/new">Add New Book</a>
        <a href="${pageContext.request.contextPath}/authors/new">Add New Author</a>
    </div>
    <p style="text-align:center; color:#666; margin-top:30px;">
        Manage books and authors with full CRUD support, JPA relationships, and inner-join queries.
    </p>
</div>
</body>
</html>
