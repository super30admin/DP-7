
//Edit Distance
//O(mxn) time complexity 
//O(mxn) extra space
// dp 2d array , first initiate dp 2d array with values to convert each character into empty string as 0,1,2,3,4,5. An extra element is added to cover the edge case.
// When both char values are same at a position get the previous value of dp which dp[i-1][j-1] directly which is the resolved value for previous position
// when both values are not same inherit the values of insert from previous values and get the minimum


class Solution {
    public int minDistance(String word1, String word2) {

        //for every place insert ,delete , replace and check result

        int m = word1.length();

        int n = word2.length();

        int[][] dp = new int[m+1][n+1];

        dp[0][0] = 0;

        for(int i = 1; i<=m; i++){
            dp[i][0] = i;
        }

         for(int i = 1; i<= n; i++){
            dp[0][i] = i;
        }

        for(int i = 1; i <= m; i++){
            for(int j = 1; j<= n; j++){

                if(word1.charAt(i-1) == word2.charAt(j-1)){
                    dp[i][j] = dp[i-1][j-1];
                } else {
                    dp[i][j] = Math.min(dp[i-1][j]+1, Math.min(dp[i-1][j-1] +1 , dp[i][j-1]+1));
                }

            }
            
        }

        return dp[m][n];
        
    }
}
