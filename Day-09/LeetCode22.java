// --------------------LeetCode 22 : Generate Parentheses--------------------


import java.util.*;

public class LeetCode22 {
    public static List<String> generateParenthesis(int n){
        List<String> result = new ArrayList<>();
        backTrack(result, "", 0, 0, n);
        return result;
    }

    public static void backTrack(List<String> result, String current, int open, int close, int n){
        if(current.length() == 2*n){
            result.add(current);
            return ;
        }

        if(open < n){
            backTrack(result, current+"(", open+1, close, n);
        }
        
        if(close < open){
            backTrack(result, current+")", open, close+1, n);
        }
    }

    public static void main(String[] args) {
        int n = 3;
        System.out.println(generateParenthesis(n));
    }
}
