package Main;
import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class NPC extends Creature implements Serializable {
    @Serial
    private static final long serialVersionUID = 14163L;

String source;

int challengeRating;

HashMap<String, NPC> NPCList = new  HashMap<String, NPC>();


// }<>----{CONSTRUCTOR}----<>{
// Standard NPC: No class levels, death saves, or catchphrases.
public NPC(String name, String source, String creatureType, int challengeRating, int maxHP, int AC){
    super(name, maxHP, AC);
    this.source = source;
    this.challengeRating = challengeRating;
}
// }<>----{CONSTRUCTOR}----<>{
// NPC with one class and a level.
public NPC(String name, String source, String creatureType, int challengeRating, String playClass, int level, int maxHP, int AC){
    super(name, playClass, level, maxHP, AC);
    this.source = source;
    this.challengeRating = challengeRating;

}

// }<>----{CONSTRUCTOR}----<>{
// NPC multiclassed once (has two playClasses)
public NPC(String name, String source, String creatureType, int challengeRating, String playClass, int level, String playClass2, int level2,
           int maxHP, int AC){
    super(name, playClass, level, playClass2, level2, maxHP, AC);
    this.source = source;
    this.challengeRating = challengeRating;


}


}
