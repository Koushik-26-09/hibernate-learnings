package spring;

public class FigureToWords {
    public static String getWords(long amt) {
        String words = "";
        String units[] = {
            "", "one", "two", "three", "four", "five",
            "six", "seven", "eight", "nine", "ten",
            "eleven", "twelve", "thirteen", "fourteen", "fifteen",
            "sixteen", "seventeen", "eighteen", "nineteen"
        };
        String tens[] = {
            "", "", "twenty", "thirty", "forty", "fifty",
            "sixty", "seventy", "eighty", "ninety"
        };
        String varchar[] = { "crores", "lakhs", "thousands", "hundreds", "only" };
        long valInt[] = { 10000000L, 100000L, 1000L, 100L, 1L };

        for (int i = 0; i < varchar.length; i++) {
            int n = (int) (amt / valInt[i]);
            amt = amt % valInt[i];
            if (n > 0) {
                if (n > 19) {
                    words += tens[n / 10] + " " + units[n % 10] + " " + varchar[i] + " ";
                } else {
                    words += units[n] + " " + varchar[i] + " ";
                }
            }
        }
        return words.trim();
    }

    public static void main(String[] args) {
        System.out.println(getWords(457887L));
       
    }
}
