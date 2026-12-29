package com.luv2code.designpatterns.structural.proxy;

/**
 * Role: Real Subject
 * Plays the video lesson. Knows nothing about enrollment.
 */
public class VideoLessonPlayer implements LessonPlayer {

    @Override
    public void play(String lessonTitle, Student student) {
        System.out.println("[Video Player] Playing: " + lessonTitle
                + " | Student: " + student.email());
    }

}
