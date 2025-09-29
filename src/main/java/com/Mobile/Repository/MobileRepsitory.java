package com.Mobile.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Mobile.Entity.MobileEntity;

public interface MobileRepsitory extends JpaRepository<MobileEntity,Integer> {
	
@Query(value="SELECT max(price)FROM mobiletable",nativeQuery=true)
	public Integer getmax2();

@Query (value="SELECT*FROM mobiletable WHERE price=(SELECT max(price)FROM mobiletable)",nativeQuery=true)
	public MobileEntity getmaxobj1();

@Query (value="SELECT *FROM mobiletable WHERE price BETWEEN 20000 and 60000",nativeQuery=true)
	public List<MobileEntity> getbetween();

@Query (value="SELECT*FROM mobiletable WHERE brand LIKE 'v%'",nativeQuery=true)
	public MobileEntity getstarts();

@Query(value="SELECT*FROM mobiletable WHERE brand=?1",nativeQuery=true)
	public MobileEntity getBrandName(String s);

@Query(value="SELECT e FROM MobileEntity e WHERE e.brand=?1")
	public List<MobileEntity>getBrandName1(String a);

@Query(value="SELECT e.brand FROM MobileEntity e")
public List<String>getBrandName2();

@Query(value="SELECT e FROM MobileEntity e Where e.price BETWEEN ?1 and ?2")
public List<MobileEntity>getbetween1(Integer a,Integer b);

@Query(value="Select*from mobiletable where brand=?1",nativeQuery=true)
	public List<MobileEntity>getbrandname(String a);

@Query(value="Select*from mobiletable where color=?1",nativeQuery=true)
public List<MobileEntity>getcolor(String a);
}
