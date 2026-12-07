package Trining;

import javax.imageio.ImageIO;
import javax.swing.plaf.synth.ColorType;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class IncubatorChallenge {
    public static boolean paintByNumbers(Path origin, Path target, int colors) throws IOException {
        if(colors<2) return false;
        else{
            try{
            BufferedImage originImg = ImageIO.read(new File(String.valueOf(origin)));
            if(originImg==null)return false;
            List <Color> colorList = new ArrayList<>();

            for (int x = 0; x < originImg.getWidth(); x++) {
                for (int y = 0; y < originImg.getHeight(); y++) {
                    Color color = new Color(originImg.getRGB(x,y));
                    colorList.add((color));
                }
            }
            } catch (IOException error){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

    }
}
