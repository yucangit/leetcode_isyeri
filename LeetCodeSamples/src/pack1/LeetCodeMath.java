package pack1;

import java.util.Map;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import java.util.HashSet;
import java.util.List;

public class LeetCodeMath {

	public static String convertToBase(int num, int base) 
	{
		StringBuilder sb = new StringBuilder();
		
		while(num>=base) 
		{
			sb.insert(0, num%base);
			num/=base;
		}
		
		sb.insert(0, num);
		
		return sb.toString();
	}
	
	public static boolean isStrictlyPalindromic(int n) 
    {
		/*
		  Tarih         : 14.12.2026
		  Durum         : Çözüldü. 
		  Problem Adi   : 2396. Strictly Palindromic Number
		  Problem Link  : https://leetcode.com/problems/strictly-palindromic-number/ 
		  Algoritma     : 
		  Diger         : 
		*/	
		
        int base =2;
        boolean result = true;
        
        while(base <= n-2  && result) 
        {
        	String str= convertToBase(n, base);
        	String rev = new StringBuilder(str).reverse().toString();
        	if(!str.equals(rev)) 
        	{
        		result = false;
        	}
        	base++;
        }
        
        return result;
    }
	    
	public int arithmeticTriplets(int[] nums, int diff) 
	{
		/*
		  Tarih         : 15.12.2026
		  Durum         : Çözüldü.  
		  Problem Adi   : 2367. Number of Arithmetic Triplets
		  Problem Link  : https://leetcode.com/problems/number-of-arithmetic-triplets/description/ 
		  Algoritma     : 
		  Diger         : Güzel bir problemdi.
		*/		
		
		Set<Integer> set = new HashSet<>();
		
		for(int num:nums)
			set.add(num);
		
		int count =0;
		
		for(int num:nums) 
		{
			if(set.contains(num+diff) && set.contains(num+2*diff))
				count++;
		}
		
		return count;
    }
	
	public static List<List<Integer>> threeSum(int[] nums) 
    {
    	int size = nums.length;
    	
    	List<List<Integer>> result = new ArrayList<>();
    	
    	Map<Integer,Integer> mapNums = new HashMap<>();
    	Set<String> setTriplets = new HashSet<>();
    	
    	for(int i=0; i<size; i++)
    		mapNums.put(nums[i], i);    	
    	
    	for(int i=0; i<size; i++) 
    	{
    		int a= nums[i];
    		
    		for(int j = i+1; j<size; j++) 
    		{
    			int b = nums[j];
    			int c = 0-a-b;
    			    			

				ArrayList<Integer> triplet = new ArrayList<>(List.of(a, b, c));
				Collections.sort( triplet );
    			
				String tripletStr = triplet.toString();
				
				int index = mapNums.getOrDefault(c,-1);
				
    			if(index>j && !setTriplets.contains(tripletStr)) 
    			{
    				System.out.println("i=" + i + ",   j=" + j + ",  k="+index);
    				result.add(triplet);
    				setTriplets.add(tripletStr);
    			}
    		}
    	}
    	
    	return result;
    }
	
	public static void testCases() {}
	 
	public static void main(String[] args) {
		
		
		System.out.println("taban(2) : " + convertToBase(8, 2));
		System.out.println("taban(3) : " + convertToBase(9, 3));
		
		int [][] nums = {{-1,0,1,2,-1,-4}};
		int index = 0;
		List<List<Integer>> result = threeSum(nums[index]);
		
		System.out.println(result);			

	}

}
