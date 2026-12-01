package kr.mook.terms.user.search.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 사용자 조회용 이용약관 정보 엔티티<br/>
 * 사용 중인 이용약관 정보만 대상
 * 
 * @version v.1.0
 * @since 2026.11.30
 * @author Jeong, Inmook
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SimpleTerms {

    @Schema(name = "이용약관 아이디", description = "이용약관 아이디는 저장할 때 자동으로 할당된다.", example = "1")
    private Long termsId;

    @Schema(name = "이용약관 제목", description = "이용약관 제목은 관리자가 작성한다.", example = "사이트 이용에 관한 동의")
    private String title;

    @Schema(name = "이용약관 내용", description = "이용약관 내용은 관리자가 작성한다.", example = "사이트 이용 시 사용자의 동작, 전달된 데이터 등을 수집할 수 있습니다.")
    private String contents;

    @Schema(name = "이용약관 내용 유형", description = "일반 텍스트(TEXT), JSON, HTML, 마크다운(MARKDOWN) 형식 중 이용약관의 내용을 작성한 형식을 전달한다.", example = "TEXT")
    private String contentType;

    @Schema(name = "출력 순번", description = "이용약관 목록 조회 시 출력 순번을 결정한다. 출력 순번이 낮을수록 가장 먼저 출력된다.", example = "1")
    private int orderNo;

    @Schema(name = "필수 여부", description = "회원가입 시 필수로 동의해야 하는지 결정한다.", example = "Y")
    private String requireYn;

}
