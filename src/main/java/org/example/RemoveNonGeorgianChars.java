package org.example;
    public class RemoveNonGeorgianChars {
        public String removeNonGeorgianChars(String input) {
            String result = "";
            for (int i = 0; i < input.length(); i++) {
                char c = input.charAt(i);
                if (c >= 'ა' && c <= 'ჰ') {
                    result = result + c;
                }
            }
            return result;
        }
    }

