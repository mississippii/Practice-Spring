package org.example.notification;

import org.example.model.Enrollment;

public interface Notifier {

    void send(Enrollment enrollment);
}
