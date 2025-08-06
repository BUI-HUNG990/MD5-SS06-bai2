<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Danh sách sản phẩm</title>
    <link rel="stylesheet"
          href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-3">
    <h2>Danh sách sản phẩm</h2>
    <div class="row">
        <c:forEach var="p" items="${products}">
            <div class="col-md-4 mb-3">
                <div class="card">
                    <img class="card-img-top" src="${p.image}" alt="${p.productName}">
                    <div class="card-body">
                        <h5 class="card-title">${p.productName}</h5>
                        <p class="card-text">${p.description}</p>
                        <p class="card-text">Giá: ${p.price} USD</p>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
</div>
</body>
</html>

