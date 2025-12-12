public class StringUtils {
    public static String betterString(String s1, String s2, StringCompare compareTwo) {
        return compareTwo.compare(s1, s2) ? s1 : s2; // If true return S1, else return S2
    }
}
