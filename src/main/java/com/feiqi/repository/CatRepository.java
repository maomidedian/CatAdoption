package com.feiqi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.feiqi.entity.Cat;

@Repository
public interface CatRepository extends JpaRepository<Cat, Long> {
	// 可根据需要添加自定义查询方法，例如：
	Cat findByCatname(String catname);

	List<Cat> findByUsername(String username);

	@Query("SELECT c FROM Cat c WHERE c.catname LIKE %:keyword% OR c.place LIKE %:keyword% OR c.username LIKE %:keyword%")
	List<Cat> searchCats(@Param("keyword") String keyword);
}