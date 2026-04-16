package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

import com.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.ChaodaiEntity;
import com.entity.view.ChaodaiView;

import com.service.ChaodaiService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 朝代
 * 后端接口
 * @author 
 * @email 
 * @date 2024-04-24 11:08:12
 */
@RestController
@RequestMapping("/chaodai")
public class ChaodaiController {
    @Autowired
    private ChaodaiService chaodaiService;




    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ChaodaiEntity chaodai,
		HttpServletRequest request){
        EntityWrapper<ChaodaiEntity> ew = new EntityWrapper<ChaodaiEntity>();

		PageUtils page = chaodaiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chaodai), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ChaodaiEntity chaodai, 
		HttpServletRequest request){
        EntityWrapper<ChaodaiEntity> ew = new EntityWrapper<ChaodaiEntity>();

		PageUtils page = chaodaiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chaodai), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ChaodaiEntity chaodai){
       	EntityWrapper<ChaodaiEntity> ew = new EntityWrapper<ChaodaiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( chaodai, "chaodai")); 
        return R.ok().put("data", chaodaiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ChaodaiEntity chaodai){
        EntityWrapper< ChaodaiEntity> ew = new EntityWrapper< ChaodaiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( chaodai, "chaodai")); 
		ChaodaiView chaodaiView =  chaodaiService.selectView(ew);
		return R.ok("查询朝代成功").put("data", chaodaiView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ChaodaiEntity chaodai = chaodaiService.selectById(id);
        return R.ok().put("data", chaodai);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ChaodaiEntity chaodai = chaodaiService.selectById(id);
        return R.ok().put("data", chaodai);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ChaodaiEntity chaodai, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(chaodai);
        chaodaiService.insert(chaodai);
        return R.ok();
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ChaodaiEntity chaodai, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(chaodai);
        chaodaiService.insert(chaodai);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ChaodaiEntity chaodai, HttpServletRequest request){
        //ValidatorUtils.validateEntity(chaodai);
        chaodaiService.updateById(chaodai);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        chaodaiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}
