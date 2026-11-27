package frc.robot.subsystems;

import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;

import com.ctre.phoenix6.Orchestra;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.Constants.MusicConstants;

public class SwerveOrchestra {

    Orchestra orchestra = new Orchestra();
    String currentChrp = "";
    boolean toldToBePlaying = false;

    public SwerveOrchestra(ArrayList<TalonFX> motors){
        for (TalonFX talonFX : motors) {
            orchestra.addInstrument(talonFX);
        }
    }

    public void loadSong(String name){
        if(!MusicConstants.songs.containsKey(name)){
            System.out.println("Did not find " + name);
            currentChrp = name+".chrp";
            orchestra.loadMusic(currentChrp);
            return;
        }
        System.out.println("Loading " + name);


        currentChrp = MusicConstants.songs.get(name);
        orchestra.loadMusic(currentChrp);
    }

    public void loadRandomSong(){
        loadSong(randomSong());
    }

    public boolean songFinishedOnItsOwn(){
        if(orchestra.isPlaying()){
            return false;
        }
        return toldToBePlaying;
    }

    public boolean isPlaying(){
        return orchestra.isPlaying();
    }

    public boolean isNotPlaying(){
        return !orchestra.isPlaying();
    }

    public boolean isPaused(){
        return !orchestra.isPlaying() && orchestra.getCurrentTime()>0;
    }

    public boolean isStopped(){
        return !orchestra.isPlaying() && orchestra.getCurrentTime()<=0;
    }

    public void play(){
        toldToBePlaying = true;
        orchestra.play();
    }

    public void pause(){
        toldToBePlaying = false;
        orchestra.pause();
    }

    public void stop(){
        toldToBePlaying = false;
        orchestra.stop();
    }


    public Command playSongUntillFinished(String songName){
        return Commands.startEnd(
            ()->{
                loadSong(songName);
                play();
            },
            ()->{
                stop();
            }).until(this::isNotPlaying)
            .ignoringDisable(true);

    }
    
    public Command playRandomSongUntillFinished(){
        return Commands.startEnd(
            ()->{
                loadRandomSong();
                play();
            },
            ()->{
                stop();
            }).until(this::isNotPlaying)
            .ignoringDisable(true);
    }


    public static String getRandomItem(String[] array) {
        if (array == null || array.length == 0) {
            return null; // Prevents errors on empty arrays
        }
        int randomIndex = ThreadLocalRandom.current().nextInt(array.length);
        return array[randomIndex];
    }

    public String randomSong(){
        return getRandomItem((String[]) MusicConstants.songs.keySet().toArray());
    }




    
}