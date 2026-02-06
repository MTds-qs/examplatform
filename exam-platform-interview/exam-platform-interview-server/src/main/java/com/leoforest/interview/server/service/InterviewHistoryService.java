package com.leoforest.interview.server.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.leoforest.interview.api.common.PageResult;
import com.leoforest.interview.api.req.InterviewHistoryReq;
import com.leoforest.interview.api.req.InterviewSubmitReq;
import com.leoforest.interview.api.vo.InterviewHistoryVO;
import com.leoforest.interview.api.vo.InterviewResultVO;
import com.leoforest.interview.server.entity.po.InterviewHistory;

/**
 * 面试汇总记录表(InterviewHistory)表服务接口
 */
public interface InterviewHistoryService extends IService<InterviewHistory> {

    void logInterview(InterviewSubmitReq req, InterviewResultVO submit);


    PageResult<InterviewHistoryVO> getHistory(InterviewHistoryReq req);

}
