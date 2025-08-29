package com.example.spokentime.service.strategy;

import com.example.spokentime.model.TimeInput;
import com.example.spokentime.util.NumberToWordsUtil;
import com.example.spokentime.util.TimeConstants;

public class ToNextHourStrategy implements TimeConversionStrategy {

    @Override
    public String convert(TimeInput timeInput) {
        int minute = timeInput.getMinute();
        int hour = (timeInput.getHour() + 1) % 24;
        int remainingMinutes = 60 - minute;

        if (remainingMinutes == 15) return TimeConstants.QUARTER_TO + NumberToWordsUtil.toWord(hour % 12 == 0 ? 12 : hour % 12);

        return NumberToWordsUtil.toWord(remainingMinutes) + TimeConstants.TO + NumberToWordsUtil.toWord(hour % 12 == 0 ? 12 : hour % 12);
    }
}
