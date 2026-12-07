package kr.mook.terms.common.util;

/**
 * Terms 객체 값 점검을 위한 Util
 * 
 * @version v.0.1
 * @since 2026.12.02
 * @author Jeong, Inmook
 */
public class TermsUtil {

    public static boolean isUseField(String field) {
        return "USE".equalsIgnoreCase(field);
    }

    public static boolean isRequireField(String field) {
        return "REQUIRE".equalsIgnoreCase(field);
    }
    
    public static boolean isUsed(String value) {
        return "Y".equalsIgnoreCase(value);
    }

    public static boolean isRequired(String value) {
        return "Y".equalsIgnoreCase(value);
    }
}
