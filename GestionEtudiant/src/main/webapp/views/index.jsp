<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Rechercher un étudiant</title>
</head>
<body>
    <h2>Recherche d'un étudiant par CNI</h2>

    <form action="./aliasAction" method="get">
        <label for="cniForm">CNI :</label>
        <input type="text" id="cniForm" name="cniForm" required>
        <button type="submit">Rechercher</button>
    </form> <br>
    <a href="<%= request.getContextPath() %>/etudiants">Liste des étudiants</a> 
</body>
</html>
