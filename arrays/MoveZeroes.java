// LeetCode 283. Move Zeroes — two pointers, O(n)
public class MoveZeroes{public void moveZeroes(int[] nums){int p=0;for(int n:nums)if(n!=0)nums[p++]=n;while(p<nums.length)nums[p++]=0;}}
