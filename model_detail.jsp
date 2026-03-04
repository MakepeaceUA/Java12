<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head><title>${laptop.name}</title></head>
<body>
    <jsp:include page="menu.jsp"/>

    <a href="?page=models"><-- Вернуться к списку моделей</a>

    <h2>${laptop.name}</h2>

    <h3>Характеристики:</h3>
    <p>${laptop.fullSpecs}</p>

    <h3>Фотогалерея модели:</h3>
    <c:forEach var="photo" items="${laptop.galleryPhotos}">
        <img src="${photo}" alt="Laptop photo" width="300" style="margin: 5px;">
    </c:forEach>
</body>
</html>