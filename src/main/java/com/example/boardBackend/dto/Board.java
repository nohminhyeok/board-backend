package com.example.boardBackend.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class Board {
	private int boardNo;
	private String title;
	private String content;
	private String writer;
	private LocalDateTime regDate;
	private LocalDateTime updateDate;
	private int viewCount;
}
