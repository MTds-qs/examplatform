package com.leoforest.interview.server.service;

import com.leoforest.interview.api.req.InterviewReq;
import com.leoforest.interview.api.req.InterviewSubmitReq;
import com.leoforest.interview.api.req.StartReq;
import com.leoforest.interview.api.vo.InterviewQuestionVO;
import com.leoforest.interview.api.vo.InterviewResultVO;
import com.leoforest.interview.api.vo.InterviewVO;

public interface InterviewService {

    InterviewVO analyse(InterviewReq req);

    InterviewQuestionVO start(StartReq req);

    InterviewResultVO submit(InterviewSubmitReq req);
}
