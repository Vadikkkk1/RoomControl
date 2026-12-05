public class TurnOffCommand implements Command {
    private Room room;

    public TurnOffCommand(Room room) {
        this.room = room;
    }

    public void execute() {
        room.setLight(false);
        room.setBlinds(true);
    }
}
