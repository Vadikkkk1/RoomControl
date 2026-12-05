public class TurnOnCommand implements Command {
    private Room room;

    public TurnOnCommand(Room room) {
        this.room = room;
    }

    public void execute() {
        room.setLight(true);
        room.setBlinds(false);
    }
}
