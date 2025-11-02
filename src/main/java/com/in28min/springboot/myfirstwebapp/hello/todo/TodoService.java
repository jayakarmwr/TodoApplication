package com.in28min.springboot.myfirstwebapp.hello.todo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import org.springframework.stereotype.Service;

import jakarta.validation.Valid;


@Service
public class TodoService {

	
	private static List<Todo> todos= new ArrayList<>();
	public static int todocount=0;
	static 
	{
		todos.add(new Todo(++todocount,"florence","learn aws",LocalDate.now().plusYears(1),false));
		todos.add(new Todo(++todocount,"java","learn java",LocalDate.now().plusYears(1),false));
		todos.add(new Todo(++todocount,"c++","learn c++",LocalDate.now().plusYears(1),false));
	}
	
	public List<Todo> findbyusename(String name)
	{
		Predicate<? super Todo> predicate= todo-> todo.getUsername().equalsIgnoreCase(name);
		return todos.stream().filter(predicate).toList();
	}
	public void addtodo(String name,String task,LocalDate date,boolean done)
	{
		todos.add(new Todo(++todocount,name,task,date,done));
	}
	public void deletetodo(int id)
	{
		todos.remove(id-1);
	}
	public Todo findbyid(int id) {
	    return todos.stream()
	                .filter(todo -> todo.getId() == id)   // match by id
	                .findFirst()                          // take the first match
	                .orElse(null);                        // return null if not found
	}

	public void updatetodo(@Valid Todo todo) {
		// TODO Auto-generated method stub
		deletebyid(todo.getId());
		todos.add(todo);
		
		
	}
	public void deletebyid(int id) {
	    todos.removeIf(todo -> todo.getId() == id);
	}

	
	
}
