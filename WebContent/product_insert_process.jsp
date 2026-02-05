<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="DBPkg.ProductVO" %>
<%@ page import="DBPkg.ProductDAO" %>

<%
    // 1. 한글 처리
    request.setCharacterEncoding("UTF-8");

    try {
        // 2. 데이터 받기
        String product_id = request.getParameter("product_id");
        String name = request.getParameter("name");
        String price = request.getParameter("price");
        String weight = request.getParameter("weight");
        String received_at = request.getParameter("received_at");

        // 3. 날짜 형식 보정 (datetime-local의 'T' 문자 제거)
        if(received_at != null) {
            received_at = received_at.replace("T", " ");
        }

        // 4. VO에 담기
        ProductVO vo = new ProductVO();
        vo.setProduct_id(product_id);
        vo.setName(name);
        vo.setPrice(Integer.parseInt(price));
        vo.setWeight(Double.parseDouble(weight));
        vo.setReceived_at(received_at); // 이제 VO가 String이므로 에러 없음!

        // 5. DAO 실행
        ProductDAO dao = new ProductDAO();
        int result = dao.insertProduct(vo);
        
        if(result > 0) {
%>
    <script>
        alert("제품 등록이 완료되었습니다!");
        location.href = "product_list.jsp"; 
    </script>
<%
        } else {
%>
    <script>
        alert("등록 실패!");
        history.back();
    </script>
<%
        }
        
    } catch(Exception e) {
        e.printStackTrace();
%>
    <script>
        alert("오류 발생! 입력값을 확인해주세요.");
        history.back();
    </script>
<%
    }
%>