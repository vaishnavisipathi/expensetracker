package com.vcube.expense.tracker.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.expense.tracker.entity.Expensetracker;

@Repository
public interface ExpenseTrackerRepo extends JpaRepository<Expensetracker, Long>{

	public abstract List<Expensetracker> findBycategory(String categoty);

}
