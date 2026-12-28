class Solution {
    public List<Integer> findAnagrams(String s, String p) {

        List<Integer> l1 = new ArrayList<>();

        if (p.length() > s.length()) return l1;

        HashMap<Character, Integer> h1 = new HashMap<>();

        for (char i : p.toCharArray()) {
            h1.put(i, h1.getOrDefault(i, 0) + 1);
        }

        int l = 0;
        HashMap<Character, Integer> h2 = new HashMap<>();

        for (int r = 0; r < s.length(); r++) {

            char ch = s.charAt(r);

            h2.put(ch, h2.getOrDefault(ch, 0) + 1);

            if (r - l + 1 == p.length()) {

                if (h1.equals(h2)) {
                    l1.add(l);
                }

                char c = s.charAt(l);

                h2.put(c, h2.get(c) - 1);

                if (h2.get(c) == 0) {
                    h2.remove(c);
                }

                l++;
            }
        }

        return l1;
    }
}