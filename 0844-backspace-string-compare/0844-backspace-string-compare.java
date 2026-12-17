
class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> m = new Stack<>();
        Stack<Character> n = new Stack<>();

        for (int i=0;i<s.length();i++){
            if (s.charAt(i) == '#') {
                if (!m.isEmpty()) {
                    m.pop();
                }
            } else {
                m.push(s.charAt(i));
            }
        }

        for (int i=0;i<t.length();i++){
            if (t.charAt(i) == '#') {
                if (!n.isEmpty()) {
                    n.pop();
                }
            } else {
                n.push(t.charAt(i));
            }
        }

        StringBuilder sb1= new StringBuilder();
        StringBuilder sb2 =new StringBuilder();

        while (!m.isEmpty()) {
            sb1.append(m.pop());
        }

        while (!n.isEmpty()) {
            sb2.append(n.pop());
        }

        return sb1.toString().equals(sb2.toString());


    }
}
