package pack1;

import java.util.Set;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.HashMap;
import java.util.LinkedHashMap;


public class LeetCodeOther {

	public static int reverse(int x) 
	{
		//Durum : Yapildi.
		//Tarih : 06.04.2026 
		
		//String result="";
		/*int y = Math.abs(x);
		
		while( y>0 ) 
		{
			result = result + y%10 ;
			y=y/10;
		}*/
		
		//String y = x+"";
		String result = new StringBuilder((x+"").replace("-", "")).reverse().toString();
				
		
		if(x<0) 
			result = "-" + result;
		
		String maxInt = Integer.MAX_VALUE+"";
		String minInt = Integer.MIN_VALUE+"";		
		
		//out of range control
		boolean isOutOfBound = false;
		
		if(x>0 && result.length()<maxInt.length()) 
		{
			//nothing to do
			System.out.println("");
		}
		else if(x<0 && result.length()<minInt.length()) 
		{
			//nothing to do
			System.out.println("");
		}
		else if(x>0) 
		{
			for(int i=0; i<maxInt.length(); i++) 
			{
				if(result.charAt(i)>maxInt.charAt(i)) 
				{ 
					isOutOfBound=true;
					break;
				}
				else if(result.charAt(i)<maxInt.charAt(i))
				{
					break;
				}
			}
		}		
		else if(x<0)
		{
			for(int i=0; i<minInt.length(); i++) 
			{
				if(result.charAt(i)>minInt.charAt(i)) 
				{ 
					isOutOfBound=true;
					break;
				}
				else if(result.charAt(i)<minInt.charAt(i))
				{
					break;
				}
				//other case is values equals each other
			}
		}	
		
		System.out.println("reversed:"+result);
		
		return (isOutOfBound) ? 0 : Integer.parseInt(result); 
		
	}
	
    public int countDigits(int num) 
    {
        int count = 0;
                       
        for(char ch:(num+"").toCharArray()) 
        {
        	int div = ch-'0';
        	if(num%div==0) count++;
        }
        
        return count;
    }
	
    public static int digitFrequencyScore(int n) 
    {
        int []freq = new int[10];  /*[0-9] -> 10 tane*/
        int result = 0;
        
        String str = n + "";
        
        for(char ch:str.toCharArray())
        	freq[ch-'0']++;
        
        for(int i=0; i<10; i++) 
        {
        	result += freq[i]*i;
        }
        
		return result;            
    }
    
    public int mirrorDistance(int n) 
    {    	 
		/*
		  Tarih         : 03.11.2026
		  Durum         : 
		  Problem Adi   :
		  Problem Link  :
		  Algoritma     :
		  Diger         :
		*/
    	
    	int revInt = Integer.parseInt( new StringBuilder(n+"").reverse().toString() );
		
    	return Math.abs(revInt-n);
        
    }
       
    public int[] minOperations(String boxes) 
    {    
		/*
		  Tarih         : 03.11.2026
		  Durum         : 
		  Problem Adi   : 1769. Minimum Number of Operations to Move All Balls to Each Box
		  Problem Link  : https://leetcode.com/problems/minimum-number-of-operations-to-move-all-balls-to-each-box/description/
		  Algoritma     :
		  Diger         :
		*/
					
    	
    	//bu yöntem brute force.
    	//prefix sum yöntemi ile yapýlabiliyor 
    	
    	int boxCount = boxes.length();
    	int []result = new int[boxCount]; 
    	
    	for(int i=0; i<boxCount; i++) 
    	{
    		result[i] = 0;
    		
    		for(int j=0; j<boxCount; j++) 
    		{
    			if(boxes.charAt(j)=='1')
    				result[i] += Math.abs(j-i);
    		} 
    	}
    	
		return result;        
    }
    
