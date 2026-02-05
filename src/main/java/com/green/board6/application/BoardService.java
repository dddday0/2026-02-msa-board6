package com.green.board6.application;

import com.green.board6.application.model.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BoardService {
    private final BoardMapper boardMapper;

    public int save(BoardPostReq p){
        return boardMapper.save(p);
    }

    public List<BoardGetRes> findAll (String searchText){
        return boardMapper.findAll(searchText);
    }

    public BoardGetOneRes findById (int id){
        return boardMapper.findById(id);
    }

    public int update (BoardPutReq req){
        return boardMapper.update(req);
    }

    public int del(int id) {
        return boardMapper.del(id);
    }
}
