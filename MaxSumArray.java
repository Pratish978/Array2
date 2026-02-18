public class MaxSumArray{
    public static void maxSubarraySum(int num[]) {
    int maxSum = Integer.MIN_VALUE; 

    for (int i = 0; i < num.length; i++) { // Start
        for (int j = i; j < num.length; j++) { // End
            int currSum = 0; 
            
            for (int k = i; k <= j; k++) { 
                currSum += num[k];
            }
            
            System.out.println(currSum);
            if (maxSum < currSum) {
                maxSum = currSum;
            }
        }
    }
    System.out.println("Maximum Sum = " + maxSum);
}

public static void main(String[] args) {
    int num[]={2,4,6,8,10,};

    maxSubarraySum(num);
}
}