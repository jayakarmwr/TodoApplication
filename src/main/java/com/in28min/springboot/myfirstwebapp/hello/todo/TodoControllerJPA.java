package com.in28min.springboot.myfirstwebapp.hello.todo;

import java.time.LocalDate;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@SessionAttributes("name")
public class TodoControllerJPA {
	
	
	@Autowired
	private TodoRepository todoRepository;
	
	@RequestMapping("/list-todos")
	public String listalltodos(ModelMap model)
	{
		String username=getLoggedInUsername(model);
		
		List<Todo> todos=todoRepository.findByUsername(username);
		model.addAttribute("todos",todos);
		return "todo";
	}

	private String getLoggedInUsername(ModelMap model) {
		Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
		   return authentication.getName();
	}
	
	@RequestMapping(value="add-todo",method=RequestMethod.GET)
	public String shownewtodo(ModelMap model)
	{
		String name=getLoggedInUsername(model);
		Todo todo= new Todo(0,name,"",LocalDate.now().plusYears(1),false);
		//todoservice.addtodo(name,task);
		model.put("todo", todo);
		return "addtodo";
	}
	
	@RequestMapping(value="add-todo",method=RequestMethod.POST)
	public String addtodo(ModelMap model,@Valid Todo todo,BindingResult result)
	{
		if(result.hasErrors())
		{
			
			return "addtodo";
		}
			
		String name=getLoggedInUsername(model);
		todo.setUsername(name);
		todoRepository.save(todo);
		//todoservice.addtodo(name,todo.getDescription(),todo.getTargetDate(),todo.isDone());
		return "redirect:list-todos";
	}
	
	@RequestMapping("/delete-todo")
	public String deleteTodo(@RequestParam int id)
	{
		todoRepository.deleteById(id);
		return "redirect:list-todos";
	}
	
	@RequestMapping(value="update-todo",method=RequestMethod.GET)
	public String updatetodo(@RequestParam int id,ModelMap model)
	{
		Todo todo=todoRepository.findById(id).get();
		model.addAttribute("todo",todo);
		return "addtodo";
	}
	
	@RequestMapping(value="update-todo",method=RequestMethod.POST)
	public String updatetodo(ModelMap model,@Valid Todo todo,BindingResult result)
	{
		if(result.hasErrors())
		{
			
			return "addtodo";
		}
		String name=getLoggedInUsername(model);
		todo.setUsername(name);
		todoRepository.save(todo);
		
		return "redirect:list-todos";
	}
}
