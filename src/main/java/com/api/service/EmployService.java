package com.api.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.api.entity.Employ;
import com.api.in.EmployReprository;

@Service
public class EmployService {

	@Autowired
	private EmployReprository employReprository;
	
	public Employ saveEmploy(Employ e)
	{
		System.out.print( e);
		Employ save = employReprository.save( e);
		return save;
	}

	public Iterable<Employ> getemploy() {
 		
		
		Iterable<Employ> all = employReprository.findAll();
		
		return all;
	}

	public Employ getemploybyid(Integer id) {
 
		Optional<Employ> byId = employReprository.findById(id);
		Employ employ = byId.get();
		
		return employ;
		
	}

	public void deleteEmploybyid(Integer id) {
 
		employReprository.deleteById(id);
		
	}

 

	public Employ updateEmploy(Employ e, Integer id) {
 
		

		 e.setEmpId(id);
		 Employ save = employReprository.save(e);
				System.out.print( save);
				return save;
	}
 

	 
	
	
	
}
