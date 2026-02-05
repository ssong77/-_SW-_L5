package DBPkg;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ProductDAO {

	// 1. 제품 등록 (INSERT)
	public int insertProduct(ProductVO vo) {
		Connection con = null;
		PreparedStatement pstmt = null;
		int result = 0;
		
		try {
			con = DBConnection.getConnection();
			
			// 입고일시는 문자열로 받아서 오라클의 TO_DATE 함수로 변환
			String sql = "INSERT INTO TBL_PRODUCT "
					+ "(product_id, name, price, weight, received_at) "
					+ "VALUES (?, ?, ?, ?, TO_DATE(?, 'YYYY-MM-DD HH24:MI'))";
			
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, vo.getProduct_id());
			pstmt.setString(2, vo.getName());
			pstmt.setInt(3, vo.getPrice());
			pstmt.setDouble(4, vo.getWeight());
			pstmt.setString(5, vo.getReceived_at()); // VO가 String이므로 바로 넣음
			
			result = pstmt.executeUpdate();
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try { if(pstmt!=null) pstmt.close(); if(con!=null) con.close(); } catch(Exception e){}
		}
		return result;
	}

	// 2. 배송 상태 조회 (Work 5-2 미리 준비)
	public ArrayList<ProductVO> getProductList() {
		ArrayList<ProductVO> list = new ArrayList<ProductVO>();
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		
		try {
			con = DBConnection.getConnection();
			
			// 3개 테이블 조인 쿼리
			String sql = "SELECT "
					+ "    s.tracking_no, "
					+ "    p.name, "
					+ "    p.price, "
					+ "    i.quantity, "
					+ "    (p.price * i.quantity) AS total_price, "
					+ "    s.status "
					+ "FROM TBL_SHIPMENTS s "
					+ "JOIN TBL_SHIPITEMS i ON s.shipment_id = i.shipment_id "
					+ "JOIN TBL_PRODUCT p ON i.product_id = p.product_id "
					+ "ORDER BY s.shipment_id ASC";
			
			pstmt = con.prepareStatement(sql);
			rs = pstmt.executeQuery();
			
			while(rs.next()) {
				ProductVO vo = new ProductVO();
				// 조회된 컬럼만 세팅
				vo.setTracking_no(rs.getString("tracking_no"));
				vo.setName(rs.getString("name"));
				vo.setPrice(rs.getInt("price"));
				vo.setQuantity(rs.getInt("quantity"));
				vo.setTotal_price(rs.getInt("total_price"));
				vo.setStatus(rs.getString("status"));
				
				list.add(vo);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try { if(rs!=null) rs.close(); if(pstmt!=null) pstmt.close(); if(con!=null) con.close(); } catch(Exception e){}
		}
		return list;
	}
}