<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="DBPkg.ProductDAO" %>
<%@ page import="DBPkg.ProductVO" %>
<%@ page import="java.util.ArrayList" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>제품 배송 상태 조회</title>
<style>
    body { text-align: center; }
    table { margin: 0 auto; border-collapse: collapse; width: 800px; }
    th, td { border: 1px solid black; padding: 8px; }
    th { background-color: #eee; }
</style>
</head>
<body>

    <header style="height: 50px; line-height: 50px; background: #eee; margin-bottom: 20px;">
        <h2>제품 배송 상태 조회</h2>
    </header>

    <table>
        <tr>
            <th>추적번호</th>
            <th>제품명</th>
            <th>가격</th>
            <th>수량</th>
            <th>합계</th>
            <th>배송상태</th>
        </tr>
        
        <%
            // 1. DAO 부르기
            ProductDAO dao = new ProductDAO();
            
            // 2. 목록 가져오기 (JOIN된 데이터)
            ArrayList<ProductVO> list = dao.getProductList();
            
            // 3. 뿌리기
            for(ProductVO vo : list) {
        %>
        <tr>
            <td><%= vo.getTracking_no() %></td>
            <td><%= vo.getName() %></td>
            <td><%= vo.getPrice() %></td>
            <td><%= vo.getQuantity() %></td>
            <td><%= vo.getTotal_price() %></td>
            <td><%= vo.getStatus() %></td>
        </tr>
        <%
            }
        %>
    </table>
    
    <br>
    <input type="button" value="제품등록하러 가기" onclick="location.href='product_insert.jsp'">
    <input type="button" value="홈으로" onclick="location.href='index.html'">

</body>
</html>