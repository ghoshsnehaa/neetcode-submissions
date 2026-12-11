class Solution {
    public int countCharacters(String[] words, String chars) {
        // Step 1: Count available frequencies of each letter in 'chars'
        int[] charCount = new int[26];
        for (char c : chars.toCharArray()) {
            charCount[c - 'a']++;
        }

        int totalLength = 0;

        // Step 2: Check each word independently
        for (String word : words) {
            // Optimization: A word longer than 'chars' can never be formed
            if (word.length() > chars.length()) {
                continue;
            }

            int[] wordCount = new int[26];
            boolean canForm = true;

            for (char c : word.toCharArray()) {
                int index = c - 'a';
                wordCount[index]++;

                // If this word needs more of letter 'c' than 'chars' has, stop checking
                if (wordCount[index] > charCount[index]) {
                    canForm = false;
                    break;
                }
            }

            if (canForm) {
                totalLength += word.length();
            }
        }

        return totalLength;
    }
}
