import controller.CharacterController;
import model.CharacterManager;
import view.CharacterView;
import javax.swing.*;

public class DnDCharacterGenerator {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CharacterManager model = new CharacterManager();
            CharacterView view = new CharacterView();
            CharacterController controller = new CharacterController(model, view);
            view.setVisible(true);
        });
    }
}
