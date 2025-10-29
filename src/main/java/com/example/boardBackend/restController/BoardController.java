package com.example.boardBackend.restController;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.example.boardBackend.dto.Board;
import com.example.boardBackend.service.BoardService;

@RestController
@RequestMapping("/api/board")
public class BoardController {

    private final BoardService boardService;

    public BoardController(BoardService boardService) {
        this.boardService = boardService;
    }

    // 게시글 목록
    @GetMapping("/list")
    public List<Board> list() {
        return boardService.getAllBoards();
    }

    // 게시글 등록
    @PostMapping("/write")
    public String insertBoard(@RequestBody Board board) {
        int row = boardService.insertBoard(board);
        return row > 0 ? "success" : "fail";
    }

    // 게시글 상세조회
    @GetMapping("/detail/{boardNo}")
    public Board selectBoardOne(@PathVariable int boardNo) {
        return boardService.getBoardOne(boardNo);
    }

    // 게시글 수정 (PUT으로 변경)
    @PutMapping("/update/{boardNo}")
    public String updateBoard(@PathVariable int boardNo, @RequestBody Board board) {
        board.setBoardNo(boardNo);
        int row = boardService.updateBoard(board);
        return row > 0 ? "success" : "fail";
    }

    // 게시글 삭제
    @DeleteMapping("/delete/{boardNo}")
    public String deleteBoard(@PathVariable int boardNo) {
        int row = boardService.deleteBoard(boardNo);
        return row > 0 ? "success" : "fail";
    }
}
