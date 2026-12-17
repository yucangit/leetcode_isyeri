package pack1;

import java.util.Map;
import java.util.ArrayList;
import java.util.Arrays;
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
	
	public static List<List<Integer>> threeSum1(int[] nums) 
    {
		//"Time limit Exceed(TLE)" hatasý oluþuyor.
		//optimize edilmiþ durum için "threeSum2" fonksiyonu incelenebilir.
    	int size = nums.length;
    	
    	List<List<Integer>> result = new ArrayList<>();
    	
    	Map<Integer,Integer> mapNums = new HashMap<>();
    	Set<String> setTriplets = new HashSet<>();
    	
    	for(int i=0; i<size; i++)
    		mapNums.put(nums[i], i); 
    	
    	if(mapNums.size()<3) return result;
    	
    	for(int i=0; i<size-2; i++) 
    	{
    		int a= nums[i];
    		
    		for(int j = i+1; j<size-1; j++) 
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
	
	public static List<List<Integer>> threeSum2(int[] nums) 
    {	
		/*
		  Tarih         : 16.12.2026
		  Durum         : Çözüldü. (Yorumlardan-Çözümlerden yardým alýndý.)
		  Problem Adi   : 15. 3Sum
		  Problem Link  : https://leetcode.com/problems/3sum/description/
		  Algoritma     : 
		  Diger         : 
		*/	
		
    	int size = nums.length;
    	
    	List<List<Integer>> result = new ArrayList<>();
    	
    	Arrays.sort(nums);
    	    	    	
    	for(int i=0; i<size-2; i++) 
    	{
    		if(i>0 && nums[i]==nums[i-1]) continue;
    		
    		int a = nums[i];
    		
    		int left = i+1;
    		int right = size-1;
    		
    		while(left<right && nums[left]== nums[left+1])   
    			left++;
    		while(left<right && nums[right-1]== nums[right]) 
    			right--;
    		
    		while(left<right) 
    		{
    			int b = nums[left];
    			int c = nums[right];

				int sum = a + b + c;
				
    			if(sum==0) 
    			{
    				System.out.println("i=" + i + ",   j=" + left + ",  k="+right);
    				
    				result.add(List.of(a,b,c));
    				left++;
    				right--;
    				
    				while(left<right && nums[left-1]==nums[left])   left++;    				
    				while(left<right && nums[right]==nums[right+1]) right--;    				
    			}
    			else if(sum<0) left++;
    			else if(sum>0) right--;
    		}    		
    	}
    	
    	return result;
    }
	
	public static int threeSumClosest(int[] nums, int target) 
	{	
		//yapilmaya calisiliyor(17.12.2026)
		int size = nums.length;
		int closestSum = Integer.MAX_VALUE;		
		int diff = Integer.MAX_VALUE;
		
		Arrays.sort(nums);		
		
		for(int i=0; i<size-2 && diff!=0; i++) 
		{
			if(i>0 && nums[i-1]==nums[i])  continue;
									
			int left = i+1;
			int right = size-1;
			
			while( left<right && nums[left]==nums[left+1] )     left++;
			while( left<right && nums[right-1] ==nums[right] )  right--;
			
			int a = nums[i];
			
			while(left<right) 
			{
				int b = nums[left];
				int c = nums[right];					
				
				int sum = a + b + c;
				diff = Math.abs(sum - target); 
				
				if(diff==0) 				
					break;								
				else if( diff < closestSum )   closestSum = sum;
				
				if(sum<target)      left++;
				else if(sum>target) right--;
			}
		}
		
		return closestSum;
    }
		
	public static void testCases() 
	{
		/*
		int [][] nums = {{-1,0,1,2,-1,-4}};
		int index = 0;
		List<List<Integer>> result = threeSum2(nums[index]);		
		System.out.println(result);		
		*/
		
		/*
		int [][] nums = {{-1,0,1,2,-1,-4}};
		int index = 0;
		List<List<Integer>> result = threeSum2(nums[index]);		
		System.out.println(result);	
		*/
		
		//System.out.println("taban(2) : " + convertToBase(8, 2));
		//System.out.println("taban(3) : " + convertToBase(9, 3));
		
	}
	 
	public static void main(String[] args) {
			
		
		int [][] nums = {{-1,2,1,-4}};
		int []target = {1};
		int index = 0;
		int result = threeSumClosest(nums[index], target[index]);
		
		System.out.println(result);						

	}

}
