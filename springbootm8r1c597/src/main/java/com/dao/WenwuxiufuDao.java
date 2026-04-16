package com.dao;

import com.entity.WenwuxiufuEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.WenwuxiufuVO;
import com.entity.view.WenwuxiufuView;


/**
 * 文物修复
 * 
 * @author 
 * @email 
 * @date 2024-04-24 11:08:13
 */
public interface WenwuxiufuDao extends BaseMapper<WenwuxiufuEntity> {
	
	List<WenwuxiufuVO> selectListVO(@Param("ew") Wrapper<WenwuxiufuEntity> wrapper);
	
	WenwuxiufuVO selectVO(@Param("ew") Wrapper<WenwuxiufuEntity> wrapper);
	
	List<WenwuxiufuView> selectListView(@Param("ew") Wrapper<WenwuxiufuEntity> wrapper);

	List<WenwuxiufuView> selectListView(Pagination page,@Param("ew") Wrapper<WenwuxiufuEntity> wrapper);

	
	WenwuxiufuView selectView(@Param("ew") Wrapper<WenwuxiufuEntity> wrapper);
	

}
