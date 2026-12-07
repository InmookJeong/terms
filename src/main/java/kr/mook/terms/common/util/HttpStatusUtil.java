package kr.mook.terms.common.util;

import org.springframework.http.HttpStatus;

/**
 * HTTP 상태 점검을 위한 Util
 * 
 * @version v.0.1
 * @since 2026.12.02
 * @author Jeong, Inmook
 */
public class HttpStatusUtil {

    /**
     * HTTP 코드가 200인지 점검
     * 
     * @param status
     * @return
     */
    public static boolean isOk(String status) {
        return HttpStatus.OK.toString().equals(status);
    }

    /**
     * HTTP 코드가 400인지 점검
     * 
     * @param status
     * @return
     */
    public static boolean isBadRequest(String status) {
        return HttpStatus.BAD_REQUEST.toString().equals(status);
    }

    /**
     * HTTP 코드가 500인지 점검
     * 
     * @param status
     * @return
     */
    public static boolean isInternalServerError(String status) {
        return HttpStatus.INTERNAL_SERVER_ERROR.toString().equals(status);
    }

}
