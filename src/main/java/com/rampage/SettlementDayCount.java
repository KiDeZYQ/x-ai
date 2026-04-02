package com.rampage;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SettlementDayCount {
    /**
     * 国际化支付公司 渠道不同账期  底层工具方法
     * 入参：地区 日期  n（T+n）
     * 给定交易日期和账期，计算资金到账日期
     */
    public LocalDate getIncomeDate(String region, LocalDate tradeDate, Integer n) throws Exception {
        // 校验参数合法性  region是否存在 交易日期是否小于等于当天 n是否大于等0

        // 根据region获取指定地区tradeDate之后的日历数据
        // 1. 看具体实现 如果能够直接获取到指定日期后的n个交易日的数据最方便 可以考虑表设计成存储每一天和是否工作日的标识
        // 2. 如果接口不能获取到指定日期后的第n个交易日的数据，则考虑先获取一段时间的日历数据，然后再进行过滤
        int leftDays = n;
        LocalDate startDate = tradeDate;
        /**
         * 周5 T+0
         * 周5 T+1
         * 周6 T+0
         * 周6 T+1
         */
        // 防止死循环，如果一直没有查询到后续的交易日期说明日历未更新
        int emptyLoop = 0;
        while (leftDays >= 0 && emptyLoop < 100) {
            // 每次获取60条数据，按照自然日排序
            List<RegionCalendar> regionCalendars = getRegionCalenderNotBeforeDate(region, startDate, 60);
            // 过滤出其中的交易日期
            List<RegionCalendar> tradeDays = regionCalendars.stream().filter(day -> Boolean.TRUE.equals(day.workDay)).toList();
            if (tradeDays.isEmpty()) {
                emptyLoop++;
                continue;
            }
            // 如果是剩余0天，也就类似于 T+0 返回第一个交易日即可
            if (leftDays == 0) {
                return tradeDays.getFirst().date;
            }
            // T+n 如果第一天就是传入的开始日期，则应该取第n+1个元素
            if (tradeDays.getFirst().date.equals(startDate)) {
                leftDays += 1;
            }
            if (leftDays <= tradeDays.size()) {
                // 第leftDays个元素的下标为leftDays - 1
                return  tradeDays.get(leftDays - 1).date;
            }
            leftDays -= tradeDays.size();
            startDate = regionCalendars.getLast().date;
        }
        //
        throw new RuntimeException("未找到指定工作日");
    }

    private List<RegionCalendar> getRegionCalenderNotBeforeDate(String region, LocalDate tradeDate, int limitDays) {
        List<RegionCalendar> regionCalendars = new ArrayList<>();
        // TODO: 具体实现逻辑
        return regionCalendars;
    }

    private static class RegionCalendar {
        private LocalDate date;
        private Boolean workDay;
    }
}
