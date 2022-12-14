package com.recipeWebsite.RecipeWebsite.utils;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.net.URL;

public class ImageUtils {

    public static byte[] convertNetworkImageToBytes(String imageUrl, String imageFormat) throws Exception {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        URL networkUrl = new URL(imageUrl);
        BufferedImage bufferedImage = ImageIO.read(networkUrl);
        ImageIO.write(bufferedImage, imageFormat, baos);
        return baos.toByteArray();
    }

}
