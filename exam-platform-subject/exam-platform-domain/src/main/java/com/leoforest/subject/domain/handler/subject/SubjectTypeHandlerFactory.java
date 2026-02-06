package com.leoforest.subject.domain.handler.subject;

import com.leoforest.subject.common.enums.SubjectInfoTypeEnum;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 题目类型工厂
 *
 */
@Component
public class SubjectTypeHandlerFactory implements InitializingBean {

    @Resource
    private List<SubjectTypeHandler> subjectTypeHandlerList;

    // 存储SubjectInfoTypeEnum与对应SubjectTypeHandler的映射关系
    private Map<SubjectInfoTypeEnum, SubjectTypeHandler> handlerMap = new HashMap<>();

    /**
     * 根据subjectType获取对应的SubjectTypeHandler处理器。
     *
     * @param subjectType 整型标识符，用于标识具体的主题类型。
     * @return 返回与主题类型对应的SubjectTypeHandler处理器，如果找不到则返回null。
     */
    public SubjectTypeHandler getHandler(int subjectType) {

        SubjectInfoTypeEnum subjectInfoTypeEnum = SubjectInfoTypeEnum.getByCode(subjectType);

        return handlerMap.get(subjectInfoTypeEnum);
    }

    /**
     * 在Spring完成属性注入后执行此方法，初始化handlerMap。
     *
     * @throws Exception 如果初始化过程中发生错误。
     */
    @Override
    public void afterPropertiesSet() throws Exception {
        for (SubjectTypeHandler subjectTypeHandler : subjectTypeHandlerList) {
            // 通过SubjectTypeHandler的getHandlerType方法获取其支持的SubjectInfoTypeEnum类型，
            // 并将其与处理器实例存储到handlerMap中
            handlerMap.put(subjectTypeHandler.getHandlerType(), subjectTypeHandler);
        }
    }
}
