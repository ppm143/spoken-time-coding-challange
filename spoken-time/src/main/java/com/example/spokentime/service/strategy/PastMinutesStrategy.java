package com.example.spokentime.service.strategy;

import com.example.spokentime.model.TimeInput;
import com.example.spokentime.util.NumberToWordsUtil;
import com.example.spokentime.util.TimeConstants;

public class PastMinutesStrategy implements TimeConversionStrategy {

    @Override
    public String convert(TimeInput timeInput) {
        int minute = timeInput.getMinute();
        int hour = timeInput.getHour();

        if (minute == 15) return TimeConstants.QUARTER_PAST + NumberToWordsUtil.toWord(hour % 12 == 0 ? 12 : hour % 12);
        if (minute == 30) return TimeConstants.HALF_PAST + NumberToWordsUtil.toWord(hour % 12 == 0 ? 12 : hour % 12);

        return NumberToWordsUtil.toWord(minute) + TimeConstants.PAST + NumberToWordsUtil.toWord(hour % 12 == 0 ? 12 : hour % 12);
    }
}
