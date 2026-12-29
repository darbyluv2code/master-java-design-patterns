package com.luv2code.designpatterns.structural.proxy;

/**
 * Role: Subject
 * Common interface for the real lesson player and its proxy.
 */
public interface LessonPlayer {

    void play(String lessonTitle, Student student);

}
