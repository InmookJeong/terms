package kr.mook.terms.common.event;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import kr.mook.terms.admin.search.persistence.TermsSearchMapper;
import kr.mook.terms.common.entity.Terms;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

/**
 * 이용약관 관리(저장/수정/삭제) 결과를 외부로 전송하기 위한 이벤트 핸들러
 * 
 * @version v.1.0
 * @since 2026.11.16
 * @author Jeong, Inmook
 */
@Log4j2
@Component
@RequiredArgsConstructor 
public class TermsEventHandler {

    private final TermsSearchMapper termsSearchMapper;
    private final String _DATA_TYPE = "TERMS"; // 외부 전송할 때 이용약관 데이터임을 알리는 플래그

    /**
     * 이용약관 관리(저장/수정/삭제) 결과 외부 전송
     * 
     * @param event
     */
    @EventListener
    public void termsEventPublisher(TermsEvent event) {
        long termsId = event.getTermsId();
        String status = event.getStatus();  // I : 등록(저장), U : 수정, D : 삭제
        
        Terms terms = null;
        if(!"D".equalsIgnoreCase(status)) terms = this.termsSearchMapper.get(termsId);
        log.info("##### 이용약관 이벤트 퍼블리셔 실행. DATA TYPE : {}, TERMS ID : {}, STATUS : {}, DATA : {}", this._DATA_TYPE, termsId, status, terms);
    }
   
}
