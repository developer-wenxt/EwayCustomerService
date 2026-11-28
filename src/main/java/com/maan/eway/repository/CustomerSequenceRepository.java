package com.maan.eway.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.maan.eway.entity.CustomerSequence;
import com.maan.eway.entity.CustomerSequenceId;

public interface CustomerSequenceRepository extends JpaRepository<CustomerSequence, CustomerSequenceId> {

	@Query("SELECT MAX(c.sequenceNo) FROM CustomerSequence c WHERE c.companyid = :companyId")
	String findLatestSequenceByCompanyId(@Param("companyId") String companyId);

	@Query("SELECT MAX(c.sequenceNo) FROM CustomerSequence c")
	String findLatestSequence();

	@Modifying(flushAutomatically = true, clearAutomatically = true)
	@Transactional
	@Query("DELETE FROM CustomerSequence c WHERE c.companyid = :companyId")
	void deleteByCompanyId(@Param("companyId") String companyId);

}
