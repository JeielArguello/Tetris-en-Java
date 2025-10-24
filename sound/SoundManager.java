package tetris.sound;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.sound.sampled.*;

public class SoundManager {
    private static SoundManager instance;
    private Map<String, File> soundFiles;
    private boolean isMuted = false;

    private SoundManager() {
        soundFiles = new HashMap<>();
        init();
    }

    public static SoundManager getInstance() {
        if (instance == null) {
            instance = new SoundManager();
        }
        return instance;
    }

    public void init() {
        String soundDir = "resources/sound/";
        soundFiles.put("delete_line", new File(soundDir + "delete line.wav"));
        soundFiles.put("game_over", new File(soundDir + "gameover.wav"));
        soundFiles.put("rotation", new File(soundDir + "rotation.wav"));
        soundFiles.put("touch_floor", new File(soundDir + "touch floor.wav"));
    }

    private void playSound(String soundName) {
        if (isMuted) return;
        
        File soundFile = soundFiles.get(soundName);
        if (soundFile == null || !soundFile.exists()) {
            System.err.println("Sound file not found: " + soundName);
            return;
        }

        try {
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(soundFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioIn);
            clip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    public void playMove() {
        playSound("rotation");
    }

    public void playLineClear() {
        playSound("delete_line");
    }

    public void playGameOver() {
        playSound("game_over");
    }

    public void playTouchFloor() {
        playSound("touch_floor");
    }

    public void toggleMute() {
        isMuted = !isMuted;
    }

    public boolean isMuted() {
        return isMuted;
    }
}
