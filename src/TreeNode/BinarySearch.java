package TreeNode;

public class BinarySearch {

    int findFirst(int[] nums, int target){
        int start=0,end=nums.length-1,mid,result=-1;

        while(start<=end){
            mid=start+(end-start)/2;
            if(nums[mid]==target){
                result=mid;
                end=mid-1;
            }else if(nums[mid]>target){
                end=mid-1;
            }else{
                start=mid+1;
            }
        }
        return result;
    }
    int findLast(int[] nums, int target){
        int start=0,end=nums.length-1,mid,result=-1;
        while(start<=end){
            mid=start+ (end-start)/2;
            if(nums[mid]==target){
                result=mid;
                start=mid+1;
            }else if(nums[mid]>target){
                end=mid-1;
            }else{
                start=mid+1;
            }
        }
        return result;
    }

    // or combined:
    int[] searchRange(int[] nums, int target){
        return new int[]{findFirst(nums,target), findLast(nums,target)};
    }

    public int search(int[] nums, int target){
        int left=0,right= nums.length-1;
        while(left<=right){

            int mid=left+ (right-left)/2;
            if(target==nums[mid]){
                return mid;
            }
            if(nums[left]<=nums[mid]){
                if (target>=nums[left] && target<nums[mid]){
                    right=mid-1;
                }else{
                    left=mid+1;
                }
            }else{
                if(target > nums[mid] && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }
}
