public class LC35 {

    public static int searchInsert(int[] nums, int target) {
        int s=0,e=nums.length-1;
        int mid=s;
        while(s<=e){
            mid=(s+e)/2;

            if(target==nums[mid])
                return mid;
            else if(target<nums[mid])
                e=mid-1;
            else
            s=mid+1;
        }

        return e+1;
    }
    public static void main(String[] args) {
        int[] nums = new int[]{-1, 0, 3, 5, 9, 12};
        System.out.println(searchInsert(nums,9));
        System.out.println(searchInsert(nums, 2));

    }
}

