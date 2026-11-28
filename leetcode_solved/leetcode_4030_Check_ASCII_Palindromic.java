// Runtime 2 ms Beats 92.89% 
// Memory 44.00 MB Beats 86.83%
// .
// T:O(nlogn), S:O(max(logn))
// 
class Solution {
    public boolean isPalindromic(String s) {
        // 如果是奇数长度，先校验中间的字母
        if (s.length() % 2 == 1) {
            char c1 = s.charAt(s.length() / 2);
            StringBuilder sb1 = convert(c1);
            if (!sb1.toString().equals(sb1.reverse().toString())) {
                return false;
            }
        }

        for (int i = 0; i < s.length() / 2; i++) {
            char c1 = s.charAt(i), c2 = s.charAt(s.length() - 1 - i);
            if (!convert(c1).toString().equals(convert(c2).reverse().toString())) {
                return false;
            }
        }

        return true;
    }

    private StringBuilder convert(int val) {
        StringBuilder ret = new StringBuilder();
        while (val > 0) {
            ret.append(val % 2);
            val /= 2;
        }
        if (ret.length() < 8) {
            ret.append("0".repeat(Math.max(0, 8 - ret.length())));
        }

        return ret;
    }
}
