package com.jfr.projects.serviceNowClone.repository;

import com.jfr.projects.serviceNowClone.entity.tasks.IncidentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IncidentRepository extends JpaRepository<IncidentEntity, Long> {


}
