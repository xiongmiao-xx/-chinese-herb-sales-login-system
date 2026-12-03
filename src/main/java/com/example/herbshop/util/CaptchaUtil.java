package com.example.herbshop.util;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Random;

public class CaptchaUtil {
    private static final Random random = new Random();

    public static String createCaptcha(OutputStream out) throws IOException {
        int w = 120;
        int h = 40;
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();
        g.setColor(Color.WHITE);
        g.fillRect(0,0,w,h);

        // 干扰线
        for(int i=0;i<8;i++){
            g.setColor(new Color(random.nextInt(255),random.nextInt(255),random.nextInt(255)));
            g.drawLine(random.nextInt(w),random.nextInt(h),random.nextInt(w),random.nextInt(h));
        }

        StringBuilder codeSb = new StringBuilder();
        for(int i=0;i<6;i++){
            int num = random.nextInt(10);
            codeSb.append(num);
            g.setColor(new Color(random.nextInt(180),random.nextInt(180),random.nextInt(180)));
            g.setFont(new Font("Arial",Font.BOLD,28));
            g.drawString(num+"",15+i*17,28);
        }
        g.dispose();
        ImageIO.write(img,"jpg",out);
        return codeSb.toString();
    }
}