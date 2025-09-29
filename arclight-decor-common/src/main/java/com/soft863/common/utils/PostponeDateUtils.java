package com.soft863.common.utils;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**项目延期顺延**/
public class PostponeDateUtils {
    /**
     * 顺延指定工作日天数，跳过节假日、周末，包含调休日
     * @param startDate 起始日期
     * @param daysToAdd 需顺延的工作日数
     * @param holidays 节假日集合（日期不工作）
     * @param workWeekends 调休日集合（周末需工作）
     * @return 顺延后的日期
     */
    public static LocalDate addWorkDays(
            LocalDate startDate,
            int daysToAdd,
            Set<LocalDate> holidays,
            Set<LocalDate> workWeekends
    ) {
        LocalDate current = startDate;
        int remaining = daysToAdd;
        while (remaining > 0) {
            current = current.plusDays(1); // 移动到下一天
            if (isValidWorkDay(current, holidays, workWeekends)) {
                remaining--;
            }
        }
        return current;
    }

    /**
     * 判断日期是否为有效工作日
     * 优先级：调休日 > 节假日 > 普通周末
     */
    public static boolean isValidWorkDay(
            LocalDate date,
            Set<LocalDate> holidays,
            Set<LocalDate> workWeekends
    ) {
        // 1. 调休日视为工作日（即使原本是周末）
        if (workWeekends.contains(date)) {
            return true;
        }
        // 2. 检查是否为节假日
        if (holidays.contains(date)) {
            return false;
        }
        // 3. 普通工作日判断（周一到周五）
        DayOfWeek day = date.getDayOfWeek();
        return day != DayOfWeek.SATURDAY && day != DayOfWeek.SUNDAY;
    }

    // 示例测试
    public static void main(String[] args) {
        // 节假日：2023-10-1 至 2023-10-3（国庆节）
        Set<LocalDate> holidays = new HashSet<>();
        holidays.add(LocalDate.of(2023, 10, 1));
        holidays.add(LocalDate.of(2023, 10, 2));
        holidays.add(LocalDate.of(2023, 10, 3));

        // 调休日：2023-09-30（原周六，调休为工作日）
        Set<LocalDate> workWeekends = new HashSet<>();
        workWeekends.add(LocalDate.of(2023, 9, 30));

        // 测试从2023-09-29（周五）顺延3个工作日
        LocalDate start = LocalDate.of(2023, 9, 29);
        LocalDate result = addWorkDays(start, 3, holidays, workWeekends);
        System.out.println("顺延后的日期: " + result);
    }
}
