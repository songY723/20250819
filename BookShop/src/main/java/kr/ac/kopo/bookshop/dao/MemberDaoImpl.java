package kr.ac.kopo.bookshop.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import kr.ac.kopo.bookshop.model.Member;

@Repository
public class MemberDaoImpl implements MemberDAO {
	@Autowired
	SqlSession sql;
	
	@Override
	public List<Member> list() {
		
		return sql.selectList("member.list");
	}

}
