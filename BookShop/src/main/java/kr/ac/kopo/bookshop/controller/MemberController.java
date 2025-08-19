package kr.ac.kopo.bookshop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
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
}
