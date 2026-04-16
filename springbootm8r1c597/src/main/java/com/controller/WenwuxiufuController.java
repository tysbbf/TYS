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

import com.entity.WenwuxiufuEntity;
import com.entity.view.WenwuxiufuView;

import com.service.WenwuxiufuService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 文物修复
 * 后端接口
 * @author 
 * @email 
 * @date 2024-04-24 11:08:13
 */
@RestController
@RequestMapping("/wenwuxiufu")
public class WenwuxiufuController {
    @Autowired
    private WenwuxiufuService wenwuxiufuService;




    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,WenwuxiufuEntity wenwuxiufu,
		HttpServletRequest request){
        EntityWrapper<WenwuxiufuEntity> ew = new EntityWrapper<WenwuxiufuEntity>();

		PageUtils page = wenwuxiufuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, wenwuxiufu), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,WenwuxiufuEntity wenwuxiufu, 
		HttpServletRequest request){
        EntityWrapper<WenwuxiufuEntity> ew = new EntityWrapper<WenwuxiufuEntity>();

		PageUtils page = wenwuxiufuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, wenwuxiufu), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( WenwuxiufuEntity wenwuxiufu){
       	EntityWrapper<WenwuxiufuEntity> ew = new EntityWrapper<WenwuxiufuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( wenwuxiufu, "wenwuxiufu")); 
        return R.ok().put("data", wenwuxiufuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(WenwuxiufuEntity wenwuxiufu){
        EntityWrapper< WenwuxiufuEntity> ew = new EntityWrapper< WenwuxiufuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( wenwuxiufu, "wenwuxiufu")); 
		WenwuxiufuView wenwuxiufuView =  wenwuxiufuService.selectView(ew);
		return R.ok("查询文物修复成功").put("data", wenwuxiufuView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        WenwuxiufuEntity wenwuxiufu = wenwuxiufuService.selectById(id);
        return R.ok().put("data", wenwuxiufu);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        WenwuxiufuEntity wenwuxiufu = wenwuxiufuService.selectById(id);
        return R.ok().put("data", wenwuxiufu);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody WenwuxiufuEntity wenwuxiufu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(wenwuxiufu);
        wenwuxiufuService.insert(wenwuxiufu);
        return R.ok();
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody WenwuxiufuEntity wenwuxiufu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(wenwuxiufu);
        wenwuxiufuService.insert(wenwuxiufu);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody WenwuxiufuEntity wenwuxiufu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(wenwuxiufu);
        wenwuxiufuService.updateById(wenwuxiufu);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        wenwuxiufuService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}
