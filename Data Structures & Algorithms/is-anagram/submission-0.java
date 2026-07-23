class Solution {
    public boolean isAnagram(String s, String t) {
if(s.length()!=t.length()){
    return false;
}
char[] sp=s.toCharArray();
char[] tp=t.toCharArray();
Arrays.sort(sp);
Arrays.sort(tp);
return Arrays.equals(sp,tp);
    }
}
