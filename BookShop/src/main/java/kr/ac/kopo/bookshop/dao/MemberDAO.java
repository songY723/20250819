package kr.ac.kopo.bookshop.dao;

import java.util.List;

import kr.ac.kopo.bookshop.model.Member;

public interface MemberDAO {

	List<Member> list();

	void add(Member item);

	void update(Member item);

	void delete(String id);

}
