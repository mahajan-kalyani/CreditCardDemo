package com.example.demo.Transaction.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Transaction.*;
public interface ViewTransactionRepository extends JpaRepository<ViewTransaction,Long> {
	
	List<ViewTransaction>findByCid(long cid);
	
}
