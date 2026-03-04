<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head><title>${newsItem.title}</title></head>
<body>
    <jsp:include page="menu.jsp"/>

    <a href="?page=news"><-- Вернуться к новостям</a>

    <h2>${newsItem.title}</h2>
    <p>${newsItem.fullText}</p>

    <h3>Галерея:</h3>
    <c:forEach var="photo" items="${newsItem.galleryPhotos}">
        <img src="${photo}" alt="News detail" width="300" style="margin: 5px;">
    </c:forEach>
</body>
</html>