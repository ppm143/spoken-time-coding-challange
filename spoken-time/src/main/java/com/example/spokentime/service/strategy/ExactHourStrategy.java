package com.example.spokentime.service.strategy;

import com.example.spokentime.model.TimeInput;
import com.example.spokentime.util.NumberToWordsUtil;
import com.example.spokentime.util.TimeConstants;

public class ExactHourStrategy implements TimeConversionStrategy {

    @Override
    public String convert(TimeInput timeInput) {
        int hour = timeInput.getHour();

        if (hour == 0 && timeInput.getMinute() == 0) return TimeConstants.MIDNIGHT;
        if (hour == 12 && timeInput.getMinute() == 0) return TimeConstants.NOON;

        return NumberToWordsUtil.toWord((hour % 12 == 0) ? 12 : hour % 12) + TimeConstants.OCLOCK;
    }
}
