package com.feiqi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.feiqi.entity.Master;

@Repository
public interface MasterRepository extends JpaRepository<Master, Long> {
	Master findByUsername(String username);
}
