class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int [] freq = new int [101];

        for (int i=0;i<bulbs.size();i++){
            freq[bulbs.get(i)]++;
        }
        List<Integer> list = new ArrayList<>();
        
        for (int i=0;i<freq.length;i++){
            if(freq[i]>0){
                if(freq[i]%2!=0){
                    list.add(i);
                }
            }
        }
        return list;
    }
}