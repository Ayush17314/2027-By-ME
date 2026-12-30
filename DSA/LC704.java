public class LC704 {
    public static int search(int[] nums, int target) {
        int l=0, h= nums.length-1;

        while(l<=h){
        int mid= l+(h-l)/2;
        if(target== nums[mid])
            return mid;
        if(target < nums[mid])
            h=mid-1;
        else 
            l= mid+1;
            
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] nums = new int[]{-1, 0, 3, 5, 9, 12};
        System.out.println(search(nums,9));
    }
}

