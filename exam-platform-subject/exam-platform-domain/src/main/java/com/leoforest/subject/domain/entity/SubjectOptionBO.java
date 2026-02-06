package com.leoforest.subject.domain.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 各种类型题目信息BO
 *
 * @author makejava
 * @since 2025-01-04 13:28:00
 */
@Data
public class SubjectOptionBO implements Serializable {
    /**
     * 题目答案
     */
    private String subjectAnswer;

    /**
     * 答案选项
     */
    private List<SubjectAnswerBO> optionList;

    public String getSubjectAnswer() {
        return subjectAnswer;
    }

    public void setSubjectAnswer(String subjectAnswer) {
        this.subjectAnswer = subjectAnswer;
    }

    public List<SubjectAnswerBO> getOptionList() {
        return optionList;
    }

    public void setOptionList(List<SubjectAnswerBO> optionList) {
        this.optionList = optionList;
    }
}

