package kr.mook.terms.user.agreements.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

/**
 * 이용약관 동의/미동의 처리 결과를 반환하기 위한 DTO
 * 
 * @version v.1.0
 * @since 2026.12.09
 * @author Jeong, Inmook
 */
@Data
@Builder
@AllArgsConstructor
public class TermsAgreementResponseDto {

    @Schema(description = "이용약관 동의/미동의 처리 결과 상태코드", example = "SUCCESS")
    private String statusCode;

    @Schema(description = "이용약관 동의/미동의 처리 결과 메시지", example = "이용약관 동의 정보를 저장하였습니다.")
    private String message;

    @Schema(description = "이용약관 동의/미동의 처리 건수", example = "1")
    private long count;
    
}
