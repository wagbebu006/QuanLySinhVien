package qlsv.util;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.border.Border;

/**
 * Lớp tiện ích định nghĩa bộ màu nhận diện UTT (University of Transport Technology)
 * và các hàm hỗ trợ giao diện Swing (nút bo góc, tải logo, đặt icon cửa sổ).
 *
 * Giúp giao diện hiển thị đồng nhất, sắc nét trên cả Windows Look & Feel
 * (nơi JButton mặc định thường bỏ qua màu nền setBackground).
 */
public final class UITheme {

    // === BẢNG MÀU NHẬN DIỆN UTT ===
    public static final Color NAVY_PRIMARY = new Color(38, 38, 96);     // #262660
    public static final Color NAVY_DARK    = new Color(26, 26, 70);     // #1A1A46
    public static final Color NAVY_LIGHT   = new Color(56, 56, 128);    // #383880
    public static final Color ORANGE_ACCENT = new Color(246, 146, 33);  // #F69221
    public static final Color ORANGE_HOVER  = new Color(224, 126, 16);  // #E07E10
    public static final Color ORANGE_SOFT   = new Color(255, 224, 184); // #FFE0B8

    public static final Color BG_APP        = new Color(244, 246, 250); // #F4F6FA
    public static final Color BG_CARD       = Color.WHITE;
    public static final Color BG_ROW_ALT    = new Color(247, 248, 252); // #F7F8FC
    public static final Color BG_SELECTION  = new Color(228, 232, 248); // #E4E8F8
    public static final Color BG_READONLY   = new Color(238, 240, 246); // #EEF0F6

    public static final Color BORDER_LIGHT  = new Color(214, 220, 232); // #D6DCE8
    public static final Color TEXT_DARK     = new Color(33, 37, 56);    // #212538
    public static final Color TEXT_MUTED    = new Color(102, 110, 132); // #666E84

    public static final Color DANGER        = new Color(198, 40, 40);   // #C62828
    public static final Color DANGER_HOVER  = new Color(168, 30, 30);   // #A81E1E
    public static final Color NEUTRAL       = new Color(92, 103, 125);  // #5C677D
    public static final Color NEUTRAL_HOVER = new Color(72, 82, 102);   // #485266

    public static final String FONT_FAMILY  = "Segoe UI";

    public static final String LOGO_FULL_PATH   = "/qlsv/resources/utt_logo_full.png";
    public static final String LOGO_EMBLEM_PATH = "/qlsv/resources/utt_emblem.png";
    public static final String LOGO_APP_ICON    = "/qlsv/resources/utt_app_icon.png";

    private UITheme() {
    }

    /**
     * Tải ảnh từ thư mục resources và co giãn giữ độ sắc nét bằng RenderingHints.
     *
     * @param resourcePath đường dẫn bắt đầu bằng '/' (ví dụ: /qlsv/resources/utt_emblem.png)
     * @param width        chiều rộng mong muốn
     * @param height       chiều cao mong muốn
     * @return ImageIcon hoặc null nếu không tìm thấy file
     */
    public static ImageIcon loadIcon(String resourcePath, int width, int height) {
        URL url = UITheme.class.getResource(resourcePath);
        if (url == null) {
            return null;
        }
        ImageIcon raw = new ImageIcon(url);
        if (width <= 0 || height <= 0) {
            return raw;
        }
        Image scaled = raw.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }

    /**
     * Gắn biểu tượng UTT lên thanh tiêu đề và taskbar của cửa sổ JFrame.
     */
    public static void applyWindowIcon(JFrame frame) {
        if (frame == null) {
            return;
        }
        URL url = UITheme.class.getResource(LOGO_APP_ICON);
        if (url != null) {
            frame.setIconImage(new ImageIcon(url).getImage());
        }
    }

    /**
     * Tạo đường viền chuẩn cho ô nhập liệu (JTextField / JComboBox).
     */
    public static Border createInputBorder() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_LIGHT, 1),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)
        );
    }

    /**
     * Tạo đường viền card màu trắng sạch sẽ.
     */
    public static Border createCardBorder(int top, int left, int bottom, int right) {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_LIGHT, 1),
                BorderFactory.createEmptyBorder(top, left, bottom, right)
        );
    }

    /**
     * Chuyển đổi một JButton thành nút phẳng bo góc có hiệu ứng hover rõ nét,
     * hoạt động đúng trên mọi Look & Feel (kể cả Windows L&F).
     */
    public static void styleButton(final JButton button, final Color bgColor, final Color hoverColor, final Color fgColor) {
        button.setFont(new Font(FONT_FAMILY, Font.BOLD, 13));
        button.setForeground(fgColor);
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(6, 16, 6, 16));

        button.putClientProperty("utt.hovered", Boolean.FALSE);
        button.putClientProperty("utt.pressed", Boolean.FALSE);

        button.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
            @Override
            public void paint(Graphics g, javax.swing.JComponent c) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                Color fill;
                if (!c.isEnabled()) {
                    fill = new Color(216, 220, 230);
                } else if (Boolean.TRUE.equals(c.getClientProperty("utt.pressed"))) {
                    fill = hoverColor.darker();
                } else if (Boolean.TRUE.equals(c.getClientProperty("utt.hovered"))) {
                    fill = hoverColor;
                } else {
                    fill = bgColor;
                }

                g2.setColor(fill);
                g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 8, 8);
                g2.dispose();

                super.paint(g, c);
            }

            @Override
            protected void paintText(Graphics g, javax.swing.AbstractButton b,
                    java.awt.Rectangle textRect, String text) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                        RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                g2.setFont(b.getFont());
                g2.setColor(b.isEnabled() ? fgColor : new Color(132, 138, 154));
                java.awt.FontMetrics fm = g2.getFontMetrics();
                g2.drawString(text, textRect.x, textRect.y + fm.getAscent());
                g2.dispose();
            }
        });

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.putClientProperty("utt.hovered", Boolean.TRUE);
                button.repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.putClientProperty("utt.hovered", Boolean.FALSE);
                button.putClientProperty("utt.pressed", Boolean.FALSE);
                button.repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                button.putClientProperty("utt.pressed", Boolean.TRUE);
                button.repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                button.putClientProperty("utt.pressed", Boolean.FALSE);
                button.repaint();
            }
        });
    }
}
