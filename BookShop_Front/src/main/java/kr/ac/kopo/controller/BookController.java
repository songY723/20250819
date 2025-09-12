package kr.ac.kopo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import kr.ac.kopo.bookshop.model.Member;

@Controller
@RequestMapping("/book")
public class BookController {
	private final String path="book/";
	private final String url="http://localhost:9090";
			
	@GetMapping("/list")
	String list(Model model) throws JsonMappingException, JsonProcessingException {
		RestTemplate rest = new RestTemplate();
		
		ResponseEntity<String> result = rest.getForEntity(url, String.class);
		
		System.out.println(result.getBody());
		
		ObjectMapper mapper = new ObjectMapper();
		
		List<Member> list = mapper.readValue(result.getBody(),new TypeReference<List<Member>>() {});
		
		for(Member item: list)
			 System.out.println(item.getName());
		model.addAttribute("list", list);
		return path+ "list";
	}
}
