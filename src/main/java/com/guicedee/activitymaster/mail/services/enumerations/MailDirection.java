package com.guicedee.activitymaster.mail.services.enumerations;

/**
 * The direction of a mail event relative to the owning mailbox.
 */
public enum MailDirection {
    /** A message received into the mailbox. */
    Inbound,
    /** A message sent from the mailbox. */
    Outbound
}
