package com.example.boardBackend.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.example.boardBackend.dto.Board;

@Mapper
public interface BoardMapper {

	List<Board> getAllBoards();

	int insertBoard(Board board);

	Board getBoardOne(int boardNo);

	int updateBoard(Board board);

	int deleteBoard(int boardNo);
	
}
