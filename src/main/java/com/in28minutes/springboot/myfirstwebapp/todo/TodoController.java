package com.in28minutes.springboot.myfirstwebapp.todo;

import java.time.LocalDate;
import java.util.Map;

import org.springframework.jmx.export.assembler.AutodetectCapableMBeanInfoAssembler;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.in28minutes.springboot.myfirstwebapp.todo.TodoService.TodoService;

import jakarta.validation.Valid;

@Controller
public class TodoController {
	private TodoService todoService;
	public TodoController(TodoService todosercService) {
		super();
		this.todoService = todosercService;
	}



//	
	@RequestMapping("listoftodos")
	public String listalltodos(ModelMap model) {
		model.addAttribute("todos",todoService.findByUsername("in28minutes"));
		return "listoftodos";
		
	}
	
//	@GetMapping("/listoftodos")
//	public String listOfTodos() {
//	    return "listoftodoshtml";
//	}
	@RequestMapping(value ="add-todo" ,method = RequestMethod.GET)
	public String Addnewtodo(String description,LocalDate date, ModelMap model) {
	   String username= (String) model.get("name");
		Todo todo = new Todo(4,"", username,LocalDate.now().plusYears(1),false);
		model.addAttribute("todo", todo);
		todoService.AddnewTodo(username,description,date,false);
		
		////
		return "todos";
		
	}
	
//	///
//	@RequestMapping(value ="add-todo" ,method = RequestMethod.POST)
//	public String Addnewtodopage(@Valid @ModelAttribute("todo") Todo todo,ModelMap model) {
////		if(result.hasErrors()) {
////			return "todos";
////		}
//		 String username= (String) model.get("name");
//		 todoService.AddnewTodo(todo.getUsername(),todo.getDescription(),todo.getCompletionDate(),todo.isDone());
//		
//		return "redirect:listoftodos";
//		
//	}
	@RequestMapping("delete-todo")
	public String Deletetodo(@RequestParam int id) {
		todoService.deleteById(id);
		return "redirect:listoftodos";
		
	}
	@RequestMapping(value="update-todo",method = RequestMethod.GET)
	public String updatetodo(@RequestParam int id,ModelMap model) {
		Todo todo = todoService.findById(id);
		model.addAttribute("todo", todo);
		return "todos";
		
	}
//	@RequestMapping(value ="update-todo" ,method = RequestMethod.POST)
//	public String updatenewtodo(ModelMap model, @Valid @ModelAttribute("todo") Todo todo) {
////		if(result.hasErrors()) {
////			return "todos";
////		}
//		 String username= (String) model.get("name");
//		 todoService.updatetodo(todo);
//		
//		return "redirect:listoftodos";
//		
//	}
	@RequestMapping(value="save-todo", method=RequestMethod.POST)
	public String saveTodo(@ModelAttribute("todo") Todo todo, ModelMap model) {

	    if(todo.getId() == 0) {
	        todoService.AddnewTodo(todo.getUsername(), todo.getDescription(), todo.getCompletionDate(), false);
	    } else {
	        todoService.updatetodo(todo);
	    }

	    return "redirect:listoftodos";
	}

}
