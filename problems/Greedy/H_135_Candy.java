
class Solution {
    public int candy(int[] ratings) {

        int n = ratings.length;
        if (n == 0) return 0;

        int sum = 1;
        int i = 1;

        while (i < n) {

            if (ratings[i] == ratings[i - 1]) {
                sum+=1;
                i++;
                continue;
            }

            int up = 1;
            while (i < n && ratings[i] > ratings[i - 1]) {
                up+=1;
                sum += up;
                i++;
            }

            int down = 1;
            while (i < n && ratings[i] < ratings[i - 1]) {

                sum += down;
                down+=1;
                i++;
            }

            if(down>up) sum+= down-up;
        }

        return sum;
    }
}
