class Solution {
    public boolean isVowel(char ch){
        if(ch=='a' || ch=='e'|| ch=='i' || ch=='o' || ch=='u'||
        ch=='A' || ch=='E'|| ch=='I' || ch=='O' || ch=='U') return true;
        return false;
    }
    public String reverseVowels(String s) {
        StringBuilder sb = new StringBuilder(s);
        int low=0;
        int high=sb.length()-1;
        while(low<high){
            char first = sb.charAt(low);
            char last = sb.charAt(high);
            if(!isVowel(first)) low++;
            if(!isVowel(last)) high--;
            if(isVowel(first) && isVowel(last)){
                char temp= first;
                sb.setCharAt(low, last);
                sb.setCharAt(high, temp);
                low++;
                high--;
            }
        }
        return sb.toString();
    }
}