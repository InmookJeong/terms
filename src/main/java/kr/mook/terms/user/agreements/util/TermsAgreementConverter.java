package kr.mook.terms.user.agreements.util;

import kr.mook.terms.user.agreements.dto.TermsAgreementRequestDto;
import kr.mook.terms.user.agreements.entity.TermsAgreement;

/**
 * 이용약관 동의/미동의 처리를 위한 객체를 이용약관 동의/미동의 처리를 위한 엔티티로 변환
 * 
 * @version v.1.0
 * @since 2026.12.09
 * @author Jeong, Inmook
 */
public class TermsAgreementConverter {

    /**
     * 회원으로부터 전달받은 이용약관 동의/미동의 정보(TermsAgreementRequestDto)를 데이터베이스에 저장할 수 있도록 TermsAgreement(Entity)로 변환
     * @param termsAgreementRequestDto 회원으로부터 전달받은 이용약관 동의/미동의 정보
     * @return 변환된 TermsAgreement(Entity)
     */
    public static TermsAgreement toTermsAgreement(final TermsAgreementRequestDto termsAgreementRequestDto) {
        return TermsAgreement.builder()
                             .termsId(termsAgreementRequestDto.getTermsId())
                             .memberId(termsAgreementRequestDto.getMemberId())
                             .agreeYn(termsAgreementRequestDto.getAgreeYn())
                             .build();
    }

}
