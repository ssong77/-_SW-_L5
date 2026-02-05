package ErrorPkg;

import java.util.HashMap;

public class ErrorSearch {
    private String error_code;
    private String error_cause;

    // Getter & Setter
    public String getError_code() {
        return error_code;
    }

    public void setError_code(String error_code) {
        this.error_code = error_code;
    }

    public String getError_cause() {
        return error_cause;
    }

    // 핵심 기능: 회원번호로 연락처 찾기
    public String errorCheck() {
        // 이 문장은 반드시 포함 (문제 요건)
        System.out.println("** ErrorSearch.java 실행 **");
        
        this.error_cause = null;
        
        // 데이터 세팅 (문제지 데이터)
        HashMap<String, String> errorTable = new HashMap<String, String>();
        errorTable.put("ABC001", "010-1111-1111");
        errorTable.put("ABC002", "010-1111-2222");
        errorTable.put("ABC003", "010-1111-3333");

        try {
            // 맵에서 회원번호(Key)로 연락처(Value) 가져오기
            this.error_cause = errorTable.get(this.error_code);
            
            // 등록된 번호가 없을 경우 (null 체크)
            if (this.error_cause == null) {
                this.error_cause = "등록되지 않은 회원입니다!!";
            }
            
            return this.error_cause;

        } catch (Exception e) {
            this.error_cause = "등록되지 않은 오류!!";
            return this.error_cause;
        }
    }
}