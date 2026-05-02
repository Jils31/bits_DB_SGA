<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Author</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/style.css">
</head>
<body>
<div class="container">
    <h1>➕ Add New Author</h1>
    <div class="nav">
        <a href="${pageContext.request.contextPath}/authors">Back to Authors</a>
    </div>

    <c:if test="${not empty error}">
        <div class="error">${error}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/authors/save" method="post">
        <label>Name:</label>
        <input type="text" name="name" value="${author.name}" required/>

        <label>Country:</label>
        <input type="text" name="country" value="${author.country}"/>

        <label>Birth Year:</label>
        <input type="number" name="birthYear" value="${author.birthYear}"/>

        <button type="submit" class="btn">Save Author</button>
    </form>
</div>
</body>
</html>
