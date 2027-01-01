
class Solution {
    public char findTheDifference(String s, String t) {
       char[] chars = s.toCharArray();
       char[] chars1 = t.toCharArray();

       Arrays.sort(chars);
       Arrays.sort(chars1);

       int i = 0;
       int j = 0;

       while (j != t.length() && i < s.length()) {
           if (chars[i] == chars1[j]) {
               i++;
               j++;
           }
           else {
               break;
           }
       }

       return chars1[j];
    }
}
