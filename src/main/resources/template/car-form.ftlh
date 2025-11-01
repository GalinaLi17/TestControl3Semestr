<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title><#if car??>Редактирование<#else>Добавление</#if> автомобиля</title>
</head>
<body>

<h1><#if car??>Редактирование автомобиля<#else>Добавление нового автомобиля</#if></h1>

<div>
    <a href="${contextPath}/show">Назад к списку</a>
</div>

<#if error??>
    <div style="color:red">${error}</div>
</#if>

<form action="<#if car??>${contextPath}/showone<#else>${contextPath}/add</#if>" method="post">

    <#if car??>
        <input type="hidden" name="id" value="${car.id}">
    </#if>

    <div>
        <label>Марка</label>
        <input type="text" name="brand" value="${(car.brand)!''}">
    </div>

    <div>
        <label>Модель</label>
        <input type="text" name="model" value="${(car.model)!''}">
    </div>

    <div>
        <label>Год</label>
        <input type="number" name="year" value="${(car.year)!2023}">
    </div>

    <div>
        <label>Цвет</label>
        <input type="text" name="color" value="${(car.color)!''}">
    </div>

    <div>
        <label>Цена</label>
        <input type="number" name="price" value="${(car.price)!0}">
    </div>

    <div>
        <input type="submit" value="<#if car??>Сохранить<#else>Добавить</#if>">
    </div>
</form>

</body>
</html>