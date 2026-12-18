package pack1;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;


public class LeetCodeArrays {
	
	public static void printArrayContent(int[] arr, boolean yatay)
	{
		
		int size = arr.length;
		
		for(int i=0; i<size; i++) 
		{
			int val =arr[i];
			if( yatay == true) 
			{
				System.out.print(val);
				if( i!=size-1 ) System.out.print(", ");
			}
			else 
			{
				System.out.print(val);
				if( i!=size-1 ) System.out.print(", ");
			}						
		}				
	}

	public static int[] orArray(int[] nums) {
		int [] result = new int [nums.length-1];
		
		for(int i=0; i<nums.length-1; i++ )
			result[i] = nums[i] | nums[i+1];
		
		return result;
    }
	
	public static int finalValueAfterOperations(String[] operations) {
		int result = 0;

        for(int i=0; i<operations.length; i++ )
        {
            if(operations[i].charAt(1) == '-')  result--;
            else if (operations[i].charAt(1)=='+')  result++;

	    }
	    return result;
	}
	
	public static int[] getSneakyNumbers(int[] nums) {
        HashMap<Integer,Integer> m = new HashMap<Integer, Integer>();
        int j=0;
        int [] result = new int[2];
        
        for(int i=0; i<nums.length && j<2; i++)
        {
        	
        	int val = nums[i];
        	
            if(m.containsKey(val)) {
            	m.replace(val, m.get(val)+1);
            	result[j] = val;
            	j++;
            }
            else m.put(val, 1);
        	
        	//System.out.println("asdfsd");
        }
                
        
        return result;
    }
		
	public static List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> result = new ArrayList<Integer>();
        
        for(int i=0; i<words.length; i++)
            if(words[i].indexOf(x)!=-1) result.add(i);
        
