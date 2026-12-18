package com.vcube.expense.tracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.expense.tracker.entity.Expensetracker;
import com.vcube.expense.tracker.service.ExpenseTrackerService;


//Creating Mapping
//http://localhost:9999/expenses/getExpenses
@RestController
@RequestMapping("/expenses")
public class ExpenseController {
	@Autowired
	ExpenseTrackerService expenseTrackerService;
	
	@PutMapping("/update/{expenseId}")
	Expensetracker updateExpense(@PathVariable Long expenseId,@RequestBody Expensetracker expenseTracker){
		return expenseTrackerService.updateExpense(expenseTracker,expenseId);
	}
	
	@DeleteMapping("/del/{expenseId}")
	String deleteExpense(@PathVariable Long expenseId) {
		expenseTrackerService.deleteExpense(expenseId);
		return "Expense with ID"+ expenseId + "Delete successfully";
	}
	
	@GetMapping("/getexpenses")
	List<Expensetracker> getAllExpensess(){
		System.err.println("controller entered");
		return expenseTrackerService.getAllExpenses();
	}
	
	
	
	
	@GetMapping("/getexpense/{expenseId}")
	Expensetracker getExpense(@PathVariable Long expenseId) {
		return expenseTrackerService.getExpense(expenseId);
	}
	
	@GetMapping("/hello")
	String hello123() {
		return "Spring Boot is more simple than core java:";
	}
	
	@PostMapping("/create")
	 public Expensetracker createExpense(@RequestBody Expensetracker expenseTracker) { 
		 
		 return expenseTrackerService.createExpense (expenseTracker);
			

	 }
	 }