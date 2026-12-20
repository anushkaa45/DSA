class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int n = arr.length;
        int sum = 0;
        int count = 0;
        int avg = 0;

        for(int i = 0; i < k; i++){
            sum += arr[i];
        }

        avg = sum / k;

        if(avg >= threshold){
            count++;
        }

        for(int j = k; j < n; j++){
            sum += arr[j] - arr[j - k];

            avg = sum / k;

            if(avg >= threshold){
            count++;
            }
        }
        return count;
    }
}