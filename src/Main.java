import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.view.MainWindow;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {

        // Main.java: v0.6 menyerahkan MANAGER ke MainWindow (bukan list-nya)
CharacterManager manager = new CharacterManager();
manager.addCharacter(new Character("Arjuna", CharacterType.WARRIOR, 5));
manager.addCharacter(new Character("Merlin", CharacterType.MAGE, 3));
manager.addCharacter(new Character("Athena", CharacterType.ARCHER, 4));

SwingUtilities.invokeLater(() -> {
    MainWindow window = new MainWindow(manager);   // <-- BERUBAH: manager, bukan getAllCharacters()
    window.setVisible(true);
});
    }
}