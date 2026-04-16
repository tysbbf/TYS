package com.dao;

import com.entity.WenwuxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.WenwuxinxiVO;
import com.entity.view.WenwuxinxiView;


/**
 * 文物信息
 * 
 * @author 
 * @email 
 * @date 2024-04-24 11:08:13
 */
public interface WenwuxinxiDao extends BaseMapper<WenwuxinxiEntity> {
	
	List<WenwuxinxiVO> selectListVO(@Param("ew") Wrapper<WenwuxinxiEntity> wrapper);
	
	WenwuxinxiVO selectVO(@Param("ew") Wrapper<WenwuxinxiEntity> wrapper);
	
	List<WenwuxinxiView> selectListView(@Param("ew") Wrapper<WenwuxinxiEntity> wrapper);

	List<WenwuxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<WenwuxinxiEntity> wrapper);

	
	WenwuxinxiView selectView(@Param("ew") Wrapper<WenwuxinxiEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<WenwuxinxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<WenwuxinxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<WenwuxinxiEntity> wrapper);



}
