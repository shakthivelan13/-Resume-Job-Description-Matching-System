package com.example.resumeScore.service.matcher;

import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class CalculateExperienceYear {

    public double calculateExperienceYears(List<String> experienceLines) {

        Pattern pattern = Pattern.compile(
                "\\b(?:(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec)\\s*)?" +
                        "(\\d{4})\\s*(?:-|to|–)\\s*(?:(present|current)|(?:(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec)\\s*)?(\\d{4}))",
                Pattern.CASE_INSENSITIVE
        );

        int totalMonths = 0;

        for (String line : experienceLines) {
            Matcher matcher = pattern.matcher(line.toLowerCase());

            if (matcher.find()) {
                int startYear = Integer.parseInt(matcher.group(2));

                int endYear = (matcher.group(3) != null)
                        ? LocalDate.now().getYear()
                        : Integer.parseInt(matcher.group(5));

                if (endYear > startYear) {
                    totalMonths += (endYear - startYear) * 12;
                }
            }
        }

        return Math.round((totalMonths / 12.0) * 10.0) / 10.0;
    }
}
