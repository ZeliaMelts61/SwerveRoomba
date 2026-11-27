// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import java.io.File;
import java.util.HashMap;

import edu.wpi.first.wpilibj.Filesystem;
import edu.wpi.first.wpilibj.RobotBase;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
  }

  public static class Vision{
    public static final boolean useVision = false;
  }

  public static class MusicConstants {
    public static final HashMap<String,String> songs = new HashMap<String,String>();
    {
      for(File file : Filesystem.getDeployDirectory().listFiles()){
        if(file.isFile() && file.getName().endsWith(".chrp")){
          songs.put(file.getName().replace(".chrp", ""), file.getName());
        }
      }
    }
  }
}
