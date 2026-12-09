class Solution {
    public int findComplement(int num) {
         long mark=1;
        while(mark<=num)
        {
            mark<<=1;
        }
        return (int)(mark-1)^(num);
    }
}