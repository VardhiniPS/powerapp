package com.power.powerreading.service;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;

import javax.imageio.ImageIO;

import org.springframework.stereotype.Service;

@Service
public class ImageProcessingService {


    public File preprocess(File original) throws Exception {


        BufferedImage image =
                ImageIO.read(original);



        /*
         * Convert to grayscale
         */
        BufferedImage gray =
                new BufferedImage(
                        image.getWidth(),
                        image.getHeight(),
                        BufferedImage.TYPE_BYTE_GRAY
                );


        Graphics2D g =
                gray.createGraphics();

        g.drawImage(
                image,
                0,
                0,
                null
        );

        g.dispose();



        /*
         * Resize image 3 times bigger
         * Helps LCD digits recognition
         */
        int width =
                gray.getWidth() * 3;


        int height =
                gray.getHeight() * 3;



        Image scaled =
                gray.getScaledInstance(
                        width,
                        height,
                        Image.SCALE_SMOOTH
                );



        BufferedImage resized =
                new BufferedImage(
                        width,
                        height,
                        BufferedImage.TYPE_BYTE_GRAY
                );



        Graphics2D g2 =
                resized.createGraphics();


        g2.drawImage(
                scaled,
                0,
                0,
                null
        );


        g2.dispose();



        File output =
                File.createTempFile(
                        "processed-meter",
                        ".png"
                );



        ImageIO.write(
                resized,
                "png",
                output
        );


        return output;

    }

}