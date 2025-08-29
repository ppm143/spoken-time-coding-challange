package com.example.spokentime.factory;

import com.example.spokentime.model.TimeInput;
import com.example.spokentime.service.strategy.*;

public class StrategyFactory {
    public static TimeConversionStrategy getStrategy(TimeInput timeInput) {
        if (timeInput.getMinute() == 0) {
            return new ExactHourStrategy();
        } else if (timeInput.getMinute() <= 30) {
            return new PastMinutesStrategy();
        } else {
            return new ToNextHourStrategy();
        }
    }
}
