
class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder(s);

        for (int i = 0; i < sb.length() - 1; ) {

            int diff = Math.abs(sb.charAt(i) - sb.charAt(i + 1));

            if (diff == 1 || diff == 25) {
                sb.delete(i, i + 2);

                if (i > 0) {
                    i--;
                }
            }
            else {
                i++;
            }
        }

        return sb.toString();
    }
}
