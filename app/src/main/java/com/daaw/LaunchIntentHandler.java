package com.daaw;

/**
 * Glue for the one field of 1.2.252's LaunchIntentHandler that the visualizer engine reads.
 * In 1.2.252, {@code o} is true only between 24 Dec 2017 and 4 Jan 2018 (LaunchIntentHandler.J()),
 * which turns on the seasonal "Year" shape and snowflake/year2018 particle images. That window is over,
 * so it is always false, exactly as it is in the real app today.
 */
public final class LaunchIntentHandler {
    public static volatile boolean o;

    private LaunchIntentHandler() {
    }
}
