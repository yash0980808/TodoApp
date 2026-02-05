package com.in28minutes.springboot.myfirstwebapp.todo;

import java.time.LocalDate;

import jakarta.validation.constraints.Size;

public class Todo {
	
	/////
	///CONSTRUCTOR
	public Todo(int id, String username, String description, LocalDate completionDate, boolean done) {
		super();
		this.id = id;
		this.username = username;
		this.description = description;
		this.completionDate = completionDate;
		this.done = done;
	}
	
	///FIELDS
	private int id;
	private String username;
	@Size(min=10,message = "Enter alteast 10 characters")
	private String description;
	private LocalDate completionDate;
	private boolean done;
	
	
	////GETTERS AND SETTERS
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public LocalDate getCompletionDate() {
		return completionDate;
	}
	public void setCompletionDate(LocalDate completionDate) {
		this.completionDate = completionDate;
	}
	public boolean isDone() {
		return done;
	}
	public void setDone(boolean done) {
		this.done = done;
	}
	
	

}
