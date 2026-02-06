package com.leoforest.circle.server.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.leoforest.circle.api.req.RemoveShareCircleReq;
import com.leoforest.circle.api.req.SaveShareCircleReq;
import com.leoforest.circle.api.req.UpdateShareCircleReq;
import com.leoforest.circle.api.vo.ShareCircleVO;
import com.leoforest.circle.server.entity.po.ShareCircle;

import java.util.List;

/**
 * <p>
 * 圈子信息 服务类
 * </p>
 */
public interface ShareCircleService extends IService<ShareCircle> {

    List<ShareCircleVO> listResult();

    Boolean saveCircle(SaveShareCircleReq req);

    Boolean updateCircle(UpdateShareCircleReq req);

    Boolean removeCircle(RemoveShareCircleReq req);
}
