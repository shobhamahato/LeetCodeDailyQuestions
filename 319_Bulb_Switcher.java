/*
There are n bulbs that are initially off. You first turn on all the bulbs, then you turn off every second bulb.

On the third round, you toggle every third bulb (turning on if it's off or turning off if it's on). For the ith round, you toggle every i bulb. For the nth round, you only toggle the last bulb.

Return the number of bulbs that are on after n rounds.

 

Example 1:


Input: n = 3
Output: 1
Explanation: At first, the three bulbs are [off, off, off].
After the first round, the three bulbs are [on, on, on].
After the second round, the three bulbs are [on, off, on].
After the third round, the three bulbs are [on, off, off]. 
So you should return 1 because there is only one bulb is on.
Example 2:

Input: n = 0
Output: 0
Example 3:

Input: n = 1
Output: 1
 Constraints:

0 <= n <= 109
*/
/*
class Solution {
    public int check(int c){
        int c1=0;
        if(c%2!=0){
           c1++;
        }
        return c1;
    }
    public int bulbSwitch(int n) {
        int ans=0;
        if(n==0){
            return 0;
        }
        if(n==1){
            return 1;
        }
        for(int i=1;i<=n;i++){//i=1
            int c=0;
            for(int j=1;j<=i;j++){//j=1  1<=1
                if(i%j==0){//1%1==0
                    c++;//1
                }
            }
            ans+=check(c);
        }

        return ans;
    }
}

this is one approach
*/

class Solution {
    public int bulbSwitch(int n) {
        int ans = 0;
        for (int i = 1; i * i <= n; i++) {
            ans++;
        }

        return ans;
    }
}
