package com.nit.BeanLifeCycleCollectionTypeDIListAutowiring;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LibraryService 
{
	List<Library> data;

	public LibraryService()
	{
		
	}

	public List<Library> getData() 
	{
		return data;
	}

	public void setData(List<Library> data) 
	{
		this.data = data;
	}

	@Override
	public String toString() 
	{
		return "LibraryService [data=" + data + "]";
	}
	
	public Map<String, Integer> getNameAndCode()
	{
		Map<String, Integer> map = new HashMap<String, Integer>();
		for(Library element : data)
		{
			map.put(element.getLibraryName(), element.getLibraryCode());
		}
		return map;
	}
	
	public Library getDetails(int libraryCode)
	{
		for(Library element : data)
		{
			if(element.getLibraryCode() == libraryCode)
			{
				return element;
			}
		}
		return null;
	}
	
}
