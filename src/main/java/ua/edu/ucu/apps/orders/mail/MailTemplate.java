package ua.edu.ucu.apps.orders.mail;

/** Strategy: how a letter of one kind is written for a given client. */
public interface MailTemplate {
    Mail create(Client client);

    /** Chooses a greeting based on the client's age. */
    static String greeting(Client client) {
        if (client.getAge() < 18) {
            return "Hi " + client.getName() + "!";
        }
        String title = client.getSex() == Sex.MALE ? "Mr." : "Ms.";
        return "Dear " + title + " " + client.getName() + ",";
    }
}
