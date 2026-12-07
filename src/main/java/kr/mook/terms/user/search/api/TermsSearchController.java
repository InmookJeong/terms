package kr.mook.terms.user.search.api;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.tags.Tag;
import kr.mook.terms.common.util.HttpStatusUtil;
import kr.mook.terms.user.search.dto.SimpleTermsSearchRequestDto;
import kr.mook.terms.user.search.dto.SimpleTermsSearchResponseDto;
import kr.mook.terms.user.search.service.TermsSearchService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.Locale;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


/**
 * 사용자 전용 이용약관 정보 조회를 위한 API
 * 
 * @version v.1.0
 * @since 2026.11.30
 * @author Jeong, Inmook
 */
@Slf4j
@Tag(name = "사용자 전용 이용약관 정보를 조회하기 위한 API", description = "사용자가 현재 사용중인 이용약관의 목록이나 상세 정보를 조회할 수 있다.")
@RestController("userTermsSearchController")
@RequestMapping("/api/v1/terms/search")
@RequiredArgsConstructor
public class TermsSearchController {

    private final TermsSearchService termsSearchService;

    /**
     * 사용자 이용약관 정보 상세 조회
     * 
     * @param termsId 상세 조회 대상 이용약관 아이디
     * @param locale 다국어 처리를 위한 언어 형식
     * @return
     */
    @GetMapping("/{id}")
    public ResponseEntity<SimpleTermsSearchResponseDto> detail(@PathVariable("id") long termsId, final Locale locale) {
        log.info("##### 사용자 이용약관 조회 기능 실행. 조회 대상 이용약관 아이디 : {}", termsId);
        SimpleTermsSearchResponseDto termsSearchResponseDto = this.termsSearchService.detail(termsId, locale);
        return this._getResponseEntity(termsSearchResponseDto);
    }

    /**
     * 사용자 이용약관 목록 조회 API
     * 
     * @param termsSearchRequestDto 조회 조건
     * @param locale 다국어 처리를 위한 언어 형식
     * @return
     */
    @PostMapping
    public ResponseEntity<SimpleTermsSearchResponseDto> list(@RequestBody SimpleTermsSearchRequestDto simpleTermsSearchRequestDto, final Locale locale) {
        log.info("##### 사용자 이용약관 목록 조회 실행. 조회 조건 : {}", simpleTermsSearchRequestDto);
        SimpleTermsSearchResponseDto termsSearchResponseDto = this.termsSearchService.list(simpleTermsSearchRequestDto, locale);
        return this._getResponseEntity(termsSearchResponseDto);
    }
    
    /**
     * 상태코드에 따른 결과 반환 객체 생성
     * 
     * @param termsSearchResponseDto
     * @return
     */
    private ResponseEntity<SimpleTermsSearchResponseDto> _getResponseEntity(final SimpleTermsSearchResponseDto termsSearchResponseDto) {
        String statusCode = termsSearchResponseDto.getStatusCode();

        // 저장 실패
        if(HttpStatusUtil.isBadRequest(statusCode))
            return ResponseEntity.badRequest().body(termsSearchResponseDto);

        // 처리 과정에서 서버 오류 발생
        if(HttpStatusUtil.isInternalServerError(statusCode))
            return ResponseEntity.internalServerError().body(termsSearchResponseDto);

        // 수정 성공
        return ResponseEntity.ok(termsSearchResponseDto);
    }

}
