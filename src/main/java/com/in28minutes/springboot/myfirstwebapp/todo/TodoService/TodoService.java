package com.in28minutes.springboot.myfirstwebapp.todo.TodoService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import org.springframework.jmx.export.assembler.AutodetectCapableMBeanInfoAssembler;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.in28minutes.springboot.myfirstwebapp.todo.Todo;

import jakarta.validation.Valid;

@Service
public class TodoService {
	
	private static int count =1;
	private static List<Todo> todos =  new ArrayList<>();
	static {
		todos.add(new Todo(count++,"in28minutes","Get AWS Certified",LocalDate.now().plusYears(1),false));
		todos.add(new Todo(count++,"in28minutes","Learn Devops",LocalDate.now().plusYears(2),false));
		todos.add(new Todo(count++,"in28minutes","Learn Full stack developer",LocalDate.now().plusYears(3),false));
		
	}
	
	public List<Todo> findByUsername(String username){
		return todos;
	}
	
	public void AddnewTodo(String username,String description,LocalDate targetDate,boolean done) {
		Todo todo = new Todo(count++,username, description, targetDate, done);
		todos.add(todo);
	}
	public void deleteById(int id) {
		Predicate<? super Todo> predicate = todo-> todo.getId()==id;
		todos.removeIf(predicate);
	}

	public Todo findById(int id) {
		Predicate<? super Todo> predicate = todo-> todo.getId()==id;
		Todo todo = todos.stream().filter(predicate).findFirst()
				.orElseThrow(() -> new RuntimeException("Todo not found: " + id));;
		return todo;
		
	}

	public void updatetodo(Todo todo) {
	    Todo existingTodo = findById(todo.getId());

	    existingTodo.setDescription(todo.getDescription());
	    existingTodo.setCompletionDate(todo.getCompletionDate());
	    existingTodo.setDone(todo.isDone());
	}


}
