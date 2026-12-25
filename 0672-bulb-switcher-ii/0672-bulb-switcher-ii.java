class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n, 6);

        HashSet<String> set = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {

            int count = Integer.bitCount(mask);

            if (count > presses || (presses - count) % 2 != 0)
                continue;

            StringBuilder s = new StringBuilder();

            for (int i = 0; i < n; i++) {

                int bulb = 1; // Initially ON

                if ((mask & 1) != 0)
                    bulb ^= 1;

                if ((mask & 2) != 0 && i % 2 == 1)
                    bulb ^= 1;

                if ((mask & 4) != 0 && i % 2 == 0)
                    bulb ^= 1;

                if ((mask & 8) != 0 && i % 3 == 0)
                    bulb ^= 1;

                s.append(bulb);
            }

            set.add(s.toString());
        }

        return set.size();

    }
}