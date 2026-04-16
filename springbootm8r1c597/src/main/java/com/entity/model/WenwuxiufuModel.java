package com.entity.model;

import com.entity.WenwuxiufuEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 文物修复
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2024-04-24 11:08:13
 */
public class WenwuxiufuModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 文物名称
	 */
	
	private String wenwumingcheng;
		
	/**
	 * 文物分类
	 */
	
	private String wenwufenlei;
		
	/**
	 * 朝代
	 */
	
	private String chaodai;
		
	/**
	 * 修复时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date xiufushijian;
		
	/**
	 * 修复情况
	 */
	
	private String xiufuqingkuang;
				
	
	/**
	 * 设置：文物名称
	 */
	 
	public void setWenwumingcheng(String wenwumingcheng) {
		this.wenwumingcheng = wenwumingcheng;
	}
	
	/**
	 * 获取：文物名称
	 */
	public String getWenwumingcheng() {
		return wenwumingcheng;
	}
				
	
	/**
	 * 设置：文物分类
	 */
	 
	public void setWenwufenlei(String wenwufenlei) {
		this.wenwufenlei = wenwufenlei;
	}
	
	/**
	 * 获取：文物分类
	 */
	public String getWenwufenlei() {
		return wenwufenlei;
	}
				
	
	/**
	 * 设置：朝代
	 */
	 
	public void setChaodai(String chaodai) {
		this.chaodai = chaodai;
	}
	
	/**
	 * 获取：朝代
	 */
	public String getChaodai() {
		return chaodai;
	}
				
	
	/**
	 * 设置：修复时间
	 */
	 
	public void setXiufushijian(Date xiufushijian) {
		this.xiufushijian = xiufushijian;
	}
	
	/**
	 * 获取：修复时间
	 */
	public Date getXiufushijian() {
		return xiufushijian;
	}
				
	
	/**
	 * 设置：修复情况
	 */
	 
	public void setXiufuqingkuang(String xiufuqingkuang) {
		this.xiufuqingkuang = xiufuqingkuang;
	}
	
	/**
	 * 获取：修复情况
	 */
	public String getXiufuqingkuang() {
		return xiufuqingkuang;
	}
			
}
