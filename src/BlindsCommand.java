public class BlindsCommand implements Command {
    private Room room;

    public BlindsCommand(Room room) {
        this.room = room;
    }

    public void execute() {
        room.switchBlinds();
    }
}
