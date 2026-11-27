import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        final String VALID_DOMAIN = "bmsce.ac.in";

        System.out.print("Enter student email: ");
        String raw = sc.nextLine();

        String email = raw.trim();

        // Check whether @ exists
        int at = email.indexOf("@");

        if (at == -1 || at != email.lastIndexOf("@")) {
            System.out.println("Invalid email: @ missing or multiple @ found");
            sc.close();
            return;
        }

        // 1. Length of email
        System.out.println("1. Length: " + email.length());

        // 2. Extract username
        String username = email.substring(0, at);
        System.out.println("2. Username: " + username);

        // 3. Extract and compare domain
        String domain = email.substring(at + 1);
        System.out.println("3. Domain: " + domain);

        if (domain.equalsIgnoreCase(VALID_DOMAIN))
            System.out.println("Email belongs to the institution");
        else
            System.out.println("Email does not belong to the institution");

        // 4. Convert to lowercase
        String lower = email.toLowerCase();
        System.out.println("4. Lowercase: " + lower);

        // 5. Check prefix
        System.out.print("Enter prefix to check: ");
        String prefix = sc.nextLine().trim();

        if (lower.startsWith(prefix.toLowerCase()))
            System.out.println("5. Email starts with " + prefix);
        else
            System.out.println("5. Email does not start with " + prefix);

        // 6. Check ending domain
        System.out.println("6. Ends with valid domain: "
                + lower.endsWith(VALID_DOMAIN));

        // 7. Replace domain
        String updated = lower.replace(VALID_DOMAIN,
                "cse." + VALID_DOMAIN);
        System.out.println("7. Updated email: " + updated);

        // 8. Check whether email contains a sequence
        System.out.print("Enter a sequence to search: ");
        String seq = sc.nextLine().trim();

        if (lower.contains(seq.toLowerCase()))
            System.out.println("8. Email contains " + seq);
        else
            System.out.println("8. Email does not contain " + seq);

        // 9. Trim leading and trailing spaces
        System.out.println("9. Before trim: [" + raw + "] Length: "
                + raw.length());
        System.out.println("   After trim: [" + email + "] Length: "
                + email.length());

        // 10. Compare two email addresses
        System.out.print("Enter another email to compare: ");
        String other = sc.nextLine().trim();

        if (email.equalsIgnoreCase(other))
            System.out.println("10. Both emails are identical");
        else
            System.out.println("10. Both emails are different");

        sc.close();
    }
}
