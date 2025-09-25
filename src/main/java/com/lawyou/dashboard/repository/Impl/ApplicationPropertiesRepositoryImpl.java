package com.lawyou.dashboard.repository.Impl;

import com.lawyou.dashboard.exception.ResponseException;
import com.lawyou.dashboard.model.dao.ApplicationPropertiesDao;
import com.lawyou.dashboard.repository.ApplicationPropertiesRepository;
import jakarta.persistence.*;
import jakarta.persistence.criteria.*;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class ApplicationPropertiesRepositoryImpl implements ApplicationPropertiesRepository {

    @PersistenceContext
    EntityManager entityManager;

    @Override
    public ApplicationPropertiesDao getPropertiesByNameAndServiceAndPlatform(String propertyName, String service, String platform) {
        try {
            CriteriaBuilder cb = entityManager.getCriteriaBuilder();
            CriteriaQuery<ApplicationPropertiesDao> query = cb.createQuery(ApplicationPropertiesDao.class);
            Root<ApplicationPropertiesDao> root = query.from(ApplicationPropertiesDao.class);

            List<Predicate> predicates = new ArrayList<>();
            predicates.add(cb.equal(root.get("propertyName"), propertyName));
            predicates.add(cb.equal(root.get("service"), service));
            predicates.add(cb.equal(root.get("platform"), platform));

            query.select(root).where(predicates.toArray(new Predicate[0]));

            return entityManager.createQuery(query).getSingleResult();
        } catch (NoResultException e) {
            return null;
        } catch (Exception e) {
            throw new ResponseException("Error getting properties by name and service and platform");
        }
    }
}
