package com.example.spokentime.service.strategy;

import com.example.spokentime.model.TimeInput;

public interface TimeConversionStrategy {
    String convert(TimeInput timeInput);
}
