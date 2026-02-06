package com.leoforest.circle.server.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.leoforest.circle.api.common.PageResult;
import com.leoforest.circle.api.req.GetShareMomentReq;
import com.leoforest.circle.api.req.RemoveShareMomentReq;
import com.leoforest.circle.api.req.SaveMomentCircleReq;
import com.leoforest.circle.api.vo.ShareMomentVO;
import com.leoforest.circle.server.entity.po.ShareMoment;

/**
 * <p>
 * 动态信息 服务类
 * </p>
 */
public interface ShareMomentService extends IService<ShareMoment> {

    Boolean saveMoment(SaveMomentCircleReq req);

    PageResult<ShareMomentVO> getMoments(GetShareMomentReq req);

    Boolean removeMoment(RemoveShareMomentReq req);

    void incrReplyCount(Long id, int count);

}
