package kr.ac.kopo.bookshop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import kr.ac.kopo.bookshop.model.Member;
import kr.ac.kopo.bookshop.service.MeberService;

@RestController
public class MemberController {
 @Autowired
 MeberService service;
 
 @GetMapping
 List<Member> list(){
	 return service.list();
 }
 
 @PostMapping
 Member add(@RequestBody Member item) {
	 service.add(item);
	 
	 return item;
 }
 @PutMapping
 Member update(@RequestBody Member item) {
	 service.update(item);
	 
	 return item;
 }
 @DeleteMapping("/{id}")
 void delete(@PathVariable String id) {
	 service.delete(id);
 }
	 
 }
