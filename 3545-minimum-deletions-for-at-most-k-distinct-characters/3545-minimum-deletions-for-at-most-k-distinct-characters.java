class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>(map.values());

        int count = 0;

        while (pq.size() > k) {
            count += pq.poll();
        }
        return count;

        
    }
}