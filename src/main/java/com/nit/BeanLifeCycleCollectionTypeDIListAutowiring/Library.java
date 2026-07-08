package com.nit.BeanLifeCycleCollectionTypeDIListAutowiring;

import java.util.List;

public class Library 
{
	private int libraryCode;
	private String libraryName;
	private String libraryInChargePerson;
	private long contactNumber;	
	private List<String> genres;
	
	private static int uniqueCode = 1;

	public Library() 
	{
		System.out.println("The Object has been created.....!");
	}

	public Library(String libraryName) 
	{
		super();
		this.libraryName = libraryName;
	}
	
	public void init()
	{
		System.out.println("Post Construction logic has done....!");
		this.libraryCode = uniqueCode++;
	}
	public void destroy() {
		System.out.println("destoy");
	}
	
	public int getLibraryCode()
	{
		return libraryCode;
	}

	public void setLibraryCode(int libraryCode)
	{
		System.out.println("Setter Injection done for Library Class");
		this.libraryCode = libraryCode;
	}

	public String getLibraryName()
	{
		return libraryName;
	}

	public void setLibraryName(String libraryName)
	{
		System.out.println("Setter Injection done for Library Class");
		this.libraryName = libraryName;
	}

	public String getLibraryInChargePerson() 
	{
		return libraryInChargePerson;
	}

	public void setLibraryInChargePerson(String libraryInChargePerson) 
	{
		System.out.println("Setter Injection done for Library Class");
		this.libraryInChargePerson = libraryInChargePerson;
	}

	public long getContactNumber()
	{
		return contactNumber;
	}

	public void setContactNumber(long contactNumber) 
	{
		System.out.println("Setter Injection done for Library Class");
		this.contactNumber = contactNumber;
	}

	public List<String> getGenres()
	{
		return genres;
	}

	public void setGenres(List<String> genres)
	{
		System.out.println("Setter Injection done for Library Class");
		this.genres = genres;
	}

	@Override
	public String toString()
	{
		return "Library [libraryCode=" + libraryCode + ", libraryName=" + libraryName + ", libraryInChargePerson="
				+ libraryInChargePerson + ", contactNumber=" + contactNumber + ", genres=" + genres + "]";
	}		
}
