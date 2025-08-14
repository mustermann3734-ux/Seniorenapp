package modell;
import java.util.ArrayList;
import java.util.List;

public class Chat {
    private List<String> nachrichten = new ArrayList<>();

    public void sendeNachricht(String text) {
        nachrichten.add(text);
    }

    public List<String> getNachrichten() {
        return nachrichten;
    }
}
