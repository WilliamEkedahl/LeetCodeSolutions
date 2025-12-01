//merge sort
class Solution {
    public static int[] sortArray(int[] nums) { //int[] return type the sorted list
        if (nums.length < 2){
            return nums;
        }

        int arrayLength = nums.length;
        int middlePoint = arrayLength/2;

        int[] numsFirstPart = new int[middlePoint];
        int[] numsSecondPart = new int[arrayLength - middlePoint];

        for (int i = 0; i < middlePoint; i++){
            numsFirstPart[i] = nums[i];
        }

        for (int i = middlePoint; i < arrayLength; i++){
            numsSecondPart[i - middlePoint] = nums[i]; //the new array that we declared index i will have the same value as index i in the method input array
        }  // for example i 5 -5 = 0,  = 1 etc



        numsFirstPart = sortArray(numsFirstPart);
        numsSecondPart = sortArray(numsSecondPart);
        return merge(numsFirstPart, numsSecondPart, nums);
    }

    public static int[] merge(int[] numsFirstPart, int[] numsSecondPart, int[] nums) {
        int leftSize = numsFirstPart.length; //left side size
        int rightSize = numsSecondPart.length; // right side size
        int i = 0, j = 0, k = 0; //for looping through and merging the arrays // i iterator for FirstPart, j for secoundPart and k for nums

        //time to do the sorting :)
        while ((i < leftSize) && (j < rightSize)) { //while both of the arrays still contain elements
            if (numsFirstPart[i] < numsSecondPart[j]) {
                nums[k] = numsFirstPart[i];
                i++;
            } else {
                nums[k] = numsSecondPart[j];
                j++;
            }
            k++;
        }

        while (i < leftSize) {
            nums[k] = numsFirstPart[i];
            i++;
            k++;
        }

        while (j < rightSize) {
            nums[k] = numsSecondPart[j];
            j++;
            k++;
        }
        return nums;
    }
}