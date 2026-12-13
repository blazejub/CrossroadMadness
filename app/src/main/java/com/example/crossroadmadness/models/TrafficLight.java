
package com.example.crossroadmadness.models;

public class TrafficLight {

    public enum LightState {
        RED,
        YELLOW,
        GREEN
    }
    private LightState state;
    public TrafficLight(LightState state) {
        this.state = state;
    }
    public LightState getState() {
        return state;
    }
    public void setState(LightState state) {
        this.state = state;
    }
}
