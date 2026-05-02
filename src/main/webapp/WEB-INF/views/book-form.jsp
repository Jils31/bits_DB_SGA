<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Book</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/style.css">
</head>
<body>
<div class="container">
    <h1>➕ Add New Book</h1>
    <div class="nav">
        <a href="${pageContext.request.contextPath}/books">Back to Books</a>
    </div>

    <c:if test="${not empty error}">
        <div class="error">${error}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/books/save" method="post">
        <label>Title:</label>
        <input type="text" name="title" value="${book.title}" required/>

        <label>ISBN:</label>
        <input type="text" name="isbn" value="${book.isbn}" required/>

        <label>Genre:</label>
        <input type="text" name="genre" value="${book.genre}"/>

        <label>Publication Year:</label>
        <input type="number" name="publicationYear" value="${book.publicationYear}"/>

        <label>Price:</label>
        <input type="number" step="0.01" name="price" value="${book.price}" required/>

        <label>Author:</label>
        <select name="author.id" required>
            <option value="">-- Select Author --</option>
            <c:forEach var="a" items="${authors}">
                <option value="${a.id}">${a.name}</option>
            </c:forEach>
        </select>

        <button type="submit" class="btn">Save Book</button>
    </form>
</div>
</body>
</html>