        return result;
    }
		
	public static int countConsistentStrings(String allowed, String[] words) {
		
		int result =0;
		
        for(String s : words)
        {
            char [] arr = s.toCharArray();
            result++;
            
            for(char ch : arr) {
                if(allowed.indexOf(ch+"")==-1) { 
                	result--; 
                	break;
                }
            }
        }
        return result;
    }
	
	public static int[][] largestLocal(int[][] grid) {
		
		int n = grid.length;
        int [][] result = new int[n-2][n-2];
        
        for(int i=0; i<n; i++) 
        {
        	for(int j=0; j<n; j++)
        	{
        		int max = 0;
        		
        		for(int a=0; a<3; a++) 
        		{
        			for(int b=0; b<3; b++) 
        			{
        				if(grid[a+i][b+j]>max) max = grid[a+i][b+j]; 
        			}
        		}
        		result[i][j] = max;
        			
        	}
        }
        
        return result;
        
    }
	
    public static int[] twoSum(int[] nums, int target) {

        int sum=0;
        Map<Integer,Integer> m = new HashMap<Integer,Integer>();   //val, index
        int []result = new int[2];
        
        for(int i=0; i<nums.length; i++) {
            sum+=nums[i];                   
            m.put(nums[i],i);
        }

        for(int i=0; i<nums.length; i++) 
        {
        	int diff = target-nums[i] ;
        	if( m.containsKey(diff) &&  m.get(diff)!=i) { 
        		int secondIdx = m.get(diff);
        		result[0] = i; result[1]=secondIdx;        		        		  
        		break;
        	}
        }
        
        return result;
    }
	    
    public static int prefixCount(String[] words, String pref) {
    	int result=0;
    	
    	for(int i=0; i<words.length; i++) 
    	{
    		if ( words[i].matches("^" + pref+".*")) result++;
    	}
    	
        return result;
    }
	
    public static int sumFourDivisors(int[] nums) 
    {
        //yapýlma tarihi: 05.01.2026
        int size = nums.length;
        int sum2 = 0;
        
        for(int i=0; i<size; i++){
            int num = nums[i];
            //int sq = (int) Math.ceil(Math.sqrt(num));
            int sq = (int) Math.sqrt(num);
            
            int cnt = 0;
            int sum1 = 0;
            
            for(int j=1; j<=sq; j++)
            {
            	if(cnt>4) break;
            	
                if(num%j==0) {
                	if(j==num/j) {
                		cnt+=1;
                    	sum1 += j;
                	}
                    else 
                    {
                    	cnt+=2;
                    	sum1 += j + num/j;
                    }
                }
            }
            
            if(cnt==4)
                sum2+=sum1;            
        }

        return sum2;
        
    }
    
    public static void printArrayContent() 
    {
    	
    }
    
    public static int[] plusOne(int[] digits) 
    {
    	  int size = digits.length;
          int carry = 0;

          List<Integer> list = new ArrayList<Integer>();
          int val=1;
          
          for(int i = size-1;i>=0; i--)
          {
              int sum = (digits[i] + val + carry)%10; 
              carry = (digits[i] + val + carry)/10; 
              
              list.add(0,sum);

              val = 0;
          }
          
          if(carry>0) list.add(0, carry);
          
          int [] newArr = new int[list.size()];
          for(int i=0;i<list.size(); i++)
        	  	newArr[i] = list.get(i); 
          
          return newArr;        		  
        
    }
    
    public static int evenNumberBitwiseORs(int[] nums) 
    {
    	//Tarih : 11.03.2026
    	
    	int result = 0;
    	for(int num:nums) 
    	{
    		//if(num%2==0)
    		if( (num & 1 )== 0)	
    			result = result | num;
    	}
    	
    	return result;
    }
    
    public static boolean divideArray(int[] nums) 
    {
    	//Tarih : 11.03.2026
    	HashMap<Integer, Integer> map = new HashMap<>();
    	boolean ans = true;
    	
    	int size = nums.length;
    	
    	for(int num:nums) 
    	{
    		int count = map.getOrDefault(num, 0);
    		map.put(num, count+1);
    	}
    	
    	for(Map.Entry<Integer, Integer> ent: map.entrySet()) 
    	{
    		if(ent.getValue()%2!=0) 
    		{ 
    			ans = false; 
    			break; 
    		}
    	}
    	
    	ans = map.size()==size/2  && ans;   
    	
    	return ans;
    }
    
    public static int[] sortByBits(int[] arr) 
    {
    	//Tarih : 11.03.2026
    	//Durum : Yapildi
    	//Aciklama: 
    	
    	Map<Integer, List<Integer>> map = new HashMap<>();   //freq of 1 bits, num list
    	
    	for(int num : arr) 
    	{
    		//1 bitlerinin sayýsýný bulmak için doðrudan Integer.bitCount(4) fonksiyonu kullanýlabilir.
    		String binStr = Integer.toBinaryString(num);
    		int count = 0;
    		
    		for( char ch : binStr.toCharArray() ) 
    		{
    			count += ch-'0';
    		}
    		
    		List<Integer> list = map.get(count);
    		if(list==null) {
    			list = new ArrayList<>();    			    		
    		}
    		list.add(num);    		
    		map.put(count, list);
    	}
    	
    	//sort process1
    	
    	List<Entry<Integer, List<Integer>>> list2 = new ArrayList<>(map.entrySet());
    	list2.sort(Entry.comparingByKey());
    	
    	//sort process2 - sort numbers with same frequency 
    	List<Integer> list3 = new ArrayList<>();
    	for(int i=0; i<list2.size(); i++) 
    	{    		
    		List<Integer> list4 = list2.get(i).getValue();
    		Collections.sort(list4);
    		list3.addAll(list4);
    	}
    	
    	int [] ans = new int[list3.size()];
    	ans = list3.stream().mapToInt(Integer::intValue).toArray();
    	
    	return ans;
    }
    
    public static int removeDuplicates(int[] nums) {
    	/*
		  Tarih         : 16.03.2026
		  Durum         : Yapildi.
		  Problem Adi   : Remove Duplicates from Sorted Array
		  Problem Link  : https://leetcode.com/problems/remove-duplicates-from-sorted-array/
		  Algoritma     :
		  Diger         :
		*/
    	
    	int idx1=1, idx2=0;
    	
    	int size = nums.length;
    	
    	for(int i=1; i<size; i++) 
    	{
    		if(nums[i]==nums[i-1]) 
    		{
    			continue;
    		}
    		else 
    		{ 
    			idx2++; 
    			nums[idx2] = nums[i];    			
    		}
    	}    
    	
    	return idx2+1;
    	
    }
    
    public static void FancySequence() {
		/*
		  Tarih         : 16.03.2026
		  Durum         : Yapilmadi. 
		  Problem Adi   : Fancy Sequence
		  Problem Link  : https://leetcode.com/problems/fancy-sequence/?envType=daily-question&envId=2026-03-15
		  Algoritma     :
		  Diger         : Zaman-Ýþlem karmaþýklýðý O(n) olunca TimeLimitException oluþuyor. 
		                  Daha verimli bir yöntem denenebilir mi?
		                  Yorumlarda yaklaþým olarak "Lazy evalutaion" ve Fermat's Little Theorem" belirtilmiþ.
		*/
    	
    	class Fancy {
    		int [][] nums;     //number,     time
    		int [][] opt;      //operation,  time
    		int [][] incArr;   //increment,  time
    		int [][] mulArr;   //multiplier, time
    		int index;
    		int time;

    	    public Fancy() 
    	    {
    	        nums   = new int[100000][2];
    	        opt    = new int[100000][2];
    	        incArr = new int[100000][2];
    	        mulArr = new int[100000][2];
    	        index  = -1;
    	        time   = -1;
    	    }
    	    
    	    public void append(int val) 
    	    {
    	    	index++;
    	    	time++;
    	        nums[index][0] = val;
    	        nums[index][1] = time;
    	    }
    	    
    	    public void addAll(int inc) 
    	    {
    	    	index++;
    	    	time++;
    	        incArr[index][0] = inc;
    	        incArr[index][1] = time;    	    	
    	    }
    	    
    	    public void multAll(int m) 
    	    {
    	    	index++;
    	    	time++;
    	        mulArr[index][0] = m;
    	        mulArr[index][1] = time;
    	    }
    	    
    	    public int getIndex(int idx) 
    	    {
    	    	time++;
    	    	
    	    	for(int i=nums[idx][1]; i<time; i++) 
    	    	{
    	    		
    	    	}
    	    	
    	        return nums[idx][0];
    	    }
    	}
    	
		
	}

    public static String longestCommonPrefix(String[] strs) 
    {
    	//Tarih : 18.03.2026
    	//Durum : Yapildi.
    	
    	StringBuilder sb = new StringBuilder();    	
    	int minLength = 200;
    	
    	//find min size of strings
    	for(int i=0; i<strs.length; i++)   
    		minLength = Math.min(minLength, strs[i].length());
    	
    	for(int i=0; i<minLength; i++)   //check ith character 
    	{
    		boolean isAllSame = true;
    		char ch = strs[0].charAt(i);
    		
    		for(String str : strs) 
    		{    
    			if(str.charAt(i)!=ch) 
    			{ 
    				isAllSame=false; 
    				break; 
    			}
    		}
    		
    		if(isAllSame) 
    			sb.append(ch);
    		else 
    			break;
    	}
    	
    	return sb.toString();
    }

    public static int addedInteger(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        
        return nums2[0] - nums1[0];
    }
            
    public static int peakValleyDifference(int[] nums) 
    {
        int sumPeaks = 0;    
        int sumValleys = 0;

        for(int i=1; i<nums.length-1; i++)
        {
            int num = nums[i];
            
            if(num<nums[i-1] && num<nums[i+1])      
            	sumValleys += num;
            else if(num>nums[i-1] && num>nums[i+1]) 
            	sumPeaks   += num;
        }

        return sumPeaks - sumValleys;
    }
    
    public static int diagonalSum(int[][] mat) 
    {
        int sum =0;
        
        int rowCount = mat[0].length;
        
        for(int i=0; i<rowCount; i++) 
        {
        	sum += mat[i][i] + mat[i][rowCount-1-i];
        }
        
        if(rowCount%2==1)
        	sum -= mat[rowCount/2][rowCount/2];
        
        return sum;
    }
    
    public static double minimumAverage(int[] nums) 
    {
    	Arrays.sort(nums);
    	int size = nums.length;
    	
    	double minAvg = 100;
    	
    	for(int i=0; i<size/2; i++) 
    	{
    		double avg = (nums[i] + nums[size-1-i])/2.0;
    		minAvg = Math.min(minAvg, avg);
    	}
    	
    	return minAvg;
    }
    
    public static int[] separateDigits(int[] nums) 
    {
    	List<Character> list = new ArrayList<>();
    	
    	for(int num : nums) 
    	{
    		for(char ch:(num+"").toCharArray()) 
    		{
    			list.add(ch);    			
    		}
    	}
    	
    	int [] result = new int[list.size()];
    	
    	for(int i=0; i<list.size(); i++) 
    	{
    		result[i] = list.get(i)-'0';
    	}
    	
    	return result;
    }
    
    public static int differenceOfSum(int[] nums) 
    {
        int sumNums = 0, sumDigits = 0;
        
        for(int num:nums) 
        {
        	sumNums+=num;
        	
        	while(num>0) 
        	{
        		sumDigits+= num%10;
        		num/=10;
        	}
        }
        
        return Math.abs(sumDigits - sumNums);
    }
    
    public List<Integer> findMissingElements(int[] nums) 
    {
    	List<Integer> list = new ArrayList<Integer>();
    	
    	int size = nums.length;
    	int min = Integer.MAX_VALUE;
    	int max = Integer.MIN_VALUE;
    	
    	Set<Integer> set = new HashSet<Integer>();
    	
    	for(int i=0; i<size; i++) 
    	{
    		int num = nums[i];
    		if(num<min) min = num;
    		if(num>max) max = num;
    		
    		set.add(num);
    	}
        
    	for(int i = min+1; i<max; i++) 
    	{
    		if(!set.contains(i))  list.add(i);
    	}
    	
		return list;    	
    }

    public int[] concatWithReverse(int[] nums) 
    {
    	int size = nums.length;
    	int  [] resultArr = new int[2*size];
    	
    	for(int i=0; i<size; i++) 
    	{
    		resultArr[i] = nums[i];
    		resultArr[size+i] = nums[size-1-i];
    	}
    	
    	return resultArr;
    }
    
    public int[] recoverOrder(int[] order, int[] friends) 
    {
    	Set<Integer> set = new HashSet<Integer>();
    	
    	int[] result = new int[friends.length];
    	
    	for(int i=0; i<friends.length; i++) 
    	{
    		set.add(friends[i]);
    	}
    	
    	for(int i=0, j=0; i<order.length; i++) 
    	{
    		if(set.contains(order[i])) 
    			result[j++] = order[i];
    	}
    	
    	return result;
    }
    
    public int deleteGreatestValue(int[][] grid) 
    {
		/*
		  Tarih         : 12.11.2026
		  Durum         : Çözüldü. 
		  Problem Adi   : 2500. Delete Greatest Value in Each Row
		  Problem Link  : https://leetcode.com/problems/delete-greatest-value-in-each-row/description/?envType=problem-list-v2&envId=heap-priority-queue
		  Algoritma     : 
		  Diger         : Problem topics kýsmýnda "Heap (Priority Queue)" de var. Ancak heap kullanýlarak çözülmedi.
		*/		
		
        int rows = grid.length;
        int cols = grid[0].length;

        for(int i=0; i<rows; i++)
        {
            Arrays.sort(grid[i]);
        }    

        int sum = 0;
        //PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> b-a);    //artan sirada

        for(int i=cols-1; i>=0; i--)
        {
        	int max = grid[0][i];
        	
	        for(int j=0; j<cols; j++)
	        {
	            max = Math.max(max, grid[j][i]);
	        }
	        sum+=max;
        }
        
		return sum;
    }
    
    public static int maximum69Number (int num) 
    {
    	/*
		  Tarih         : 18.12.2026
		  Durum         : Çözüldü. 
		  Problem Adi   : 1323. Maximum 69 Number
		  Problem Link  : https://leetcode.com/problems/maximum-69-number/description/
		  Algoritma     : 
		  Diger         : 
		*/		

        char[] arr = (num + "").toCharArray();
        
        for(int i=0; i<arr.length; i++)    
        {
            if(arr[i]=='6') 
            { 
            	arr[i]='9'; 
            	break;
            }
        }
        
        String updated = "";
        for(int i=0; i<arr.length; i++)
        	updated += arr[i] + "";
        
		return Integer.parseInt(updated);        
    }
    
    public static int sumCounts(List<Integer> nums) 
    {
    	/*
		  Tarih         : 17.12.2026
		  Durum         : Yapildi. 
		  Problem Adi   : 2913. Subarrays Distinct Element Sum of Squares I
		  Problem Link  : https://leetcode.com/problems/subarrays-distinct-element-sum-of-squares-i/description/ 
		  Algoritma     : 
		  Diger         : 
		*/
		
    	int size = nums.size();
    	
    	int sum = size*1;                           //bir elemanlý subArray'ler
    	String subArray="";
    	Set<Integer> set = new HashSet<>();
    	
    	for(int n=2; n<=size; n++ ) 
    	{      		
    		for(int i=0; i<=size-n; i++)     //start index of subArray(offset)
    		{
    			subArray="";
    			
    			for(int j=0; j<n; j++) 
    			{
    				set.add(nums.get(i+j));
    				subArray +=nums.get(i+j) + ",";
    			}
    			int setSize = set.size();
    			sum += setSize*setSize;
    			
    			System.out.println("arr size : " + n + ",  subArray : " + subArray +   ",   setSize : " + set.size() + ",   set content : " + set.toString());
    			set.clear();
    		}
    	}
    	
    	return sum;
    }
    
    public static void testCases() 
	{
    	/*
    	String [][] strs = {{"flower","flow","flight", ""},{"dog","racecar","car"}, {"cir","car"}};
		int index = 2;
		String result =  longestCommonPrefix(strs[index]);
		System.out.println("sonuc : " + result);
		*/
    	
    	/*
		String [][] strs = {{"flower","flow","flight", ""},{"dog","racecar","car"}, {"cir","car"}};
		int index = 2;
		String result =  longestCommonPrefix(strs[index]);
		System.out.println("sonuc : " + result);
		*/
    	
    	/*
		int [][] nums = {{0,2,1,3,4,6,5,7,8},{1024,512,256,128,64,32,16,8,4,2,1},{12,0,0,11,1}};
		int index = 2;
		int[] result = sortByBits(nums[index]);
		printArrayContent(result, true);
		*/
    	
    	/*
		int [][] nums = {{3,2,3,2,2,2},{7,9,11},{1,8,16}};		
		System.out.println(divideArray(nums[0]));
		*/
    	
    	/*
    	int [][] nums = {{1,2,3,4,5,6},{7,9,11},{1,8,16}};		
		System.out.println(evenNumberBitwiseORs(nums[2]));
    	*/
    	
    	/*
    	int [][] nums = {{1,2,3},{4,3,2,1},{9},{1,9,2},{9,9,9},{9,9,1,9}};		
		//System.out.println( plusOne(nums[0]) )
		printArrayContent(plusOne(nums[5]),true);
		*/
		
		//int a=1;
		//System.out.println(Integer.toBinaryString(a)+"\nfirst index :" + Integer.toBinaryString(a).indexOf("1") + "\nlast index : " + Integer.toBinaryString(a).lastIndexOf("1"));
		/*
		int [][] nums = {{21, 4, 7},{21,21}};
		System.out.println( sumFourDivisors(nums[1]) );
		*/
		
		/*
		//String [] words = new String[]{"pay","attention","practice","attend"};
		//String pref = "at";
		
		
		String [] words = new String[]{"leetcode","win","loops","success"};
		String pref = "code";
		
		System.out.println(prefixCount(words,pref));		
		*/
		
		
		/*twoSum function
		int []nums = new int[] {2,7,11,15};            int target = 9;
		//int []nums = new int [] {3,2,4};               int target = 6;
		//int []nums = new int [] {3,3};                  int target = 6;
		
		
		int[] result = twoSum(nums,target);
		System.out.println(result[0] + "," + result[1] );
		*/
		
		/*int [] arr = {1,3,7,15};
		int[] result = orArray(arr);
		for(int i=0;i<result.length;i++)
			System.out.println(result[i] + ",");
		*/
		
		
		/*
		//String [] operations = new String [] {"--X","X++","X++"};
		//String [] operations = new String [] {"++X","++X","X++"};
		
		String [] operations = new String [] {"X++","++X","--X","X--"};
		
		int result = finalValueAfterOperations(operations);
		System.out.println(result);
		*/
		
		/*
		//int [] nums = {0,1,1,0};
		//int [] nums = {0,3,2,1,3,2};
		int [] nums = {7,1,5,4,3,4,6,0,9,5,8,2};
		
		int[] result = getSneakyNumbers(nums);
		
		for(int i=0;i<2;i++)
			System.out.println(result[i]);
		*/
		
		
		/*
		//int result = countConsistentStrings("ab", new String []{"ad","bd","aaab","baa","badab"});
		//int result = countConsistentStrings("abc", new String []{"a","b","c","ab","ac","bc","abc"});
		int result = countConsistentStrings("cad", new String []{"cc","acd","b","ba","bac","bad","ac","d"});
		System.out.println(result);
		*/
	
    	/*
    	int [][] arr = { { 1,5,2,4,1,3,0} } ;
		//int index =0; 
		int result = peakValleyDifference(arr[0]);
		System.out.println("Girdi :   " + Arrays.toString(arr[0]) + "\nCikti :  " + result );
		*/
	
	
    	/*
    	int [] arr = { 122, 101 } ;
		//int index =0; 
		int []result = separateDigits(arr);
		System.out.println("Girdi :   " + Arrays.toString(arr) + "\nCikti :  " + Arrays.toString(result) );
		*/
	}
	
    
	public static void main(String[] args) {
		
		/*
		int [][] nums = {{0,2,1,3,4,6,5,7,8},{1024,512,256,128,64,32,16,8,4,2,1},{12,0,0,11,1}};
		int index = 2;
		int[] result = sortByBits(nums[index]);
		printArrayContent(result, true);
		*/
		
		//System.out.println( Integer.bitCount(4) );
		

		
		List<Integer> nums = new ArrayList<>(List.of(1,2,1));
		//int result =  sumCounts(nums);
		//System.out.println("sonuc : " + result);
		
		maximum69Number(9669);
		
		
		
	}

}
