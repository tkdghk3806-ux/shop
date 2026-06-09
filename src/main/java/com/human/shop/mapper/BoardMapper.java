package com.human.shop.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.human.shop.vo.BoardVO;
import com.human.shop.vo.PageVO;

//데이터베이스 작업을 하는게 역할 
@Mapper
public interface BoardMapper {
    public void insertBoard(BoardVO boardvo);
    //selectBoardList 이름만 보면 보드에서 검색해서 리스트로 가져오겠다
    List<BoardVO> selectBoardList(PageVO pagevo);
    //삭제요청- 삭제하겠다. id를 기준으로
    public void deleteById(Long id);

    //id 로 튜플하나 가져오자
    BoardVO getBoardById(Long id);

    void updateById(BoardVO boardvo);

    int getCount();
}

// 만약, 공부했을 때 기준을..만든다..기준으로 공부한다면 ..뇌, 문서 만든다
// 공부했을 때 역할을 기준.. 네이밍, 주석, 코드에 대한 적절한 위치.
// 뇌의 회로 문서, 구술답변