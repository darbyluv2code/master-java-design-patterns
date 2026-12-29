package com.luv2code.designpatterns.structural.proxy;

/**
 * Role: Client
 *
 * Plays a lesson for two students through the LessonPlayer interface.
 * The proxy decides which calls reach the real player.
 */
public class MainApp {

    public static void main(String[] args) {

        // The client works with the interface, and calls the proxy
        LessonPlayer lessonPlayer = new LessonAccessProxy();

        Student mia = new Student("mia@luv2code.com", true);
        Student sunil = new Student("sunil@luv2code.com", false);

        String lessonTitle = "Proxy Design Pattern";

        System.out.println("=== Enrolled student ===");
        lessonPlayer.play(lessonTitle, mia);

        System.out.println();

        System.out.println("=== Student not enrolled ===");
        lessonPlayer.play(lessonTitle, sunil);

        System.out.println();

        System.out.println("=== Free preview, student not enrolled ===");
        lessonPlayer.play("Course Introduction", sunil);
    }

}
