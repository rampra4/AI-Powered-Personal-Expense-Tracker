package com.expense.tracker.ToolCalling;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.context.i18n.LocaleContextHolder;

import com.joestelmach.natty.Parser;

public class DateTimeTool {

    @Tool(description = "Get the current date and time of the user's timezone")
    public String getCurrentDate() {
        ZoneId zone = LocaleContextHolder.getTimeZone().toZoneId();
        LocalDateTime now = LocalDateTime.now(zone);
        return now.toString(); // Return ISO string
    }

    @Tool(description = "Convert natural language date (e.g., '15/11/2025', 'yesterday', 'next monday') to ISO format yyyy-MM-dd")
    public String parseDateToIso(String dateText) {
        // Try ISO (yyyy-MM-dd)
        try {
            return LocalDate.parse(dateText).toString();
        } catch (Exception ignored) {}

        // Try dd/MM/yyyy
        try {
            DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            return LocalDate.parse(dateText, f).toString();
        } catch (Exception ignored) {}

        // Try MM-dd-yyyy
        try {
            DateTimeFormatter f = DateTimeFormatter.ofPattern("MM-dd-yyyy");
            return LocalDate.parse(dateText, f).toString();
        } catch (Exception ignored) {}

        // Natural language using Natty
        try {
            Parser parser = new Parser();
            List<com.joestelmach.natty.DateGroup> groups = parser.parse(dateText);

            if (!groups.isEmpty()) {
                Date d = groups.get(0).getDates().get(0);

                LocalDate parsed = d.toInstant()
                        .atZone(ZoneId.systemDefault())
                        .toLocalDate();

                return parsed.toString();
            }

        } catch (Exception ignored) {}

        return "Invalid date format! Try: yyyy-MM-dd, dd/MM/yyyy, or natural language.";
    }
}
