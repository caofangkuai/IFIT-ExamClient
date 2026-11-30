/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import com.iflytek.utp.dao.pojo.ImageCode;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

public class VerifyUtil {
    private static final char[] chars = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
    private final Integer SIZE;
    private final int LINES;
    private final int WIDTH;
    private final int HEIGHT;
    private final int FONT_SIZE;
    private final boolean TILT;
    private final Color BACKGROUND_COLOR;

    private VerifyUtil(Builder builder) {
        this.SIZE = builder.size;
        this.LINES = builder.lines;
        this.WIDTH = builder.width;
        this.HEIGHT = builder.height;
        this.FONT_SIZE = builder.fontSize;
        this.TILT = builder.tilt;
        this.BACKGROUND_COLOR = builder.backgroundColor;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public ImageCode createImage() {
        int i;
        StringBuffer sb = new StringBuffer();
        BufferedImage image = new BufferedImage(this.WIDTH, this.HEIGHT, 1);
        Graphics2D graphic = image.createGraphics();
        graphic.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        graphic.setColor(this.BACKGROUND_COLOR);
        graphic.fillRect(0, 0, this.WIDTH, this.HEIGHT);
        SecureRandom ran = null;
        try {
            ran = SecureRandom.getInstanceStrong();
        }
        catch (NoSuchAlgorithmException e) {
            return null;
        }
        int codeWidth = this.WIDTH / (this.SIZE + 1);
        int y = this.HEIGHT * 3 / 4;
        for (i = 0; i < this.SIZE; ++i) {
            graphic.setColor(this.getRandomColor());
            Font font = new Font(null, 3, this.FONT_SIZE);
            if (this.TILT) {
                int theta = ran.nextInt(45);
                theta = ran.nextBoolean() ? theta : -theta;
                AffineTransform affineTransform = new AffineTransform();
                affineTransform.rotate(Math.toRadians(theta), 0.0, 0.0);
                font = font.deriveFont(affineTransform);
            }
            graphic.setFont(font);
            int x = i * codeWidth + codeWidth / 2;
            int n = ran.nextInt(chars.length);
            String code = String.valueOf(chars[n]);
            graphic.drawString(code, x, y);
            sb.append(code);
        }
        for (i = 0; i < this.LINES; ++i) {
            graphic.setColor(this.getRandomColor());
            graphic.drawLine(ran.nextInt(this.WIDTH), ran.nextInt(this.HEIGHT), ran.nextInt(this.WIDTH), ran.nextInt(this.HEIGHT));
        }
        return new ImageCode(image, sb.toString(), 60);
    }

    private Color getRandomColor() {
        Color color = new Color(139, 0, 139);
        return color;
    }

    public static class Builder {
        private int size = 4;
        private int lines = 10;
        private int width = 80;
        private int height = 35;
        private int fontSize = 25;
        private boolean tilt = true;
        private Color backgroundColor = Color.LIGHT_GRAY;

        public Builder setSize(int size) {
            this.size = size;
            return this;
        }

        public Builder setLines(int lines) {
            this.lines = lines;
            return this;
        }

        public Builder setWidth(int width) {
            this.width = width;
            return this;
        }

        public Builder setHeight(int height) {
            this.height = height;
            return this;
        }

        public Builder setFontSize(int fontSize) {
            this.fontSize = fontSize;
            return this;
        }

        public Builder setTilt(boolean tilt) {
            this.tilt = tilt;
            return this;
        }

        public Builder setBackgroundColor(Color backgroundColor) {
            this.backgroundColor = backgroundColor;
            return this;
        }

        public VerifyUtil build() {
            return new VerifyUtil(this);
        }
    }
}

