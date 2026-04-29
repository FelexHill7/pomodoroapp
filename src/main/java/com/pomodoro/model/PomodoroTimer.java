package com.pomodoro.model;

public class PomodoroTimer {

    // Default durations: 25 minutes work, 5 minutes break
    private static final int DEFAULT_WORK_DURATION  = 25 * 60; // 1500 seconds
    private static final int DEFAULT_BREAK_DURATION =  5 * 60; //  300 seconds

    // State variables
    private int workDuration;
    private int breakDuration;
    private int timeRemaining; // in seconds
    private int cycles;
    private boolean isRunning;
    private boolean isWorkSession;

    // Default constructor
    public PomodoroTimer() {
        this.workDuration  = DEFAULT_WORK_DURATION;
        this.breakDuration = DEFAULT_BREAK_DURATION;
        reset();
    }

    // Parameterized constructor
    public PomodoroTimer(int workMinutes, int breakMinutes) {
        this.workDuration  = workMinutes  * 60;
        this.breakDuration = breakMinutes * 60;
        reset();
    }

    // Core Methods
    public void start() {
        isRunning = true;
    }

    public void pause() {
        isRunning = false;
    }

    public void reset() {
        cycles        = 0;
        timeRemaining = workDuration;  // start with a full work session
        isRunning     = false;
        isWorkSession = true;          // always reset to work session
    }

    public void tick() {
        if (!isRunning || timeRemaining <= 0) return;  // note the !

        timeRemaining--;

        if (timeRemaining == 0) {
            isRunning = false;
            switchSession();
        }
    }

    private void switchSession() {
        if (isWorkSession) {
            cycles++;
            isWorkSession = false;
            timeRemaining = breakDuration;
        } else {
            isWorkSession = true;
            timeRemaining = workDuration;
        }
    }

    // Utility
    public String getFormattedTime() {
        int minutes = timeRemaining / 60;
        int seconds = timeRemaining % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    public double getProgress() {
        int total = isWorkSession ? workDuration : breakDuration;
        return total == 0 ? 0 : 1.0 - ((double) timeRemaining / total);
    }

    public boolean isFinished() {
        return timeRemaining == 0;
    }

    // Getters & Setters
    public int getTimeRemaining()  { return timeRemaining; }
    public int getCycles()         { return cycles; }
    public boolean isRunning()     { return isRunning; }
    public boolean isWorkSession() { return isWorkSession; }

    public void setWorkDuration(int minutes) {
        this.workDuration = minutes * 60;
        if (isWorkSession) timeRemaining = this.workDuration;
    }

    public void setBreakDuration(int minutes) {
        this.breakDuration = minutes * 60;
        if (!isWorkSession) timeRemaining = this.breakDuration;
    }
}