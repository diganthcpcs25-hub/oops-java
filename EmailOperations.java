import java.util.Scanner;

class EmailOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.println("Length: " + email.length());

        int pos = email.indexOf("@");
        String username = email.substring(0, pos);
        String domain = email.substring(pos + 1);

        System.out.println("Username: " + username);
        System.out.println("Domain: " + domain);

        if (domain.equals("bmsce.ac.in"))
            System.out.println("Belongs to BMSCE");
        else
            System.out.println("Not a BMSCE Email");

        email = email.toLowerCase();
        System.out.println("Lowercase: " + email);

        System.out.print("Enter Prefix: ");
        String prefix = sc.nextLine();

        if (email.startsWith(prefix))
            System.out.println("Prefix Matched");
        else
            System.out.println("Prefix Not Matched");

        if (email.endsWith("bmsce.ac.in"))
            System.out.println("Valid Domain");
        else
            System.out.println("Invalid Domain");

        String updated = email.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("Updated Email: " + updated);

        if (email.contains("cse"))
            System.out.println("Contains cse");
        else
            System.out.println("Does not contain cse");

        email = email.trim();
        System.out.println("Trimmed Email: " + email);

        System.out.print("Enter Another Email: ");
        String email2 = sc.nextLine().trim();

        if (email.equalsIgnoreCase(email2))
            System.out.println("Both Emails are Same");
        else
            System.out.println("Emails are Different");
    }
}