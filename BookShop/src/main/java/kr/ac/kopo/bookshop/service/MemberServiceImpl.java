package kr.ac.kopo.bookshop.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kr.ac.kopo.bookshop.dao.MemberDAO;
import kr.ac.kopo.bookshop.model.Member;

@Service
public class MemberServiceImpl implements MeberService {
	@Autowired
	MemberDAO dao;
	
	@Override
	public List<Member> list() {
		
		return dao.list();
	}

}
