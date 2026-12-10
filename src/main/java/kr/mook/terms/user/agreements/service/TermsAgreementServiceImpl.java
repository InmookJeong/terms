package kr.mook.terms.user.agreements.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.mook.terms.common.constants.MessageConstants;
import kr.mook.terms.user.agreements.dto.TermsAgreementRequestDto;
import kr.mook.terms.user.agreements.dto.TermsAgreementResponseDto;
import kr.mook.terms.user.agreements.entity.TermsAgreement;
import kr.mook.terms.user.agreements.persistence.TermsAgreementMapper;
import kr.mook.terms.user.agreements.util.TermsAgreementConverter;
import kr.mook.terms.user.search.service.TermsSearchService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 회원 이용약관 동의 처리 및 동의 목록 조회 서비스 구현
 * 
 * @version v.1.0
 * @since 2026.12.08
 * @author Jeong, Inmook
 */
@Slf4j
@Service("termsAgreementService")
@RequiredArgsConstructor
public class TermsAgreementServiceImpl implements TermsAgreementService {

    private final MessageSource messageSource;
    private final TermsSearchService termsSearchService;
    private final TermsAgreementMapper termsAgreementMapper;

    /**
     * 회원 이용약관 동의/미동의 정보 저장
     */
    @Transactional
    @Override
    public TermsAgreementResponseDto save(final TermsAgreementRequestDto termsAgreementRequestDto, final Locale locale) {
        // 잘못된 termsId가 전달되었을 경우
        if(!_existTerms(termsAgreementRequestDto.getTermsId()))
            return this._getErrorResponse(MessageConstants.ERROR_TERMS_NOT_VALID_TERMS_ID, locale);
        
        // 잘못된 userId가 전달되었을 경우
        if(termsAgreementRequestDto.getMemberId() <= 0)
            return this._getErrorResponse(MessageConstants.ERROR_TERMS_NOT_VALID_MEMBER_ID, locale);
        
        // 잘못된 agreeYn이 전달되었을 경우
        if(!this._validAgreeYn(termsAgreementRequestDto))
            return this._getErrorResponse(MessageConstants.ERROR_TERMS_NOT_VALID_USE_YN, locale);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        TermsAgreement termsAgreement = TermsAgreementConverter.toTermsAgreement(termsAgreementRequestDto);
        termsAgreement.setAgreeDate(LocalDateTime.now().format(formatter));
        int count = this.termsAgreementMapper.save(termsAgreement);
        return this._getSuccessResponse(count, MessageConstants.TERMS_AGREEMENT_SAVE, locale);
    }

    /**
     * 이용약관 아이디가 사용자 조회 테이블에 저장되어 있는지 점검
     * 
     * @param termsId 점검 대상 이용약관 아이디
     * @return
     */
    private boolean _existTerms(final long termsId) {
        return this.termsSearchService.exists(termsId);
    }

    /**
     * 이용약관 동의 정보가 적절하게 전달되었는지 점검<br/>
     * Y 또는 N으로 전달받았을 경우에만 true 반환
     * 
     * @param termsAgreementRequestDto 회원으로부터 전달받은 이용약관 동의 정보
     * @return
     */
    private boolean _validAgreeYn(final TermsAgreementRequestDto termsAgreementRequestDto) {
        String agreeYn = termsAgreementRequestDto.getAgreeYn().toUpperCase();
        if(agreeYn == null) return false;
        if("Y".equalsIgnoreCase(agreeYn)) return true;
        if("N".equalsIgnoreCase(agreeYn)) return true;
        return false;
    }

    /**
     * 오류 메시지를 포함한 결과 반환
     * 
     * @param statusCode 오류 상태 코드
     * @param locale 다국어 처리를 위한 언어 형식
     * @return 오류 메시지를 포함한 결과 반환
     */
    private TermsAgreementResponseDto _getErrorResponse(final String statusCode, final Locale locale) {
        String message = this.messageSource.getMessage(statusCode, null, locale);
        return TermsAgreementResponseDto.builder()
                                        .statusCode("400")
                                        .message(message)
                                        .build();
    }

    /**
     * 이용약관 동의 정보 저장 성공에 대한 결과 반환
     * 
     * @param count 치리된 이용약관 동의 정보 건수
     * @param statusCode 이용약관 동의 처리 상태 코드
     * @param locale 다국어 처리를 위한 언어 형식
     * @return 이용약관 동의 처리 성공에 대한 결과 반환
     */
    private TermsAgreementResponseDto _getSuccessResponse(final int count, final String statusCode, final Locale locale) {
        String message = this.messageSource.getMessage(statusCode, new String[] {String.valueOf(count)}, locale);
        return TermsAgreementResponseDto.builder()
                                        .statusCode("200")
                                        .message(message)
                                        .count(count)
                                        .build();
    }

}
