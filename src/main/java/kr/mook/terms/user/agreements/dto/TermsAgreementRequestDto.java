package kr.mook.terms.user.agreements.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

/**
 * 이용약관 동의/미동의 처리를 위한 DTO
 * 
 * @version v.1.0
 * @since 2026.12.09
 * @author Jeong, Inmook
 */
@Data
@Builder
@AllArgsConstructor
public class TermsAgreementRequestDto {

    @Schema(description = "이용약관 아이디", example = "1")
    private long termsId;

    @Schema(description = "회원 아이디", example = "123")
    private long memberId;
    
    @Schema(description = "이용약관 동의 여부(Y/N)", example = "Y")
    private String agreeYn;

}
