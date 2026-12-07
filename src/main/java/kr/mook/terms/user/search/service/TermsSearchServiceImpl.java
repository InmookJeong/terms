package kr.mook.terms.user.search.service;

import java.util.List;
import java.util.Locale;

import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

import kr.mook.terms.common.constants.MessageConstants;
import kr.mook.terms.common.util.TermsConverter;
import kr.mook.terms.user.search.dto.SimpleTermsSearchRequestDto;
import kr.mook.terms.user.search.dto.SimpleTermsSearchResponseDto;
import kr.mook.terms.user.search.entity.SimpleTerms;
import kr.mook.terms.user.search.persistence.UserTermsSearchMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 사용자 조회용 이용약관 정보 조회 서비스 구현
 * 
 * @version v.1.0
 * @since 2026.11.30
 * @author Jeong, Inmook
 */
@Slf4j
@Service("userTermsSearchService")
@RequiredArgsConstructor
public class TermsSearchServiceImpl implements TermsSearchService {
    
    private final MessageSource messageSource;
    public final UserTermsSearchMapper userTermsSearchMapper;
    
    /**
     * 이용약관 아이디를 통한 이용약관 상세 정보 조회
     */
    @Override
    public SimpleTermsSearchResponseDto detail(long termsId, Locale locale) {
        SimpleTermsSearchResponseDto termsSearchResponseDto = SimpleTermsSearchResponseDto.builder().build();
        if(!this.exists(termsId)) {
            String message = this.messageSource.getMessage(MessageConstants.ERROR_TERMS_NOT_EXISTS, null, locale);
            termsSearchResponseDto.setStatusCode("400");
            termsSearchResponseDto.setMessage(message);
            return termsSearchResponseDto;
        }

        String message = this.messageSource.getMessage(MessageConstants.TERMS_SEARCH, null, locale);
        termsSearchResponseDto.setStatusCode("200");
        termsSearchResponseDto.setMessage(message);
        termsSearchResponseDto.setCount(1);
        termsSearchResponseDto.setResult(this.userTermsSearchMapper.get(termsId));
        return termsSearchResponseDto;
    }

    /**
     * 이용약관 목록 조회
     */
    @Override
    public SimpleTermsSearchResponseDto list(SimpleTermsSearchRequestDto simpleTermsSearchRequestDto, Locale locale) {
        SimpleTerms simpleTerms = TermsConverter.toSimpleTerms(simpleTermsSearchRequestDto);
        List<SimpleTerms> simpleTermsList = this.userTermsSearchMapper.list(simpleTerms);
        int listSize = simpleTermsList.size();

        SimpleTermsSearchResponseDto simpleTermsSearchResponseDto = SimpleTermsSearchResponseDto.builder().build();
        if(listSize == 0) {
            String message = this.messageSource.getMessage(MessageConstants.ERROR_TERMS_NOT_EXISTS, null, locale);
            simpleTermsSearchResponseDto.setStatusCode("400");
            simpleTermsSearchResponseDto.setMessage(message);
            return simpleTermsSearchResponseDto;
        }

        String message = this.messageSource.getMessage(MessageConstants.TERMS_SEARCH_LIST, new String[] {String.valueOf(listSize)}, locale);
        simpleTermsSearchResponseDto.setStatusCode("200");
        simpleTermsSearchResponseDto.setMessage(message);
        simpleTermsSearchResponseDto.setCount(listSize);
        simpleTermsSearchResponseDto.setResult(simpleTermsList);
        return simpleTermsSearchResponseDto;
    }

    /**
     * 이용약관 아이디를 통해 이용약관 테이블에 저장되어 있는지 점검
     * 
     * @param termsId 조회 대상 이용약관 아이디
     * @return
     */
    private boolean exists(long termsId) {
        return this.userTermsSearchMapper.countByTermsId(termsId) > 0;
    }

}
