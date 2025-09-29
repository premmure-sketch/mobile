package com.Mobile.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.GlobalExceptionHandler.ColorNotFoundException;
import com.GlobalExceptionHandler.NameNotFoundException;
import com.Mobile.Dao.MobileDao;
import com.Mobile.Entity.MobileEntity;

@Service
public class MobileService {
	@Autowired
	MobileDao md;
	public String postvalue(List<MobileEntity>a)
	{
			md.postvalue(a);
			return"Saved Succesfully";
	}
	
	public List<MobileEntity>getvalue1()
	{
		
			return md.getvalue1();
	}
	

	public MobileEntity getId(Integer a)
	{
		return md.getId(a);
	}
	
	public String updatevalue(MobileEntity m,Integer a)
{
	return md.updatevalue(m,a);
}
	
	public String deletevalue(Integer a)
	{
		return md.deletevalue(a);
	}
	
	
	public String patchvalue(MobileEntity m,Integer a)
{
	return md.patchvalue(m,a);
}
	
	public Integer getmax()
	{
		List<MobileEntity>x=md.getvalue1();
		return x.stream().map(y->y.getPrice()).max(Comparable::compareTo).get();
	}
	
	public long countcolor()
	{
		List<MobileEntity>x=md.getvalue1();
		return x.stream().map(y->y.getColor()).count();
	}
	public Integer getmax2()
	{
		return md.getmax2();
	}
	
	public MobileEntity getmaxobj1()
	{
		return md.getmaxobj1();
	}
	
	public List<MobileEntity> getbetween()
	{
		return md.getbetween();
	}
	public MobileEntity getstarts()
	{
		return md.getstarts();
	}
	
	public MobileEntity getBrandName(String s)
	{
		return md.getBrandName(s);
	}
	
	public List<MobileEntity>getBrandName1(String a)
	{
		return md.getBrandName1(a);
	}
	
	public List<String> getBrandName2()
	{
		return md.getBrandName2();
	}
	
	public List<MobileEntity> getbetween1(Integer a,Integer b)
	{
		return md.getbetween1(a,b);
	}
	
	public List<MobileEntity>getbrandname(String a)throws NameNotFoundException
	{
		List<MobileEntity>result=md.getBrandName1(a);
		if(result.isEmpty())
		{
			throw new NameNotFoundException("Not Found");
		}
		else {
			return md.getBrandName1(a);
		}
	}
	
	public List<MobileEntity>getcolor(String a)throws ColorNotFoundException
	{
		List<MobileEntity>result=md.getcolor(a);
		if(result.isEmpty())
		{
			throw new ColorNotFoundException("Color Not Found");
		}
		else {
			return md.getcolor(a);
		}
	}
}