    public int minimumSum(int num) 
    {
    	/*
		  Tarih         : 04.11.2026
		  Durum         : Çözüldü.
		  Problem Adi   : 2160. Minimum Sum of Four Digit Number After Splitting Digits
		  Problem Link  : https://leetcode.com/problems/minimum-sum-of-four-digit-number-after-splitting-digits/description/ 
		  Algoritma     : 
		  Diger         : 
		*/
	    	
        int []digits = new int[4];

        for(int i=0; i<4; i++) 
        {   
            digits[i] = num%10;
            num/=10;
        }

        Arrays.sort(digits);
        
		return (digits[0]*10+ digits[2]) + (digits[1]*10+ digits[3]);       
    }
    
    public static int sumOfMultiples(int n) 
    {
        int sum = 0;
        
        for (int i = 1; i <= n; i++) 
        {
            if (i % 3 == 0 || i % 5 == 0 || i % 7 == 0) 
            {
                sum += i;
                
                System.out.print(i + ",");
            }
        }
        return sum;
    }
    
    public static String multiply(String num1, String num2) 
    {    	
    	//Yapiliyor(04.12.2026)
    	
    	/*
		  Tarih         : 09.12.2026
		  Durum         : Çözüldü. 
		  Problem Adi   : 43. Multiply Strings
		  Problem Link  : link: https://leetcode.com/problems/multiply-strings/description/ 
		  Algoritma     : 
		  Diger         : 
		*/	
    	    	    	    	    	
    	num1 = num1.replaceAll("^0+", "");
    	num2 = num2.replaceAll("^0+", "");
    	
    	int size1 = num1.length();
    	int size2 = num2.length();
    	
    	if( size1==0 || size2==0) return "0";
    	
    	HashMap<Integer, String> map = new HashMap<>();    	
    	
    	int digit1 = 0;
    	int digit2 = 0;
    	int carry = 0;
    	
    	//ara çarpimlarin yapilmasi
    	String tempResult = "";
    	
    	ArrayList<String> tempResultArr = new ArrayList<>();
    	
    	for(int i=0;i<size2; i++) 
    	{
    		digit2 = num2.charAt(size2-i-1)-'0';
    		
    		tempResult= "";
    		carry =0;
    		
    		if(map.containsKey(digit2)) 
    		{
    			tempResult= map.get(digit2);
    		}
    		else 
    		{
	    		for(int j=0;j<size1; j++) 
	    		{
	    			digit1 = num1.charAt(size1-j-1)-'0';    			
	    			int digitProduct = (digit1*digit2+carry)%10;
	    			tempResult = digitProduct + tempResult; 
	    			carry = (digit1*digit2+carry)/10;
	    		} 
	    		if(carry>0)
	    			tempResult = carry + tempResult;
	    		
	    		map.put(digit2, tempResult);
    		}
    		    		
    		
    		for(int j=0; j<i; j++)
    			tempResult += "0";      //kaydirma islemi sona 0 eklenerek yapýlsýn.
    		
    		tempResultArr.add(tempResult);
    		
    		System.out.println( "tempResult("+ i +") = " + tempResult );    		
    	}
    	
    	//Ara çarpýmlarýn toplanmasý
    	//ön tarafa 0 eklenmesi:
    	int maxTempNumSize = tempResultArr.get(size2-1).length();
    	
    	
    	for(int i=0; i<tempResultArr.size(); i++)
    	{
    		String s = tempResultArr.get(i);    		
    		
    		int leftZeroCount = maxTempNumSize-s.length();
    		
    		for(int j=0; j<leftZeroCount;j++)
    			s="0"+s;
    		
    		tempResultArr.set(i, s);
    	}
    	
    	String globalProduct="";
    	carry = 0;
    	
    	for(int i=0; i<maxTempNumSize;i++) 
    	{
    		int digitSum = 0;    		
    		
    		for(int j=0; j<size2; j++) 
    		{
    			int digit = tempResultArr.get(j).charAt(maxTempNumSize-i-1)-'0';
    			digitSum = digitSum + digit;
    		}
    		
    		globalProduct = (digitSum + carry)%10 + globalProduct ;
    		carry = (digitSum + carry)/10;
    	}
    	
    	if(carry>0)
    		globalProduct = carry + globalProduct;
    	
    	return globalProduct;    	        
    }
    
