package StudyOpedia;

import java.util.LinkedHashMap;

public class IntToRoman {
    public static String intToRoman(int num) {
        LinkedHashMap<Integer, String> r = new LinkedHashMap<>();
        r.put(1000, "M");
        r.put(900, "CM");
        r.put(500, "D");
        r.put(400, "CD");
        r.put(100, "C");
        r.put(90, "XC");
        r.put(50, "L");
        r.put(40, "XL");
        r.put(10, "X");
        r.put(9, "IX");
        r.put(5, "V");
        r.put(4, "IV");
        r.put(1, "I");

        StringBuilder roman = new StringBuilder();

        for (Integer value : r.keySet()) {
            while (num >= value) {
                roman.append(r.get(value));
                num -= value;
            }
        }

        return roman.toString();
    }

    public static void main(String[] args) {
        System.out.println(intToRoman(300));
        System.out.println(intToRoman(58));
        System.out.println(intToRoman(3994));
    }
}
