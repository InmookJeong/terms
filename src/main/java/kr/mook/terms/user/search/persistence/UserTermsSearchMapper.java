package kr.mook.terms.user.search.persistence;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import kr.mook.terms.user.search.entity.SimpleTerms;

/**
 * 사용자 조회용 이용약관 정보 조회를 위한 영속성 구현
 * 
 * @version v.1.0
 * @since 2026.11.30
 * @author Jeong, Inmook
 */
@Mapper
public interface UserTermsSearchMapper {

    /**
     * 이용약관 아이디를 이용하여 이용약관 상세 정보 조회
     * 
     * @param termsId 조회 대상 이용약관 아이디
     * @return
     */
    public SimpleTerms get(final long termsId);

    /**
     * 이용약관 아이디가 사용자 조회용 이용약관 테이블에 저장되어 있는지 확인하기 위한 건수 조회
     * 
     * @param termsId
     * @return
     */
    public int countByTermsId(final long termsId);

    /**
     * 이용약관 조회 조건을 이용하여 이용약관 목록 조회
     * 
     * @param terms 조회 조건을 전달하기 위한 객체
     * @return
     */
    public List<SimpleTerms> list(final SimpleTerms simpleTerms);

}
