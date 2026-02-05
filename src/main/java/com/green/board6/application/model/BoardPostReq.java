package com.green.board6.application.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class BoardPostReq {
    // 글 등록 때 필요한 데이터 board 테이블
    private String title;
    private String contents;
}
