<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Автомобили</title>
</head>
<body>
<h1>Система управления автомобилями</h1>

<div>
    <a href="${contextPath}/show">Просмотр всех автомобилей</a>
</div>
<div>
    <a href="${contextPath}/add">Добавить новый автомобиль</a>
</div>

<#if error??>
    <div style="color:red">${error}</div>
</#if>
</body>
</html>