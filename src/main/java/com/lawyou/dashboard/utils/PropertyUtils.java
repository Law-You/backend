package com.lawyou.dashboard.utils;

import com.lawyou.dashboard.repository.ApplicationPropertiesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
@RequiredArgsConstructor
public class PropertyUtils {

    private final ApplicationPropertiesRepository applicationPropertiesRepository;
    private final JsonProcessor jsonProcessor;
    
}
