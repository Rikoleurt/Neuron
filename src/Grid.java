import javafx.scene.image.Image;
import javafx.scene.image.PixelReader;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

public class Grid {
    String c = randomString();
    Image picture = new Image(Objects.requireNonNull(Grid.class.getResourceAsStream("images/" + c + ".png")));
    double height;
    double width;
    PixelReader pixelReader = picture.getPixelReader();

    Grid(){
        this.width = picture.getWidth();
        this.height = picture.getHeight();
        System.out.println("width: " + width + " height: " + height);
    }

    void printBinaryRepresentation(){
        int value = 0;
        Color color;
        double r;
        double g;
        double b;
        for(int i = 0; i < height; i++){
            for(int j = 0; j < width; j++){
                color = pixelReader.getColor(j, i);
                r = color.getRed();
                g = color.getGreen();
                b = color.getBlue();
                if(r < 0.2 && g < 0.2 && b < 0.2){
                    value = 0;
                    System.out.print(value);
                    if(j == width - 1){
                        System.out.println();
                    }
                }
                if(r > 0.9 && g > 0.9 && b > 0.9){
                    value = 1;
                    System.out.print(value + " ");
                    if(j == width - 1){
                        System.out.println();
                    }
                } else {
                    value = 0;
                    System.out.print(value);
                    if(j == width - 1){
                        System.out.println();
                    }
                }
            }
        }
    }

    List<Integer> inputs(){
        List<Integer> values = new ArrayList<>();
        int value;
        Color color;
        double r;
        double g;
        double b;
        for(int i = 0; i < height; i++){
            for(int j = 0; j < width; j++){
                color = pixelReader.getColor(j, i);
                r = color.getRed();
                g = color.getGreen();
                b = color.getBlue();
                if(r < 0.1 && g < 0.1 && b < 0.1){
                    value = 0;
                    values.add(value);
                }
                else if(r > 0.9 && g > 0.9 && b > 0.9){
                    value = 1;
                    values.add(value);
                } else {
                    value = 0;
                    values.add(value);
                }

            }
        }
        return values;
    }

    private String randomString() {
        String c = null;
        Random rand = new Random();
        //int r = rand.nextInt(0,3);
        int r = 0;
        System.out.println(r);
        if (r == 0) {
            c = "T";
        }
        if (r == 1) {
            c = "L";
        }
        if (r == 2) {
            c = "I";
        }
        return c;
    }
}
