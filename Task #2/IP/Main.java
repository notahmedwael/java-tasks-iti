public class Main {

    // IPv4 regex: matches 0–255 in each octet
    private static final String IPV4_REGEX =
        "^((25[0-5]|2[0-4]\\d|1\\d{2}|[1-9]?\\d)\\.){3}"
      + "(25[0-5]|2[0-4]\\d|1\\d{2}|[1-9]?\\d)$";

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Usage: java Main <ip-address>");
            return;
        }

        String ip = args[0].trim();

        if (ip.matches(IPV4_REGEX)) {
            System.out.println(ip + " is a valid IPv4 address.");

            // Split using escaped dot "\\."
            String[] octets = ip.split("\\.");
            for (int i = 0; i < octets.length; i++) {
                System.out.println("Octet " + (i + 1) + ": " + octets[i]);
            }


        } else {
            System.out.println(ip + " is NOT a valid IPv4 address.");
        }
    }
}
