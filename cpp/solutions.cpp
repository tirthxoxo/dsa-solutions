// C++ mirror of selected Java DSA solutions.
#include <bits/stdc++.h>
using namespace std;
vector<int> twoSum(vector<int>& nums, int target) {
    unordered_map<int,int> seen;
    for (int i = 0; i < (int)nums.size(); i++) {
        auto it = seen.find(target - nums[i]);
        if (it != seen.end()) return {it->second, i};
        seen[nums[i]] = i;
    }
    return {};
}
int kadane(vector<int>& nums) {
    int best = nums[0], cur = nums[0];
    for (size_t i = 1; i < nums.size(); i++) { cur = max(nums[i], cur + nums[i]); best = max(best, cur); }
    return best;
}
int climbingStairs(int n) { int a = 1, b = 1; while (n--) { int t = a + b; a = b; b = t; } return a; }
int main() {
    vector<int> a = {2,7,11,15}; auto r = twoSum(a, 9);
    assert(r[0] == 0 && r[1] == 1);
    vector<int> b = {-2,1,-3,4,-1,2,1,-5,4}; assert(kadane(b) == 6);
    assert(climbingStairs(5) == 8);
    cout << "All C++ DSA tests passed" << endl;
    return 0;
}
