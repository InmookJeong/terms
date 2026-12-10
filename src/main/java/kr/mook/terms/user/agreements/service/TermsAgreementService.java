package kr.mook.terms.user.agreements.service;

import java.util.Locale;

import kr.mook.terms.user.agreements.dto.TermsAgreementRequestDto;
import kr.mook.terms.user.agreements.dto.TermsAgreementResponseDto;

/**
 * 회원 이용약관 동의 처리 및 동의 목록 조회를 위한 서비스
 * 
 * @version v.1.0
 * @since 2026.12.08
 * @author Jeong, Inmook
 */
public interface TermsAgreementService {

    /**
     * 회원 이용약관 동의/미동의 정보 저장
     * 
     * @param termsAgreementRequestDto 회원의 이용약관 동의/미동의 처리를 위한 객체
     * @param locale 다국어 처리를 위한 언어 형식
     * @return
     */
    public TermsAgreementResponseDto save(final TermsAgreementRequestDto termsAgreementRequestDto, final Locale locale);

}
