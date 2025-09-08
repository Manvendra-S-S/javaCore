package com.pg.sports.reward.recursion.striver;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Q14NQueens2 {

    public static void main(String args[]) {
        int N = 4;
        List < List < String >> queen = solveNQueens(N);
        int no =1;
        for(List<String> row : queen)
        {
        	System.out.println("no : "+no);
        	 for(String r: row)
        		 System.out.println(r );
        	 ++no;
        }
    }

	private static List<List<String>> solveNQueens(int n) {	
		char board[][]=new char[n][n];	
		for(int i =0 ;i <n ;i++){
			for(int j =0 ;j <n ;j++)
				board[i][j] = '.';
		}		
		int[] leftRow = new int[n];//left row keeping hashmap value
		int[] ld = new int[2*n -1];//leftLowerDiagonal keeping hashmap value
		int[] ud = new int[2*n -1];//leftUpperDiagonal keeping hashmap value
		
		List<List<String>> ans = new ArrayList<List<String>>();
		solve(0,n,board,leftRow,ld,ud,ans);
		return ans;
	}

	private static void solve(int c, int n, char[][] board, int[] leftRow ,int[] ld, int[] ud , List<List<String>> ans) {
		if(c ==n) {
			ans.add(construct(board));
			return;
		}
		for(int r=0  ;r < n ; r++){
			if(leftRow[r]==0 && ld[c+r] ==0  && ud[n-1+c-r]==0) {
				leftRow[r] = 1;
				ld[c+r] = 1;  
				ud[n-1+c-r]= 1;
				board[r][c]='Q';
				solve(c+1, n, board, leftRow, ld, ud, ans);
				board[r][c]='.';
				leftRow[r] = 0;
				ld[c+r] = 0;
				ud[n-1+c-r]= 0;
			}
		}
	}

	private static List<String> construct(char[][] board) {
		ArrayList<String> str = new ArrayList<String>();
		for(int i =0 ; i<board[0].length;i++)
			str.add(Arrays.toString(board[i]));
		return str;
	}
}
