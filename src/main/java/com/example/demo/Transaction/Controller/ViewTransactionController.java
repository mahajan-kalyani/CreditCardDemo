package com.example.demo.Transaction.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Transaction.ViewTransaction;
import com.example.demo.Transaction.Service.*;
import com.example.demo.Transaction.Repository.ViewTransactionRepository;

@RestController
public class ViewTransactionController {

	
	@Autowired
	private ViewTransactionRepository repo;
	
	/*@GetMapping("/get/{cid}")
	public List<ViewTransaction> get(@PathVariable long cid)
	{
		List<ViewTransaction> t=repo.getByCid(cid);
		if(t.isEmpty()) {
			return null;
		}
		return t;
		
		
		
	}*/
	@GetMapping("/get/{cid}")
	public ViewTransaction get(@PathVariable long cid)
	{
		
		return repo.findById(cid).get();
		
	}
	
}
