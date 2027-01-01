package ci553.happyshop;

import ci553.happyshop.utility.PlaySound;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class SoundTest {

    @Test
    void testSoundFile(){

        assertNotNull(PlaySound.class.getResource("/buttonclick.mp3"));
        assertNotNull(PlaySound.class.getResource("/errorclick.mp3"));
        assertNotNull(PlaySound.class.getResource("/successclick.mp3"));
        assertNotNull(PlaySound.class.getResource("/backgroundmusic.mp3"));

    }
}
