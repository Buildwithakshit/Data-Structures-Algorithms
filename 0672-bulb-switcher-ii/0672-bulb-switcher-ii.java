class Solution {
    public int flipLights(int a,int b) {
        if(b==0)return 1;
        if(a==1)return 2;
        if(a==2)return b==1?3:4;
        if(b==1)return 4;
        if(b==2)return 7;
        return 8;
    }
}