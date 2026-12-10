package kr.mook.terms.user.agreements.api;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.tags.Tag;
import kr.mook.terms.common.util.TermsResponseUtil;
import kr.mook.terms.user.agreements.dto.TermsAgreementRequestDto;
import kr.mook.terms.user.agreements.dto.TermsAgreementResponseDto;
import kr.mook.terms.user.agreements.service.TermsAgreementService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.Locale;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


/**
 * 회원 이용약관 동의 처리 및 동의 목록 관리를 위한 API
 * 
 * @version v.1.0
 * @since 2026.12.08
 * @author Jeong, Inmook
 */
@Slf4j
@Tag(name = "회원 이용약관 동의 처리 및 동의 목록 관리를 위한 API", description = "회원가 이용약관에 동의한 내역을 관리하거나 조회할 수 있다.")
@RestController
@RequestMapping("/api/v1/terms/agreement")
@RequiredArgsConstructor
public class TermsAgreementController {

    private final TermsAgreementService termsAgreementService;

    /**
     * 회원의 이용약관 동의 정보 저장
     * 
     * @param termsAgreementRequestDto 회원이 동의/미동의한 이용약관 정보
     * @param locale 다국어 처리를 위한 언어 형식
     * @return
     */
    @PostMapping
    public ResponseEntity<TermsAgreementResponseDto> saveAgreement(@RequestBody TermsAgreementRequestDto termsAgreementRequestDto, final Locale locale) {
        log.info("##### 회원 이용약관 동의 : {}", termsAgreementRequestDto);
        TermsAgreementResponseDto termsAgreementResponseDto = this.termsAgreementService.save(termsAgreementRequestDto, locale);
        return this._getResponseEntity(termsAgreementResponseDto);
    }
    
    /**
     * 상태코드에 따른 결과 반환 객체 생성
     * 
     * @param termsSearchResponseDto
     * @return
     */
    private ResponseEntity<TermsAgreementResponseDto> _getResponseEntity(final TermsAgreementResponseDto termsAgreementResponseDto) {
        String statusCode = termsAgreementResponseDto.getStatusCode();
        return TermsResponseUtil.makeResponseEntity(termsAgreementResponseDto, statusCode);
    }

}
