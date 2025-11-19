package com.portalvotos.repository;

import com.portalvotos.model.ExportHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExportHistoryRepository extends JpaRepository<ExportHistory, Long> {
}
