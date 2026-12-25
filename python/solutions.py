"""Python mirror of selected Java DSA solutions — same problems, Pythonic style."""
def two_sum(nums, target):
    seen = {}
    for i, n in enumerate(nums):
        if target - n in seen: return [seen[target - n], i]
        seen[n] = i
    return []
def kadane(nums):
    best = cur = nums[0]
    for n in nums[1:]: cur = max(n, cur + n); best = max(best, cur)
    return best
def valid_anagram(s, t):
    return sorted(s) == sorted(t)
def climbing_stairs(n):
    a, b = 1, 1
    for _ in range(n): a, b = b, a + b
    return a
def house_robber(nums):
    prev2 = prev1 = 0
    for n in nums: prev2, prev1 = prev1, max(prev1, prev2 + n)
    return prev1
