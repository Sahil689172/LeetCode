
class Solution {
    public boolean backspaceCompare(String s, String t) {
        String news = "";
        String newt = "";

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != '#') {
                news += s.charAt(i);
            }
            else if (news.length() > 0) {
                news = news.substring(0, news.length() - 1);
            }
        }

        for (int j = 0; j < t.length(); j++) {
            if (t.charAt(j) != '#') {
                newt += t.charAt(j);
            }
            else if (newt.length() > 0) {
                newt = newt.substring(0, newt.length() - 1);
            }
        }

        return news.equals(newt);
    }
}
