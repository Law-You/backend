package com.lawyou.dashboard.repository;

import com.lawyou.dashboard.model.dao.ApplicationPropertiesDao;

public interface ApplicationPropertiesRepository {
    ApplicationPropertiesDao getPropertiesByNameAndServiceAndPlatform(String propertyName, String service, String platform);

}
