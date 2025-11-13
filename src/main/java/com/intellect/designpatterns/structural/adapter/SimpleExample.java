package com.intellect.designpatterns.structural.adapter;

/**
 * SIMPLE EXAMPLE: Adapter Pattern
 * 
 * Story: Power adapter - converts one plug type to another
 * 
 * Makes incompatible interfaces work together
 */
public class SimpleExample {
    
    // Target interface (what client expects)
    interface MediaPlayer {
        void play(String audioType, String fileName);
    }
    
    // Adaptee (incompatible interface)
    static class AdvancedMediaPlayer {
        public void playVlc(String fileName) {
            System.out.println("Playing VLC file: " + fileName);
        }
        
        public void playMp4(String fileName) {
            System.out.println("Playing MP4 file: " + fileName);
        }
    }
    
    // Adapter - makes AdvancedMediaPlayer work with MediaPlayer interface
    static class MediaAdapter implements MediaPlayer {
        private AdvancedMediaPlayer advancedPlayer;
        
        public MediaAdapter(String audioType) {
            if (audioType.equalsIgnoreCase("vlc") || audioType.equalsIgnoreCase("mp4")) {
                advancedPlayer = new AdvancedMediaPlayer();
            }
        }
        
        @Override
        public void play(String audioType, String fileName) {
            // Adapts the incompatible interface
            if (audioType.equalsIgnoreCase("vlc")) {
                advancedPlayer.playVlc(fileName);
            } else if (audioType.equalsIgnoreCase("mp4")) {
                advancedPlayer.playMp4(fileName);
            }
        }
    }
    
    // Client - uses MediaPlayer interface
    static class AudioPlayer implements MediaPlayer {
        private MediaAdapter adapter;
        
        @Override
        public void play(String audioType, String fileName) {
            // Built-in support for mp3
            if (audioType.equalsIgnoreCase("mp3")) {
                System.out.println("Playing MP3 file: " + fileName);
            }
            // Use adapter for other formats
            else if (audioType.equalsIgnoreCase("vlc") || audioType.equalsIgnoreCase("mp4")) {
                adapter = new MediaAdapter(audioType);
                adapter.play(audioType, fileName);
            } else {
                System.out.println("Invalid media type: " + audioType);
            }
        }
    }
    
    public static void main(String[] args) {
        AudioPlayer player = new AudioPlayer();
        
        // Works with built-in mp3
        player.play("mp3", "song.mp3");
        
        // Uses adapter for vlc and mp4
        player.play("vlc", "movie.vlc");
        player.play("mp4", "video.mp4");
        
        System.out.println("\n✅ Adapter Benefits:");
        System.out.println("1. Makes incompatible interfaces work together");
        System.out.println("2. Reuses existing classes without modification");
        System.out.println("3. Integrates third-party libraries easily");
    }
}

/**
 * KEY POINTS:
 * 
 * 1. Adapter wraps incompatible interface
 * 2. Client uses target interface
 * 3. Adapter translates calls to adaptee
 * 4. No modification to existing classes
 */

