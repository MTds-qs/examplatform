package com.leoforest.interview.server.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.leoforest.interview.api.vo.InterviewQuestionHistoryVO;
import com.leoforest.interview.server.entity.po.InterviewQuestionHistory;

import java.util.List;

/**
 * 面试题目记录表(InterviewQuestionHistory)表服务接口
 */
public interface InterviewQuestionHistoryService extends IService<InterviewQuestionHistory> {

    List<InterviewQuestionHistoryVO> detail(Long id);

}
