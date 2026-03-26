package com.app.dao;

import java.util.List;
import java.util.Optional;

import org.apache.ibatis.session.SqlSession;

import com.app.mybatis.config.MyBatisConfig;
import com.app.vo.PostVO;
import com.app.vo.ProductVO;

public class PostDAO {
	public SqlSession sqlSession;
	
	public PostDAO() {
		sqlSession = MyBatisConfig.getSqlSessionFactory().openSession(true);
	}
	
	public List<PostVO> selectAll() {
		List<PostVO> posts = sqlSession.selectList("post.postAll");
		return posts;
	}
	
	public Optional<PostVO> selectOne(Long id) {
		PostVO post = sqlSession.selectOne("post.postOne", id);
		return Optional.ofNullable(post);
	}
	
	public void insert(PostVO postVO) {
		sqlSession.insert("post.insert", postVO);
	}
	
	public void update(PostVO postVO) {
		sqlSession.update("post.update", postVO);
	}
	
	public void delete(Long id) {
		sqlSession.delete("post.delete", id);
	}
}
