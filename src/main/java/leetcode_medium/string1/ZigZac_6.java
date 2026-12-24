package leetcode_medium.string1;

public class ZigZac_6 {
	public static String convert(String s, int rowNums) {
		StringBuilder result = new StringBuilder();
		StringBuilder rows[] = new StringBuilder[rowNums];
		for(int i =0; i<rowNums; i++) {
			rows[i] = new StringBuilder();
		}
		int currentRow = 0;
		int direction = 1;
		for(int i =0; i<s.length(); i++) {
			char ch = s.charAt(i);
			rows[currentRow].append(ch);
			if(currentRow == 0) {
				direction = 1;
			}
			if(currentRow == rowNums - 1) {
				direction = -1;
			}
			currentRow += direction;
		}
		for(StringBuilder sb : rows) {
			result.append(sb);
		}
		return result.toString();
	}
	
	public static void main(String args[]) {
		System.out.println(convert("PAYPALISHIRING", 3));
		System.out.println(convert("PAYPALISHIRING", 4));
		
		/*
		 The string "PAYPALISHIRING" is written in a zigzag pattern on a given number of rows like this: (you may want to display this pattern in a fixed font for better legibility)
		
		P   A   H   N
		A P L S I I G
		Y   I   R
		And then read line by line: "PAHNAPLSIIGYIR"
		
		Write the code that will take a string and make this conversion given a number of rows:
		
		string convert(string s, int numRows);
		 
		
		Example 1:
		
		Input: s = "PAYPALISHIRING", numRows = 3
		Output: "PAHNAPLSIIGYIR"
		Example 2:
		
		Input: s = "PAYPALISHIRING", numRows = 4
		Output: "PINALSIGYAHRPI"
		Explanation:
		P     I    N
		A   L S  I G
		Y A   H R
		P     I
		Example 3:
		
		Input: s = "A", numRows = 1
		Output: "A"
		 */
	}
}
