public class Main {
    public static void main(String args[]) {
        if (args.length >= 2) {
            String first = args[0];
            String second = args[1];

            int n;
            String str;

            try {
                n = Integer.parseInt(first);
                str = second;
            } catch (NumberFormatException e) {
                // If first is not a number, try if second is a number
                try {
                    n = Integer.parseInt(second);
                    str = first;
                } catch (NumberFormatException ex) {
                    System.err.println("Usage: java Main <number> <string> or java Main <string> <number>");
                    return;
                }
            }

            for (int i = 0; i < n; i++) {
                System.out.println(str);
            }
        } else {
            System.err.println("Usage: java Main <number> <string> or java Main <string> <number>");
        }
    }
}
