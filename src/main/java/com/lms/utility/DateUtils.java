package com.lms.utility;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class DateUtils {
    public static long calculateLeaveDays(LocalDateTime from, LocalDateTime to) {
        if (from == null || to == null) return 0;

        // Nếu to trước from thì trả 0 (an toàn)
        if (to.isBefore(from)) return 0;

        LocalDate fromDate = from.toLocalDate();
        LocalDate toDate = to.toLocalDate();

        long days = ChronoUnit.DAYS.between(fromDate, toDate);

        // Nếu muốn, có thể tính ít nhất 1 ngày khi from/to cùng ngày và cần tính 1 ngày nghỉ:
        // if (days == 0) return 1;

        return days;
    }
}
