package pack1;

import java.util.List;
import java.util.Stack;
import java.util.ArrayList;
import java.util.HashSet;


public class LeetCodeBacktracking {

	public static List<List<Integer>> allPathsSourceTarget(int[][] graph) 
	{		
		/*
		  Tarih         : 6 Ara 2026
		  Durum         : Çözüldü.
		  Problem Adi   : 797. All Paths From Source to Target
		  Problem Link  : https://leetcode.com/problems/all-paths-from-source-to-target/description
		  Algoritma     : Stack
		  Diger         : 
		*/
		List<List<Integer>> pathList = new ArrayList<List<Integer>>();		
		Stack<ArrayList<Integer>> st = new Stack<ArrayList<Integer>>();
						
		
		ArrayList<Integer> firstList = new ArrayList<Integer>(); 
		
		for(int num:graph[0]) 
		{
			firstList = new ArrayList<Integer>();
			firstList.add(0);
			firstList.add(num);
			
			st.add(firstList);
		}
		
		int destNode = graph.length-1;
		
		while(!st.isEmpty()) 
		{
			ArrayList<Integer> path = st.pop();
			
			int lastIndex = path.size()-1;			
			int lastNodeVal = path.get(lastIndex);
			
			if(lastNodeVal==destNode) 
				pathList.add(path);			
			else 
			{						
				for(int num:graph[lastNodeVal]) 
				{
					ArrayList<Integer> newPath = new ArrayList<Integer>(path);
					//firstList.add(lastNodeVal);
					newPath.add(num);
					
					st.add(newPath);
				}
			}
		}
		
		return pathList;
		
    }
	
	public String findDifferentBinaryString(String[] nums) 
	{
		//henüz çözülmedi.
		HashSet<String> set = new HashSet<>();
		Stack<String> st = new Stack<>();
		
		for(String num:nums)
			set.add(num);
        
		int length = nums[0].length();
		String str = "";
		
		for(int i=0; i<length; i++) 
		{
			st.add("0");
		}
		
		for(int n=0; n<17; n++) 
		{
			
		}
		
		
		return str;
		
    }
	
	public void testCases() 
	{
		/*
		int [][][]graph = {
				{{1,2},{3},{3},{}},
				{{4,3,1},{3,2,4},{3},{4},{}}
			  };

		List<List<Integer>> a = allPathsSourceTarget(graph[1]);
		System.out.println(a);
		*/
	}
	
	public static void main(String[] args) 
	{
		int [][][]graph = {
							{{1,2},{3},{3},{}},
							{{4,3,1},{3,2,4},{3},{4},{}}
						  };
		
		List<List<Integer>> a = allPathsSourceTarget(graph[1]);
		
		System.out.println(a);
		
	}

}
