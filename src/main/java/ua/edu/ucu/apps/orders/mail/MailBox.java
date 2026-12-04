package ua.edu.ucu.apps.orders.mail;

import java.util.ArrayDeque;
import java.util.Queue;

/** Collects letters and sends them in the order they were added. */
public class MailBox {
    private final MailTemplates templates;
    private final MailSender sender;
    private final Queue<MailInfo> pending = new ArrayDeque<>();

    public MailBox(MailTemplates templates, MailSender sender) {
        this.templates = templates;
        this.sender = sender;
    }

    public synchronized void addMailInfo(MailInfo info) {
        pending.add(info);
    }

    public synchronized int size() {
        return pending.size();
    }

    /** Sends everything and empties the box. Returns how many letters were sent. */
    public synchronized int sendAll() {
        int sent = 0;
        while (!pending.isEmpty()) {
            sender.send(templates.create(pending.element()));
            pending.remove();
            sent++;
        }
        return sent;
    }
}
