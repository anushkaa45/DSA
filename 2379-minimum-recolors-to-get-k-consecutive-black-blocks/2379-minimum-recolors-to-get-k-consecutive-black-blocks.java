class Solution {
    public int minimumRecolors(String blocks, int k) {
        int count = 0;
        int n = blocks.length();
        int minCount = 0;

        for(int i = 0; i < k; i++){
            if(blocks.charAt(i) == 'W'){
                count++;
            }
        }

        minCount = count;

        for(int j = k; j < blocks.length(); j++){


            if(blocks.charAt(j - k) == 'W'){
                count--;
            }

             if(blocks.charAt(j) == 'W'){
                count++;
            }

            minCount = Math.min(minCount, count);
        }
        return minCount;
    }
}