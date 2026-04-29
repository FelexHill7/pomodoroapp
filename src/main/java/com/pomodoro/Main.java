package com.pomodoro;

import com.pomodoro.model.PomodoroTimer;

public class Main 
{
    public static void main( String[] args ) {
        PomodoroTimer timer = new PomodoroTimer(1, 1); // 1 min work, 1 min break
        timer.start();
        for (int i = 0; i < 60; i++) timer.tick();

        System.out.println(timer.isWorkSession()); // false — should be on break now
        System.out.println(timer.getCycles());     // 1
    }
}
