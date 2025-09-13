package com.example.demo.Transaction.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.Transaction.ViewTransaction;
import com.example.demo.Transaction.Repository.ViewTransactionRepository;

@Service
public class ViewTransactionService {
	@Autowired 
	private ViewTransactionRepository repo;
	
	public List<ViewTransaction> getByCid(long cid)
	{
		return repo.findByCid(cid);
		
	}
	

}
