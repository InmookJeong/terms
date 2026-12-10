package kr.mook.terms.user.search.service;

import java.util.Locale;

import kr.mook.terms.user.search.dto.SimpleTermsSearchRequestDto;
import kr.mook.terms.user.search.dto.SimpleTermsSearchResponseDto;

/**
 * 사용자 조회용 이용약관 조회를 위한 서비스
 * 
 * @version v.1.0
 * @since 2026.11.30
 * @author Jeong, Inmook
 */
public interface TermsSearchService {

    /**
     * 이용약관 아이디를 통한 이용약관 정보 상세 조회<br/>
     * 이용약관 아이디가 저장되어 있지 않으면 오류 메시지 반환<br/>
     * 이용약관 아이디가 저장되어 있으면 상세 정보 반환<br/>
     * 
     * @param termsId 조회 대상 이용약관 아이디
     * @param locale 다국어 처리를 위한 언어 형식
     * @return
     */
    public SimpleTermsSearchResponseDto detail(final long termsId, final Locale locale);

    /**
     * 사용자 이용약관 목록 조회<br/>
     * 이용약관 제목, 내용 유형, 사용여부, 필수여부 조건을 이용하여 저장된 이용약관 목록을 출력<br/>
     * 
     * @param simpleTermsSearchRequestDto 이용약관 목록 조회를 위한 조건 값을 전달하는 객체(제목, 내용 유형, 사용여부, 필수여부)
     * @param locale 다국어 처리를 위한 언어 형식
     * @return
     */
    public SimpleTermsSearchResponseDto list(final SimpleTermsSearchRequestDto simpleTermsSearchRequestDto, final Locale locale);

    /**
     * 이용약관 아이디를 통해 이용약관 정보가 있는지 점검
     * 
     * @param termsId 조회 대상 이용약관 아이디
     * @return
     */
    public boolean exists(long termsId);

}
