package ua.edu.ucu.apps.orders.mail;

/** A letter about a gift chosen for the client's age. */
public class GiftMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String gift = client.getAge() < 18 ? "chocolates" : "wine";
        String body = MailTemplate.greeting(client) + "\n\nWe have a gift for you: " + gift + ".";
        return new Mail(client.getEmail(), "A gift for you", body);
    }
}
