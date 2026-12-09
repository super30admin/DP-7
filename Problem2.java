//DP Regular expression matchin
// O(mxn) time complexity
// O(mxn) space complexity

// dp with tabulation , whenever there ia match in value then we get value from diagnola top left ,as it checks the prvious values of both the strings at that position.
// whenever there is a * which means I need to check the value before so I can check if the current string value is the same , when the value is same , I need to get the dp value from 2 columns before which is a choose scenario
// in no choose scenario, I get the value from directly upabove

class Solution {
    public boolean isMatch(String s, String p) {

        int m = s.length();
        int n = p.length();

        boolean[][] dp = new boolean[m+1][n+1];
        dp[0][0] = true;

     

        for (int j=1; j<=n; j++){
            if(p.charAt(j-1) == '*'){
                dp[0][j] = dp[0][j-2];
            }  
        }

        for(int i = 1; i<=m ; i++){
            for(int j = 1; j <=n ; j++){
                if(p.charAt(j-1) == s.charAt(i-1) || p.charAt(j-1) == '.'){
                    dp[i][j] = dp[i-1][j-1];
                } else if(p.charAt(j-1) == '*'){
                    if(p.charAt(j-2) == s.charAt(i-1) || p.charAt(j-2) == '.'){
                         dp[i][j] = dp[i][j-2] || dp[i-1][j];
                    } else{
                        dp[i][j] = dp[i][j-2];
                    }

                } else if(p.charAt(j-1) != s.charAt(i-1)){
                    dp[i][j] = false;
                }
            }
        }
        return dp[m][n];
    }
}
