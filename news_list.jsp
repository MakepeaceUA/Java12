<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head><title>Новости</title></head>
<body>
    <jsp:include page="menu.jsp"/>

    <h2>Новости компании</h2>

    <ul>
        <c:forEach var="news" items="${newsList}">
            <li>
                <h3><a href="?page=news_detail&id=${news.id}">${news.title}</a></h3>
                <img src="${news.mainPhotoUrl}" alt="News Photo" width="100"><br>
                <p>${news.shortDesc}</p>
            </li>
            <br>
        </c:forEach>
    </ul>
</body>
</html>