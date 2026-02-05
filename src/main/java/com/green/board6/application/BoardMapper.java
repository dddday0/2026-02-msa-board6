package com.green.board6.application;

import com.green.board6.application.model.*;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BoardMapper {
     int save(BoardPostReq p);
     List<BoardGetRes> findAll(String searchText);
     BoardGetOneRes findById(int id);
     int update(BoardPutReq req);
     int del(int delBoard);
}
