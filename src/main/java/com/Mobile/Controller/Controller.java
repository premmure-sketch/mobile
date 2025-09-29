package com.Mobile.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.GlobalExceptionHandler.ColorNotFoundException;
import com.GlobalExceptionHandler.NameNotFoundException;
import com.Mobile.Entity.MobileEntity;
import com.Mobile.Service.MobileService;

@RestController
@RequestMapping(value="/mob/api")
public class Controller {
	@Autowired
	MobileService ms;
	@PostMapping(value="/postAll")
	public String postvalue(@RequestBody List<MobileEntity>a)
	{
		return ms.postvalue(a);
	}

	@GetMapping(value="/getAll")
	public List<MobileEntity>getvalue1()
	{
		return ms.getvalue1();
	}
	
	@GetMapping(value="/getId/{a}")
	public MobileEntity getId(@PathVariable Integer a)
	{
		return ms.getId(a);
	}
	
	@PutMapping(value="/update/{a}")
	public String updatevalue(@RequestBody MobileEntity m,@PathVariable Integer a)
	{
		return ms.updatevalue(m,a);
	}
	
	@DeleteMapping(value="/delete/{a}")
	public String deletevalue(@PathVariable Integer a)
	{
		return ms.deletevalue(a);
	}
	
	@PatchMapping(value="/patch/{a}")
	public String patchvalue(@RequestBody MobileEntity m,@PathVariable Integer a)
	{
		return ms.patchvalue(m,a);
	}
	
	
	@GetMapping (value="/getmaxInteger")
	public Integer getmax()
	{
		return ms.getmax();
	}
	
//	@GetMapping (value="/getmaxobj")
//	public MobileEntity getmax1()
//	{
//		return ms.getmaxobj();
//	}
//	
//	@GetMapping (value="/getBrandsort")
//	public List<MobileEntity>sortBrand()
//	{
//		return ms.sortBrand();
//	}
	@GetMapping (value="/getcolor")
	public long countcolor()
	{
		return ms.countcolor();
	}
	
	@GetMapping (value="/getmax2")
	public Integer getmax2()
	{
		return ms.getmax2();
	}
	
	@GetMapping (value="/getmaxobj1")
	public MobileEntity getmaxobj1()
	{
		return ms.getmaxobj1();
	}
	
	@GetMapping (value="/getbetween")
	public List<MobileEntity> getbetween()
	{
		
		return ms.getbetween();
	}
	
	@GetMapping (value="/getstarts")
	public MobileEntity getstarts()
	{
		return ms.getstarts();
	}
	
	@GetMapping (value="/getName/{s}")
	public MobileEntity getBrandname(@PathVariable String s)
	{
		return ms.getBrandName(s);
	}
	
	@GetMapping(value="/getname/{a}")
	public List<MobileEntity>getBrandName1(@PathVariable String a)
	{
		return ms.getBrandName1(a);
	}
	
	@GetMapping(value="/getname1")
	public List<String>getBrandName2( )
	{
		return ms.getBrandName2();
	}
	
	@GetMapping(value="/getbetween1")
	public List<MobileEntity>getbetween1(@PathVariable Integer a,@PathVariable Integer b )
	{
		return ms.getbetween1(a,b);
	}
	
	@GetMapping(value="/getBrandname/{a}")
	public List<MobileEntity>getbrandname(@PathVariable String a) throws NameNotFoundException
	{
		return ms.getbrandname(a);
	}
	
	@GetMapping(value="/getColor/{a}")
	public List<MobileEntity>getcolor(@PathVariable String a) throws ColorNotFoundException
	{
		return ms.getcolor(a);
	}
}