    public static int[] arrayChange(int[] nums, int[][] operations) 
    {
    	/*
		  Tarih         : 11.12.2026
		  Durum         : Çözüldü. 
		  Problem Adi   : 2295. Replace Elements in an Array
		  Problem Link  : https://leetcode.com/problems/replace-elements-in-an-array/description/
		  Algoritma     : 
		  Diger         : 
		*/		
    	
        Map<Integer, Integer> map = new HashMap<>();        
        
        for(int i=0; i<nums.length; i++)
            map.put(nums[i], i);

        for(int[] ope : operations)
        {
        	int idx = map.get(ope[0]);
        	nums[idx] = ope[1];
        	
            map.remove(ope[0]);
            map.put(ope[1], idx);
        }    

        return nums; 
    }
    
    public static long maxProduct(int[] nums) 
    {  	
		/*
		  Tarih         : 14.12.2026
		  Durum         : Çözüldü. 
		  Problem Adi   : 3732. Maximum Product of Three Elements After One Replacement
		  Problem Link  : https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/description/ 
		  Algoritma     : 
		  Diger         : 
		*/		
	
		int[] sorted = Arrays.stream(nums).boxed().sorted((a,b)->Math.abs(b)-Math.abs(a)).mapToInt(Integer::intValue).toArray() ;
    		    	
    	return  (long)Math.abs(sorted[0])*Math.abs(sorted[1])*(long)Math.pow(10,5);
    }
    	

    
    
    public static void testCases() 
    {
    	/*
    	int []nums = {1,2};
		int [][] operations = {{1,3},{2,1},{3,2}};		
		int [] result = arrayChange(nums, operations);		
		System.out.println(Arrays.toString(result));
		*/
    	
    	/*
    	String []num1 = {"873","2", "123", "523", "56", "1234","1234","001", "140"};
		String []num2 = {"56", "3", "456", "456", "879", "0",  "01",  "12",  "721"};
		int index = 8;		
		String result = multiply(num1[index], num2[index]);
		System.out.println("String Çarpim Sonucu : " + result);
		*/
    	
    	/*
    	 int [] arr = { 122, 101 } ;
		 int index =0; 
		 int result = digitFrequencyScore(arr[index]);
		 System.out.println("Girdi :   " + arr[index] + "\nCikti :  " + result );     	 
    	 */
    	
    	/*
    	int [] arr = { 123, -123,  120, 1534236469, 1563847412, -2147483412, -2147483648, 2147483647, 1563847412, -1563847412} ;
		int index =5; 
		int result = reverse(arr[index]);
		System.out.println("Girdi :   " + arr[index] + "\nCikti :  " + result );
    	*/
    	
    	/*
    	int [] arr = { 122, 101 } ;
		int index =0; 
		int result = digitFrequencyScore(arr[index]);
		System.out.println("Girdi :   " + arr[index] + "\nCikti :  " + result );
		*/
    	
    	/*
    	int [][] arr = {{8,1,2,2,3}, {6,5,4,8}};
		int index =0; 
		int []result = smallerNumbersThanCurrent(arr[index]);
		System.out.println("Girdi :  " + Arrays.toString(arr[index]) + "\nCikti :  " + Arrays.toString(result) );
		*/
    	
    	//System.out.println(sumOfMultiples(15) );    	    	
    	    	
    }
            
	public static void main(String[] args) 
	{														
		//System.out.println("10004040".replaceAll("^0+", ""));
		
		int []nums = {-5,7,0};		
		
		long result = maxProduct(nums);
		
		System.out.println(result);
		
	}

}
