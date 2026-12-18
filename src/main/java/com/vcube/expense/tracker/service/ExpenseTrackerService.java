package com.vcube.expense.tracker.service;

import java.util.List;

import com.vcube.expense.tracker.entity.Expensetracker;


//interface tells what to do

public interface ExpenseTrackerService {
	
	//create  a Expense
	public abstract Expensetracker createExpense(Expensetracker expenseTracker);
	
	// read all the Expenses
	public abstract List<Expensetracker> getAllExpenses();
	
	//read the Expense by Id
	 public abstract Expensetracker getExpense(Long expenseId);
	
	//read the Expense by category
//	 public abstract List<Expensetracker> getExpense(String category)
	
	//update Expense
	 public abstract Expensetracker updateExpense(Expensetracker expensetracker,long expenseId);
	
	//delete Expense
	 public abstract void deleteExpense(Long expenseId);
	
	

}
