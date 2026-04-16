package com.dao;

import com.entity.ChaodaiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ChaodaiVO;
import com.entity.view.ChaodaiView;


/**
 * 朝代
 * 
 * @author 
 * @email 
 * @date 2024-04-24 11:08:12
 */
public interface ChaodaiDao extends BaseMapper<ChaodaiEntity> {
	
	List<ChaodaiVO> selectListVO(@Param("ew") Wrapper<ChaodaiEntity> wrapper);
	
	ChaodaiVO selectVO(@Param("ew") Wrapper<ChaodaiEntity> wrapper);
	
	List<ChaodaiView> selectListView(@Param("ew") Wrapper<ChaodaiEntity> wrapper);

	List<ChaodaiView> selectListView(Pagination page,@Param("ew") Wrapper<ChaodaiEntity> wrapper);

	
	ChaodaiView selectView(@Param("ew") Wrapper<ChaodaiEntity> wrapper);
	

}
