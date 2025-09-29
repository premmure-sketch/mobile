package com.Mobile.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Mobile.Entity.MobileEntity;
import com.Mobile.Repository.MobileRepsitory;

@Repository
public class MobileDao {
	@Autowired
	MobileRepsitory mr;
	public String postvalue(List<MobileEntity>a)
	{
		mr.saveAll(a);
		return "Saved Successfully";
		
	}
	
	public List<MobileEntity>getvalue1()
	{
		return mr.findAll();
		
	}
	
	public MobileEntity getId(Integer a)
	{
		return mr.findById(a).orElse(null);
	}
	
	public String updatevalue(MobileEntity m,Integer a)
	{
		MobileEntity x=mr.findById(a).get();
		x.setBrand(m.getBrand());
		x.setPrice(m.getPrice());
		x.setColor(m.getColor());
		x.setSize(m.getSize());
		mr.save(x);
		return "Update Successfully";
	}
	public String deletevalue(Integer a)
	{
		mr.deleteById(a);
		return "Delete Successfully";
	}
	
	public String patchvalue(MobileEntity m,Integer a)
	{
		MobileEntity x=mr.findById(a).get();
		x.setBrand(m.getBrand());
		mr.save(x);
		return "Change One Successfully";
	}
	
	public Integer getmax2()
	{
		return mr.getmax2();
	}
	public MobileEntity getmaxobj1()
	{
		return mr.getmaxobj1();
	}
	public List<MobileEntity> getbetween()
	{
		return mr.getbetween();
	}
	
	public MobileEntity getstarts()
	{
		return mr.getstarts();
	}
	public MobileEntity getBrandName(String s)
	{
		return mr.getBrandName(s);
	}
	
	public List<MobileEntity>getBrandName1(String a)
	{
		return mr.getBrandName1(a);
	}
	
	public List<String>getBrandName2()
	{
		return mr.getBrandName2();
	}
	
	public List<MobileEntity>getbetween1(Integer a,Integer b)
	{
		return mr.getbetween1(a,b);
	}
	
	public List<MobileEntity>getbrandname(String a)
		{
		return mr.getbrandname(a);
	}
	
	public List<MobileEntity>getcolor(String a)
	{
	return mr.getcolor(a);
}
}
