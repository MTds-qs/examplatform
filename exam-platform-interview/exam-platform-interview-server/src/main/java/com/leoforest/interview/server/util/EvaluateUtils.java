package com.leoforest.interview.server.util;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.apache.commons.lang3.RandomUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EvaluateUtils {

    private static final List<Evaluate> evaluates = build();

    private static List<Evaluate> build() {
        List<Evaluate> list = new ArrayList<>();
        list.add(new Evaluate(0, 60, "%s掌握较差,要加把劲"));
        list.add(new Evaluate(0, 60, "%s掌握不大行,还要努努力"));
        list.add(new Evaluate(0, 60, "%s掌握有点差,要加把劲"));
        list.add(new Evaluate(0, 60, "%s掌握还是比较弱,还需多练习"));

        list.add(new Evaluate(60, 80, "%s掌握还不错"));
        list.add(new Evaluate(60, 80, "%s掌握好挺好的,可以分享下学习心得"));

        list.add(new Evaluate(80, Integer.MAX_VALUE, "%s掌握的很好"));
        list.add(new Evaluate(80, Integer.MAX_VALUE, "%s掌握的很熟练,未来可期"));
        return list;
    }

    @Data
    @AllArgsConstructor
    private static class Evaluate {
        private double min;
        private double max;
        private String desc;
    }

    public static String avgEvaluate(double score) {
        if (score >= 0 && score < 60) {
            return "掌握较差";
        } else if (score >= 60 && score < 80) {
            return "掌握程度还不错";
        }
        return "掌握程度很好";
    }

    public static String evaluate(double score) {
        List<Evaluate> list = evaluates.stream().filter(item -> score >= item.getMin() && score < item.getMax()).collect(Collectors.toList());
        return list.get(RandomUtils.nextInt(0, list.size())).getDesc();
    }

}
