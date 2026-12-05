class Solution {
    public String resultingString(String s) {

        StringBuilder st = new StringBuilder();

        for (char ch : s.toCharArray()) {

            int n = st.length();

            if (n > 0) {
                char last = st.charAt(n - 1);

                int diff = Math.abs(ch - last);

               
                if (diff == 1 || diff == 25) {
                    st.deleteCharAt(n - 1);
                    continue;
                }
            }

            st.append(ch);
        }

        return st.toString();
    }
}