public class LightCommand implements Command {
    private Room room;

    public LightCommand(Room room) {
        this.room = room;
    }

    public void execute() {
        room.switchLight();
    }
}
