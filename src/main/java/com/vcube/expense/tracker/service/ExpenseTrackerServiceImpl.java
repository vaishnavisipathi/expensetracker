package com.vcube.expense.tracker.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.expense.tracker.entity.Expensetracker;
import com.vcube.expense.tracker.repo.ExpenseTrackerRepo;

@Service

public class ExpenseTrackerServiceImpl implements ExpenseTrackerService {

	@Autowired
	ExpenseTrackerRepo expenseTrackerRepo;

	@Override
	public Expensetracker createExpense(Expensetracker expenseTracker) {
		return expenseTrackerRepo.save(expenseTracker);// insertion
	}

	@Override
	public Expensetracker getExpense(Long expenseId) {
		return expenseTrackerRepo.findById(expenseId).get();// read the expense based on ID
	}

	@Override
	public List<Expensetracker> getAllExpenses() {
		return expenseTrackerRepo.findAll();
		// reading all the rows
	}

	@Override
	public Expensetracker updateExpense(Expensetracker expensetracker, long expenseId) {

		Expensetracker dbExpenseTracker = getExpense(expenseId);

		dbExpenseTracker.setAmount(expensetracker.getAmount());
		dbExpenseTracker.setCategory(expensetracker.getCategory());
		dbExpenseTracker.setDescription(expensetracker.getDescription());
		dbExpenseTracker.setExpenseDate(expensetracker.getExpenseDate());
		dbExpenseTracker.setLocation(expensetracker.getLocation());
		dbExpenseTracker.setMerchantName(expensetracker.getMerchantName());
		dbExpenseTracker.setPaymentmethod(expensetracker.getPaymentmethod());
		dbExpenseTracker.setTitle(expensetracker.getTitle());

		return expenseTrackerRepo.save(dbExpenseTracker);

	}

	@Override
	public void deleteExpense(Long expenseId) {
		expenseTrackerRepo.deleteById(expenseId);
	}

}
