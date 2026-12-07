package kr.mook.terms.common.util;

import org.springframework.http.ResponseEntity;

/**
 * 이용약관 관리 및 조회 결과 반환을 위한 Util
 * 
 * @version v.1.0
 * @since 2026.12.07
 * @author Jeong, Inmook
 */
public class TermsResponseUtil {

    /**
     * 이용약관 관리 및 조회 결과 생성
     * 
     * @param <T>
     * @param responseObject
     * @param statusCode
     * @return
     */
    public static <T> ResponseEntity<T> makeResponseEntity(T responseObject, String statusCode) {
        // 데이터 처리 실패
        if(HttpStatusUtil.isBadRequest(statusCode))
            return ResponseEntity.badRequest().body(responseObject);

        // 처리 과정에서 서버 오류 발생
        if(HttpStatusUtil.isInternalServerError(statusCode))
            return ResponseEntity.internalServerError().body(responseObject);

        // 데이터 처리 성공
        return ResponseEntity.ok(responseObject);
    }

}
