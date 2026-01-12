package com.school.sovandy.common.exception;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.stereotype.Component;

import java.util.Locale;

@Component
@ConditionalOnMissingBean(MessageSourceService.class)
public class DefaultMessageSourceService implements MessageSourceService {
    @Override
    public String getMessage(String key, Locale locale) {
        return key; // fallback: return key as message
    }
}
