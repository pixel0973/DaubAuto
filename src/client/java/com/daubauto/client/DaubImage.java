package com.daubauto.client;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public final class DaubImage {
    private final BufferedImage source;
    private final int[][] paletteIndices;

    private DaubImage(BufferedImage source) {
        this.source = source;
        this.paletteIndices = new int[source.getHeight()][source.getWidth()];
        for (int y = 0; y < source.getHeight(); y++) {
            for (int x = 0; x < source.getWidth(); x++) {
                int argb = source.getRGB(x, y);
                int alpha = (argb >>> 24) & 255;
                if (alpha < 16) {
                    paletteIndices[y][x] = 2; // transparent pixels become white for now
                } else {
                    paletteIndices[y][x] = DaubPalette.nearestIndex(argb & 0xFFFFFF);
                }
            }
        }
    }

    public static DaubImage load(File file) throws IOException {
        BufferedImage image = ImageIO.read(file);
        if (image == null) throw new IOException("Файл не является поддерживаемым PNG или изображением.");
        if (image.getWidth() > 2048 || image.getHeight() > 2048) {
            throw new IOException("Слишком большое изображение. Максимум — 2048 × 2048.");
        }
        return new DaubImage(image);
    }

    public int width() { return source.getWidth(); }
    public int height() { return source.getHeight(); }
    public int colorAt(int x, int y) { return paletteIndices[y][x]; }
    public BufferedImage source() { return source; }
}
