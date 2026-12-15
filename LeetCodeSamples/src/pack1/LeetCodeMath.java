package pack1;

import java.util.Map;
import java.util.HashMap;
import java.util.Set;
import java.util.HashSet;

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
	
	public static void testCases() {}
	 
	public static void main(String[] args) {
		
		
		System.out.println("taban(2) : " + convertToBase(8, 2));
		System.out.println("taban(3) : " + convertToBase(9, 3));

	}

}
