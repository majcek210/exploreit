package game;

import javax.sound.sampled.*;
import java.io.File;

public class Music {
    private Clip clip;

    public void play(String path) {
        try {
            AudioInputStream original = AudioSystem.getAudioInputStream(new File(path));

            AudioFormat source = original.getFormat();

            AudioFormat target = new AudioFormat(
                    AudioFormat.Encoding.PCM_SIGNED,
                    source.getSampleRate(),
                    16,
                    source.getChannels()
                    ,
                    source.getChannels() * 2,
                    source.getSampleRate(),
                    false
                    );

            AudioInputStream convert = AudioSystem.getAudioInputStream(target, original);

            clip = AudioSystem.getClip();
            clip.open(convert);
            clip.loop(Clip.LOOP_CONTINUOUSLY);

            convert.close();
            original.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void stop() {
        if (clip != null) {
            clip.stop();
            clip.close();
            clip = null;
        }
    }
}
