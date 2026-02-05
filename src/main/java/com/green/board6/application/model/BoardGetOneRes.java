package com.green.board6.application.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class BoardGetOneRes {
    private int id;
    private String title;
    private String contents;
    private String createdAt;
}
