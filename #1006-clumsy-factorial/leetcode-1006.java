class Solution {
    public int clumsy(int n) {
        Stack<Integer> stck = new Stack<>();
        int tmp = n;
        int count = 0;

        for (int num = n - 1; num > 0; num --){
            if (count == 0){
                tmp *= num;
            }
            
            else if (count == 1){
                tmp /= num;
            }

            else if (count == 2){
                stck.push (num);
            }
            
            else if (count == 3){
                stck.push (tmp);
                tmp = -num;
            }

            count ++;
            count %= 4;
        }

        while (!stck.isEmpty()){
            tmp += stck.pop();
        }

        return tmp;
    }
}