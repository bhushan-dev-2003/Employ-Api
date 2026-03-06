package com.api.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.api.entity.Employ;
import com.api.service.EmployService;

@RestController
public class EmployController {

	@Autowired
	private EmployService employService;
	
	@PostMapping("/save")
	public String saveEmploy(@RequestBody  Employ e)
	{
		Employ save = employService.saveEmploy(e);
		
		
		if(save!=null)
		{
			return "save successfully !";
			
		}
		return "some problem";
   	}
	
	@GetMapping("/get")
	public Iterable<Employ> getemploy()
	{
		Iterable<Employ> getemploy = employService.getemploy();
		return getemploy;
	}
	
	@GetMapping("/get/{id}")
	public Employ getemploybyid(@PathVariable  Integer id)
	{
	 Employ e= employService.getemploybyid(id);
		return e ;
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteEmploybyid(@PathVariable Integer id)
	{
		employService.deleteEmploybyid(id);
		
		return "delete record succesfully";
		
	}
	
	@PutMapping("/update/{id}")
	public Employ update(@RequestBody Employ e,@PathVariable Integer id)
	{
 		
		
	Employ updateEmploy = employService.updateEmploy(e,id);
	
		
		return  updateEmploy ;
		
	}
	
	
}
