package sortingandsearching;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BACKTRACKING {

	public static void main(String[] args) {
		int n=4;
		char [][]board=new char[n][n];
		for (char[]row:board) {
			Arrays.fill(row, '.');
		}
		List<List<String>> solutions=new ArrayList<>();
		solveNQueens(0,board,solutions);
		System.out.println("Total solutions:"+solutions.size());
		for(List<String>sol:solutions) {
			for(String row:sol) {
				System.out.println(row);
			}
			System.out.println();
		}
	}
	static void solveNQueens(int row,char[][]board,List<List<String>>solutions) {
		int n=board.length;
		if(row==n) {
			solutions.add(construct(board));
			return;	
		}
		for(int col=0;col<n;col++) {
			if(isSafe(board,row,col))
				board[row][col]='Q';
				solveNQueens(row+1,board,solutions);
				board[row][col]='.';
			}
		}
static boolean isSafe(char[][] board,int row,int col) {
	int n=board.length;
	for(int i=0;i<row;i++)
		if(board[i][col]=='Q')return false;
	for(int i=row-1,j=col-1;i>=0 && j>=0;i--,j--)
		if(board[i][j]=='Q')return false;
	for(int i=row-1,j=col+1;i>=0 && j<n;i--,j++)
		if(board[i][j]=='Q')return false;
	return true;
}
	static List<String> construct (char[][]board){
	List<String>result=new ArrayList<>();
	for(char[]row:board) {
		result.add(new String(row));
	}
	return result;// TODO Auto-generated method stub

	}

}
