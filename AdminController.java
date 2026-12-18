package com.agri.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.agri.dto.AdminDTO;
import com.agri.dto.ApplyDTO;
import com.agri.dto.SchemesDTO;
import com.agri.service.AdminService;
import com.agri.service.FarmerService;


@RestController
@RequestMapping("/admin")
public class AdminController {
	
	@Autowired
	AdminService service;
	
	@Autowired
	FarmerService farmerService;
	
	
	@PostMapping("/register")
	public ResponseEntity<?> createAccount(@RequestBody AdminDTO admin){
		return service.createAccount(admin);
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody AdminDTO admin){
		return service.login(admin);
	}
	
	@PostMapping("/add-scheme")
	public ResponseEntity<?> addScheme(@RequestBody SchemesDTO scheme){
		return service.addScheme(scheme);
	}
	
	@GetMapping("/applications")
	public ResponseEntity<?> applications(){
		return service.applications();
	}
	
	@PutMapping("/applications/update")
	public ResponseEntity<?> update(@RequestBody ApplyDTO dto){
		return service.update(dto);
	}
	
	@GetMapping("/applications/{farmerId}")
	public ResponseEntity<?> getById(@PathVariable String farmerId){
		return farmerService.getById(farmerId);
	}
	
	@GetMapping("/profile/{farmerId}")
	public ResponseEntity<?> profile(@PathVariable String farmerId ){
		return service.farmerProfile(farmerId);
	}
	
	
	@GetMapping("/farmers")
	public ResponseEntity<?> getFarmers(){
		return service.getFarmers();
	}
	
	@GetMapping("/all-schemes")
	public ResponseEntity<?> getAllSchemes(){
		return farmerService.getAllSchemes();
	}
	
	@DeleteMapping("/delete/scheme/{schemeId}")
	public ResponseEntity<?> deleteScheme(@PathVariable String schemeId){
		System.out.println("request for delete ....");
		return service.deleteScheme(schemeId);
	}
	
	@PutMapping("/update")
	public ResponseEntity<?> updateUser(@RequestBody AdminDTO one){
		System.out.println(one.getId());
		return service.update(one);
	}
	
	
}
