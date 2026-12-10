package kr.mook.terms.user.agreements.entity;

import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 회원의 이용약관 동의/미동의 처리를 위한 엔티티
 * 
 * @version v.1.0
 * @since 2026.12.09
 * @author Jeong, Inmook
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TermsAgreement {

    @Schema(name = "이용약관 동의 아이디", description = "이용약관 동의 아이디는 저장할 때 자동으로 할당된다.", example = "1")
    private Long agreementId;

    @Schema(name = "이용약관 아이디", description = "회원이 동의/미동의한 이용약관 아이디가 전달된다.", example = "1")
    private Long termsId;

    @Schema(name = "회원 아이디", description = "이용약관 동의/미동의한 회원의 아이디가 전달된다.", example = "123")
    private Long memberId;

    @Schema(name = "동의 여부", description = "회원이 이용약관에 동의를 했는지에 대한 여부가 전달된다.", example = "Y")
    private String agreeYn;

    @Schema(name = "동의일시", description = "이용약관 동의/미동의한 시간을 저장한다.", example = "2026-11-01")
    private String agreeDate;

}
