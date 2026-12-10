package kr.mook.terms.user.agreements.persistence;

import org.apache.ibatis.annotations.Mapper;

import kr.mook.terms.user.agreements.entity.TermsAgreement;

/**
 * 이용약관 동의/미동의 여부 관리(저장/수정 등)를 위한 영속성 구현
 * 
 * @version v.1.0
 * @since 2026.12.09
 * @author Jeong, Inmook
 */
@Mapper
public interface TermsAgreementMapper {

    /**
     * 회원의 이용약관 동의/미동의 정보 저장
     * 
     * @param termsAgreement 저장할 이용약관 동의/미동의 정보
     * @return 저장된 이용약관 개수
     */
    public int save(TermsAgreement termsAgreement);

}
