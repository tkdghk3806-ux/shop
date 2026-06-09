package com.human.shop.vo;
import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
@Getter
@Setter
@ToString
// @Builder //객체 만들 떄 jpa 사용시
// @NoArgsConstructor //객체 만들 때 빈 생성자로 만들자
// @AllArgsConstructor // 객체 만들 떄 생성자에 모든 변수가 있다

public class BoardVO {

    // 게시글 번호
    private Long id;

    // 작성자
    private String writer;

    // 제목
    private String title;

    // 내용
    private String content;

    // 조회수
    private int viewCount;

    // 작성일
    private LocalDateTime createdAt;

    // 수정일
    private LocalDateTime updatedAt;

    // 삭제 여부
    private boolean deleted;
    private List<BoardFileVO> Flist;
}
    