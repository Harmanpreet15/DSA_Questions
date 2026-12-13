// ---------------LeetCode 17 : Letter Combinations of a Phone Number-----------------

import java.util.*;

public class LeetCode17 {
    public static List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        String[] letters = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        backTrack(digits, 0, new StringBuilder(), letters, result);
        return result;
    }

    public static void backTrack(String digits, int index, StringBuilder curr, String[] letters, List<String> result){
        if(index == digits.length()){
            result.add(curr.toString());
            return;
        }
        
        int digit = digits.charAt(index) - '0';
        String letter = letters[digit];

        for(int i=0; i<letter.length(); i++){
            curr.append(letter.charAt(i));
            backTrack(digits, index+1, curr, letters, result);
            curr.deleteCharAt(curr.length()-1);
        }
    }

    public static void main(String[] args) {
        String digits = "23";
        System.out.println(letterCombinations(digits));
    }
}
