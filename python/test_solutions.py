import unittest
from solutions import *
class TestDSA(unittest.TestCase):
    def test_two_sum(self): self.assertEqual(two_sum([2,7,11,15], 9), [0,1])
    def test_kadane(self): self.assertEqual(kadane([-2,1,-3,4,-1,2,1,-5,4]), 6)
    def test_anagram(self): self.assertTrue(valid_anagram("anagram","nagaram")); self.assertFalse(valid_anagram("rat","car"))
    def test_stairs(self): self.assertEqual(climbing_stairs(5), 8)
    def test_robber(self): self.assertEqual(house_robber([2,7,9,3,1]), 12)
if __name__ == "__main__": unittest.main()
