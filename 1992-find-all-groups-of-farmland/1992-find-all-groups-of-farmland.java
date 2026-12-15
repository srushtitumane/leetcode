class Solution {
    public int[][] findFarmland(int[][] land) {
        List<int[]> list=new ArrayList<>();
        for(int i=0;i<land.length;i++){
            for(int j=0;j<land[0].length;j++){
                if(land[i][j]==1){
                    int r=i;
                    int c=j;
                    while(r+1<land.length && land[r+1][j]==1)
                        r++;
                    while(c+1<land[0].length && land[i][c+1]==1)
                        c++;
                    list.add(new int[]{i,j,r,c});
                    for(int x=i;x<=r;x++){
                        for(int y=j;y<=c;y++){
                            land[x][y]=0;
                        }
                    } 

                }
            }
        }
        return list.toArray(new int[list.size()][]);
        
    }
}