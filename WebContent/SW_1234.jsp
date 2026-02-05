<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="AuthorPkg.AuthorInfo" %>
<%@ page import="ErrorPkg.ErrorSearch" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원번호 조회 결과</title>
</head>
<body>

    <jsp:useBean id="author" class="AuthorPkg.AuthorInfo" scope="page" />
    <jsp:useBean id="search" class="ErrorPkg.ErrorSearch" scope="page" />

    <jsp:setProperty property="error_code" name="search" />

    <%
        // 회원번호를 바탕으로 연락처를 찾는 메서드 실행
        search.errorCheck();
    %>

    <div align="center" style="margin-top: 50px;">
        
        <h2>회원번호 조회 결과</h2>
        
        <table border="1" width="400">
            <tr>
                <td width="120" align="center" bgcolor="#f0f0f0">회원번호</td>
                <td align="center">
                    <jsp:getProperty property="error_code" name="search" />
                </td>
            </tr>
            <tr>
                <td align="center" bgcolor="#f0f0f0">연락처</td>
                <td align="center">
                    <jsp:getProperty property="error_cause" name="search" />
                </td>
            </tr>
            <tr>
                <td align="center" bgcolor="#f0f0f0">조회일시</td>
                <td align="center">
                    <%= author.getTime() %>
                </td>
            </tr>
        </table>
        
        <br><br>
        
        <div style="border: 1px solid black; padding: 10px; width: 500px;">
            작성자: [<jsp:getProperty property="name" name="author" />] 
            비번 : [<jsp:getProperty property="bibun" name="author" />] 
            작성일: [<jsp:getProperty property="date" name="author" />]
        </div>

    </div> </body>
</html>