package com.example.spokentime;

import com.example.spokentime.factory.StrategyFactory;
import com.example.spokentime.model.TimeInput;
import com.example.spokentime.service.strategy.TimeConversionStrategy;

public class SpokenTimeApp {

    public static String convertToSpokenForm(int hour, int minute) {
        TimeInput timeInput = new TimeInput(hour, minute);
        TimeConversionStrategy strategy = StrategyFactory.getStrategy(timeInput);
        return strategy.convert(timeInput);
    }

    public static void main(String[] args) {
        System.out.println(convertToSpokenForm(7, 30)); // half past seven
        System.out.println(convertToSpokenForm(12, 0)); // noon
        System.out.println(convertToSpokenForm(23, 45)); // quarter to twelve
    }
}
