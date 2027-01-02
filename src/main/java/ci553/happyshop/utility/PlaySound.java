package ci553.happyshop.utility;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
/**
 * Class handles file retrieval for playing sounds in the programme.
 * It contains 2 methods that retrieve the relevant sound files when called on..
 * 1. play() handles different button sounds. It retrieves their relevant file and plays it.
 * 2. playBGMusic() handles the continuous playing of the background music.
 *
 * ..and a further 3 methods that specify which button sound to play
 * 1. playClick() calls on play() to play a standard button click sound
 * 2. playSuccess() calls on play() to play a confirmation sound at the end of special operation,
 * like the successful edit of a product in WarehouseModel.
 * 3. playfail() calls on play() to play a failure sound - notifying the user an action wasn't successful,
 * like when the RemoveProductNotifier is called on.
 */

//created a class to play music sounds
//to do this i also imported a new maven dependency (see pom.xml)
//responsible for play button sounds and background music

public class PlaySound {

    //plays the button click sound
    public static void playClick(){ play("/buttonclick.mp3");}

    public static void playSuccess(){ play("/successclick.mp3");}

    public static void playFail(){ play("/errorclick.mp3");}

    private static void play(String file){
            var url = PlaySound.class.getResource(file);

            if (url == null){
                System.out.println("Sound file not found: " + file);
                return; //for catching errors
            }

            Media media = new Media(url.toExternalForm());
            MediaPlayer mediaPlayer = new MediaPlayer(media);
            mediaPlayer.play();

    }

    //separate mediaplayer than in the play() method so that song can keep playing
    private static MediaPlayer BGMPlayer;

    public static void playBGMusic (){
        if (BGMPlayer!=null) return; //exists if background music is playing

        var url = PlaySound.class.getResource("/backgroundmusic.mp3");

        if (url==null) {
            System.out.println("Sound file not found: /backgroundmusic.mp3");
            return;
        }

        Media BGMMedia = new Media(url.toExternalForm());
        BGMPlayer = new MediaPlayer(BGMMedia);
        BGMPlayer.setCycleCount(MediaPlayer.INDEFINITE); //loops the background music forveer
        BGMPlayer.setVolume(0.2);
        BGMPlayer.play();
    }


}
