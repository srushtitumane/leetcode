class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<arr1.length; i++)
        {
            map.put(arr1[i], map.getOrDefault(arr1[i],0)+1);
        }

        int[] arr = new int[arr1.length];
        int idx = 0;
        for(int i=0; i<arr2.length; i++)
        {
            while(map.containsKey(arr2[i]))
            {
                arr[idx] = arr2[i];
                map.put(arr2[i], map.get(arr2[i])-1);
                if(map.get(arr2[i])==0) map.remove(arr2[i]);
                idx++; 
            }
        }

        List<Integer> list = new ArrayList<>();
        for(Map.Entry<Integer, Integer> entry : map.entrySet())
        {
            int key = entry.getKey();
            int value = map.get(key);
            for(int j=0; j<value; j++)
                list.add(key);
        }

        Collections.sort(list);
        for(int num : list)
        {
            arr[idx] = num;
            idx++;
        }
        return arr;
    }
}