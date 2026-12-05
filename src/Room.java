public class Room {
    private boolean lightOn;
    private boolean blindsClosed;

    public void setLight(boolean on) {
        lightOn = on;
    }

    public void setBlinds(boolean closed) {
        blindsClosed = closed;
    }

    public void switchLight() {
        lightOn = !lightOn;
    }

    public void switchBlinds() {
        blindsClosed = !blindsClosed;
    }

    public boolean isLightOn() {
        return lightOn;
    }

    public boolean isBlindsClosed() {
        return blindsClosed;
    }
}
