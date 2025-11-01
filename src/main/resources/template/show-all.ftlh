<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Все автомобили</title>
</head>
<body>
<h1>Список автомобилей</h1>

<div>
    <a href="${contextPath}/">На главную</a>
</div>

<#if error??>
    <div style="color:red">${error}</div>
</#if>

<#if cars?? && cars?size gt 0>
    <table border="1">
        <tr>
            <th>ID</th>
            <th>Марка</th>
            <th>Модель</th>
            <th>Год</th>
            <th>Цвет</th>
            <th>Цена</th>
        </tr>
        <#list cars as car>
            <tr>
                <td>${car.id}</td>
                <td>${car.brand}</td>
                <td>${car.model}</td>
                <td>${car.year}</td>
                <td>${car.color!''}</td>
                <td>${car.price!0}</td>
                <td>
                    <a href="${contextPath}/showone?id=${car.id}">Редактировать</a>
                </td>
            </tr>
        </#list>
    </table>
<#else>
    <p>Автомобилей не найдено</p>
</#if>
</body>
</html>