
package com.phishingdetection.models;

public class EmailMessage {

    private String sender;
    private String subject;
    private String body;

    public EmailMessage(String sender, String subject, String body) {
        this.sender = sender;
        this.subject = subject;
        this.body = body;
    }

    public String getSender() {
        return sender;
    }

    public String getSubject() {
        return subject;
    }

    public String getBody() {
        return body;
    }
}
