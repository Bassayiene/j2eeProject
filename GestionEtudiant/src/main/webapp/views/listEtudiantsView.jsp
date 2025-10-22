<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="ensa.etudiant.model.Etudiant" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Liste des étudiants</h2>
<table border="1">
    <tr>
        <th>Nom</th>
        <th>ID</th>
    </tr>
    <%
    	@SuppressWarnings("unchecked")
    	List<Etudiant> liste = (List<Etudiant>) request.getAttribute("MaListe");
        for (Etudiant etudiant : liste) {
    %>
    <tr>
        <td><%= etudiant.getNom() %></td>
        <td><%= etudiant.getCni() %></td>
    </tr>
    <%
        }
    %>
</table>
</body>
</html>