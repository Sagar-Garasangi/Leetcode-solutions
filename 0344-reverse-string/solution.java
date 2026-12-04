class Solution {
    public void reverseString(char[] s) {
        reverse(s, 0, s.length - 1);
    }

    public void reverse(char[] s, int l, int r) {
        int len=s.length;

        if(len%2!=0 && l==r){
            return;
        }
        if(len%2==0 && l>=r){
            return;
        }
        char temp=s[l];
        s[l]=s[r];
        s[r]=temp;
        l++;
        r--;
    reverse(s,l,r);
    }
}
