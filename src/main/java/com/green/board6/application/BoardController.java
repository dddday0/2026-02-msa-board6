package com.green.board6.application;

import com.green.board6.application.model.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("api/board")
public class BoardController {

    //BoardService 빈 주소값을 DI 받아주세요.
    private final BoardService boardService;

    // /board post 방식으로 JSON은 BoardPostReq로 받을 수 있도록 메소드 만들기. 리턴타입은 int
    @PostMapping
   public int postBoard(@RequestBody BoardPostReq p){
        log.info("p: {}", p);
        return boardService.save(p);
    }
    //얘의 리턴타입은 BoardGetRes 객체를 여러 개 리턴할 수 있어야 한다.
    @GetMapping
    public List<BoardGetRes> getResList(@RequestParam(name="search_text",required = false) String searchText){
        log.info("searchText: {}, {}", searchText, searchText);
        return boardService.findAll(searchText);
    }

    @GetMapping("{id}")
    public BoardGetOneRes getBoard(@PathVariable int id)  {
        log.info("id: {}", id);
        return boardService.findById(id);
    }

    @PutMapping
    public int putBoard(@RequestBody BoardPutReq req){
        return boardService.update(req);
    }


    @DeleteMapping
    public int delBoard(@RequestParam int id){
        return boardService.del(id);
    }


}
