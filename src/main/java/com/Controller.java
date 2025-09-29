package com;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class Controller {
	@GetMapping(value = "/get")
	public String gethello() {
		return "Hello World"; 
	}
		
	  @GetMapping(value = "/getname/{a}")
	  public String getName(@PathVariable String a) {
	  return "Hello "+a;
	  }
	  
	  @GetMapping(value = "/getlogin")
	  public String getLogin(@RequestParam String Username,@RequestParam String Password) {
		  if(Username.equals("Onesoft") && Password.equals("Onesoft@9040")) {
			  return "Access Verified";
		  }
		  else {
			  return "Access Denied";
		  } 
	  } 
	  
	  @GetMapping(value ="/getmax")
		public int getLogin(@RequestParam int a,@RequestParam int b) {
			if(a>b)
			{
				return a;
			}
			else
			{
				return b; 
			}
		}
	  
	  @GetMapping(value ="/getmaxi/{a}/{b}")
		public int getMax(@PathVariable int c,@PathVariable int d) {
			if(c>d)
			{
				return c; 
			}
			else
			{
				return d;
			}
		}
	  
	  @GetMapping(value = "/getSingleObject")
		public UseEmployee getValue(@RequestBody UseEmployee a) {
			return a;
		}
	  
	  @GetMapping(value = "/getWholeObject")
		public List<UseEmployee> getValue(@RequestBody List<UseEmployee> a) {
			return a;
		}
	  
	  @GetMapping(value="/getMaxObject") 
	  public UseEmployee getMaxValue(@RequestBody List<UseEmployee> b) {

	  	return  b.stream().max(Comparator.comparing(UseEmployee::getSalary)).get();
	  	 
	  }   

	  @GetMapping(value="/getAbove25000")
	  public List<UseEmployee> getMaxValues(@RequestBody List<UseEmployee> c) {
	  	
	  	return c.stream().filter(x->x.getSalary()>25000).collect(Collectors.toList());
	  	
	  } 
	  
	  @GetMapping(value="/getAscSort")
	  public List<UseEmployee> getMaxValue1(@RequestBody List<UseEmployee> d) {
	  	
	  	return d.stream().sorted(Comparator.comparing(UseEmployee::getName)).collect(Collectors.toList());
	  	
	  }    
	  
	  @GetMapping(value ="/getList")
		public List<Integer> getList(@RequestParam List<Integer> f) {
			return f;
		}
		
		@GetMapping(value ="/getListadd")
		public int getListadd(@RequestParam List<Integer> e) {
			int sum = 0;
			for(Integer x: e)
			{
				sum = sum+x;
			}
		
			return sum;
		}

}
