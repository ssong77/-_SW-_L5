<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>제품 등록 화면</title>
<style>
    body { text-align: center; }
    table { margin: 0 auto; border-collapse: collapse; width: 600px; }
    th, td { border: 1px solid black; padding: 5px; }
    th { width: 150px; background-color: #eee; }
    input[type="text"], input[type="number"] { width: 95%; }
</style>
</head>
<body>
    
    <header style="height: 50px; line-height: 50px; background: #eee;">
        <h2>제품 등록 화면</h2>
    </header>

    <form action="product_insert_process.jsp" method="post" name="frm">
        <table>
            <tr>
                <th>제품ID</th>
                <td><input type="text" name="product_id" required></td>
            </tr>
            <tr>
                <th>제품명</th>
                <td><input type="text" name="name" required></td>
            </tr>
            <tr>
                <th>가격</th>
                <td><input type="number" name="price" required></td>
            </tr>
            <tr>
                <th>무게(kg)</th>
                <td><input type="number" step="0.01" name="weight" required></td>
            </tr>
            <tr>
                <th>입고일시</th>
                <td>
                    <input type="datetime-local" name="received_at" style="width: 95%;" required>
                </td>
            </tr>
            <tr>
                <td colspan="2" align="center">
                    <input type="submit" value="등록하기">
                    <input type="button" value="목록으로" onclick="location.href='product_list.jsp'">
                </td>
            </tr>
        </table>
    </form>

</body>
</html>