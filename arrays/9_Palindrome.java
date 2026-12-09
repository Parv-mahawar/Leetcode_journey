class Solution 
{
public boolean isPalindrome(int x) 
{
    if(x<0)
    {
        return false;
    }
    int rev = 0;
    int dup = x;
    int ld = 0;
    while(dup!=0)
    {
        ld = dup%10;
        rev = (rev*10) + ld;
        dup=dup/10;
    }
    dup=x;
    return rev==dup;
}
}