package com.pg.sports.reward.recursion.striver;

import java.util.Iterator;

public class Q15SudokoSolver {
	public static void main(String[] args) {
//		char[][] board = {
//		            {'5', '3', '4', '.', '7', '8', '9', '1', '2'}, //6
//		            {'6', '7', '2', '1', '9', '5', '3', '4', '8'},
//		            {'1', '.', '8', '3', '4', '2', '5', '6', '7'},//9
//		            {'8', '5', '9', '7', '6', '1', '4', '2', '3'},
//		            {'4', '2', '6', '8', '5', '3', '7', '9', '1'},
//		            {'7', '.', '3', '9', '2', '4', '8', '5', '6'}, //1
//		            {'9', '6', '1', '5', '3', '7', '2', '8', '4'},
//		            {'2', '8', '7', '4', '1', '9', '6', '3', '5'},
//		            {'3', '4', '5', '2', '8', '6', '1', '7', '9'}
//		        };
		
		char[][] board = {
			    {'5', '3', '.', '.', '7', '.', '.', '.', '.'},
			    {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
			    {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
			    {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
			    {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
			    {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
			    {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
			    {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
			    {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
			};
		for(int i = 0 ;i<9;i++) {
			for(int j = 0 ;j<9;j++) {
				System.out.print(board[i][j]);
			}
			System.out.println();
		}
		System.out.println();
		solve(board);
		System.out.println("\n");
		for(int i = 0 ;i<9;i++) {
			for(int j = 0 ;j<9;j++) {
				System.out.print(board[i][j]);
			}
			System.out.println();
		}
	}
	
	private static boolean solve(char[][] board) {
		for(int i =0;i<9;i++) {
			for(int j =0;j<9;j++) {
					if(board[i][j] =='.') {
						for(int v =1 ; v<=9 ; v++) {
							if(addValue(board,i,j,v))	{
								System.out.println( "adding:"+v );
									board[i][j]=(char) ((char)v+'0');
									if(solve(board)) {
										return true ;
								}
									System.out.println("backtracking");
									board[i][j] ='.';
							}
						}
						return false;
					}
				}
			}
		return true;
		}

	private static boolean addValue(char[][] board,int k , int l, int v) {
			for(int j = 0 ; j<9 ;j++) {	
				//check whole row
				if(board[k][j] == (v+'0')	){
					return false;
				}
				//check whole column
				if(board[j][l] == (char)v){
					return false;
				}
				//check that sub block
				if(board[3*(k/3)+j/3][3*(k/3)+j%3] ==(char)v){
					return false;
				}
		}
			return true;
	}
}
