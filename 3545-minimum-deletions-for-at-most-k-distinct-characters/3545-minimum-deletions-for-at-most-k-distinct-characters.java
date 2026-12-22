class Solution {
    public int minDeletion(String s, int k) {

HashMap <Character, Integer> map = new HashMap<>();
for(char ch : s.toCharArray()){
if (!map.containsKey(ch)){
map.put(ch, 1);}
else{
map.put(ch, map.get(ch)+1);
}
}
ArrayList<Integer> freq = new ArrayList<>(map.values());
Collections.sort(freq);
int d = freq.size() -k;
int deletions =0;
if(d<=0){return 0;
} 

for(int i=0; i<d; i++){


deletions += freq.get(i);
}
return deletions;
    }
}