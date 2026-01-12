package com.school.sovandy.common.exception;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Component
public interface MessageSourceService {
    String getMessage(String key, Locale locale);
}
