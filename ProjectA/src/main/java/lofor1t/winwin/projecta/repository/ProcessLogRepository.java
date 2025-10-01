package lofor1t.winwin.projecta.repository;

import lofor1t.winwin.projecta.entity.ProcessLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProcessLogRepository extends JpaRepository<ProcessLogEntity, String> {}
