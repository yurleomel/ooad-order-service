package ua.edu.ucu.apps.orders.mail;

/** A birthday letter for a client. */
public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String body = MailTemplate.greeting(client) + "\n\nHappy birthday from the flower shop!";
        return new Mail(client.getEmail(), "Happy birthday!", body);
    }
}
