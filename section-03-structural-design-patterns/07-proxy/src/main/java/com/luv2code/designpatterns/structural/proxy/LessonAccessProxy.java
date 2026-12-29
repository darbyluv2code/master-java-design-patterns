package com.luv2code.designpatterns.structural.proxy;

import java.util.List;

/**
 * Role: Proxy
 * Controls access to the real lesson player.
 * Only enrolled students can play a lesson, except for free previews.
 */
public class LessonAccessProxy implements LessonPlayer {

    // The real player, created and controlled by the proxy
    private final LessonPlayer realPlayer = new VideoLessonPlayer();

    // Lessons that anyone can watch
    private final List<String> freePreviewLessons = List.of("Course Introduction");

    /**
     * Check access, then play the lesson only if access is allowed
     */
    @Override
    public void play(String lessonTitle, Student student) {

        System.out.println("[Access Proxy] Checking access: " + student.email());

        if (freePreviewLessons.contains(lessonTitle)) {
            System.out.println("[Access Proxy] Access granted: free preview");
            realPlayer.play(lessonTitle, student);
        } else if (student.enrolled()) {
            System.out.println("[Access Proxy] Access granted: enrolled");
            realPlayer.play(lessonTitle, student);
        } else {
            System.out.println("[Access Proxy] Access denied: not enrolled");
        }
    }

}
