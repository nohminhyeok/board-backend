package com.example.boardBackend.service;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.example.boardBackend.mapper.BoardMapper;
import com.example.boardBackend.dto.Board;

@Service
@RequiredArgsConstructor
public class BoardService {
    private final BoardMapper boardMapper;

    public List<Board> getAllBoards() {
        return boardMapper.getAllBoards();
    }

    public int insertBoard(Board board) {
		return boardMapper.insertBoard(board);
    }

	public Board getBoardOne(int boardNo) {

		return boardMapper.getBoardOne(boardNo);
	}

	public int updateBoard(Board board) {
		return boardMapper.updateBoard(board);
	}

	public int deleteBoard(int boardNo) {
		return boardMapper.deleteBoard(boardNo);
	}
}
