import java.awt.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;
import java.io.*;
import javax.imageio.ImageIO;

public class TilePreview {
    public static void main(String[] a) throws Exception {
        int W = 1240, H = 560;
        BufferedImage img = new BufferedImage(W, H, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // quick settings panel background
        GradientPaint bg = new GradientPaint(0, 0, new Color(0x2A3038), 0, H, new Color(0x14181E));
        g.setPaint(bg);
        g.fill(new RoundRectangle2D.Float(0, 0, W, H, 64, 64));

        Font roboto = Font.createFont(Font.TRUETYPE_FONT,
                new File("/usr/share/fonts/android/Roboto-Regular.ttf")).deriveFont(30f);
        g.setFont(roboto);

        // the tile
        int tx = 80, ty = 120, ts = 170;
        g.setColor(new Color(255, 255, 255, 40));
        g.fill(new RoundRectangle2D.Float(tx, ty, ts, ts, 52, 52));

        // shield
        double cx = tx + ts / 2.0, cy = ty + ts / 2.0, s = 1.05;
        Path2D.Double shield = new Path2D.Double();
        shield.moveTo(cx, cy - 38 * s);
        shield.lineTo(cx + 30 * s, cy - 24 * s);
        shield.lineTo(cx + 30 * s, cy + 2 * s);
        shield.curveTo(cx + 30 * s, cy + 22 * s, cx + 16 * s, cy + 36 * s, cx, cy + 42 * s);
        shield.curveTo(cx - 16 * s, cy + 36 * s, cx - 30 * s, cy + 22 * s, cx - 30 * s, cy + 2 * s);
        shield.lineTo(cx - 30 * s, cy - 24 * s);
        shield.closePath();
        g.setColor(Color.WHITE);
        g.fill(shield);

        // label under the tile
        String label = "VPN";
        FontMetrics fm = g.getFontMetrics();
        g.setColor(new Color(0xE6E9EF));
        g.setFont(roboto.deriveFont(34f));
        fm = g.getFontMetrics();
        g.drawString(label, (float) (tx + (ts - fm.stringWidth(label)) / 2.0), ty + ts + 48);

        // neighbours, dimmed
        int gx = tx + ts + 30;
        g.setColor(new Color(255, 255, 255, 18));
        g.fill(new RoundRectangle2D.Float(gx, ty, ts, ts, 52, 52));
        g.setColor(new Color(255, 255, 255, 60));
        // wifi-ish arcs
        for (int i = 0; i < 3; i++) {
            int r = 26 + i * 26;
            g.setStroke(new BasicStroke(9, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g.draw(new Arc2D.Double(gx + ts / 2.0 - r, ty + ts / 2.0 + 34 - r, 2 * r, 2 * r, 40, 100, Arc2D.OPEN));
        }
        g.fill(new Ellipse2D.Float(gx + ts / 2.0f - 7, ty + ts / 2.0f + 24, 14, 14));
        g.setColor(new Color(255, 255, 255, 80));
        g.setFont(roboto.deriveFont(30f));
        g.drawString("Wi-Fi", gx + 48, ty + ts + 48);

        // explanation text
        g.setColor(new Color(0xC8CFDA));
        g.setFont(roboto.deriveFont(31f));
        String[] lines = {
            "Плитка «VPN» в шторке:",
            "белый щит в полупрозрачном квадрате,",
            "подпись VPN под ним.",
            "",
            "Нажатие открывает настройки VPN.",
        };
        int y = 200;
        for (String line : lines) {
            g.drawString(line, gx + ts + 45, y);
            y += 46;
        }

        g.dispose();
        File out = new File(a.length > 0 ? a[0] : "vpn_tile.png");
        ImageIO.write(img, "png", out);
        System.out.println("wrote " + out.getAbsolutePath());
    }
}
