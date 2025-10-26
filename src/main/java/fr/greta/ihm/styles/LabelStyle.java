package fr.greta.ihm.styles;

import java.awt.*;

/**
 * The {@code LabelStyle} class defines the visual styling for labels
 * ({@link javax.swing.JLabel}) in the graphical user interface.
 * <p>
 * Each instance specifies the text color, background color, and font used
 * for rendering a label. Predefined styles such as {@link #DEFAULT}, {@link #TITLE},
 * {@link #WARNING}, {@link #SUCCESS}, and {@link #INFO} ensure a consistent look
 * and feel across all forms in the application.
 * </p>
 *
 * <h3>Usage Example:</h3>
 * <pre>{@code
 * JLabel label = new JLabel("Hello World");
 * LabelStyle style = LabelStyle.TITLE;
 * label.setForeground(style.textColor);
 * if (style.backgroundColor != null) {
 *     label.setOpaque(true);
 *     label.setBackground(style.backgroundColor);
 * }
 * label.setFont(style.font);
 * }</pre>
 *
 * @author
 * @version 1.0
 * @since 2025.1
 */
public class LabelStyle {

    /**
     * The color of the text displayed in the label.
     */
    public final Color textColor;

    /**
     * The background color of the label. Can be null for transparent background.
     */
    public final Color backgroundColor;

    /**
     * The font used to render the label text.
     */
    public final Font font;

    /**
     * Constructs a new {@code LabelStyle} instance with specified text color,
     * background color, and font.
     *
     * @param textColor       the color of the label text
     * @param backgroundColor the background color of the label, or null for transparent
     * @param font            the font applied to the label text
     */
    public LabelStyle(Color textColor, Color backgroundColor, Font font) {
        this.textColor = textColor;
        this.backgroundColor = backgroundColor;
        this.font = font;
    }

    /**
     * Default neutral label style with black text and transparent background.
     */
    public static final LabelStyle DEFAULT = new LabelStyle(
            Color.BLACK,
            null,
            new Font("Segoe UI", Font.PLAIN, 14)
    );

    /**
     * Title or header label style with bold blue text.
     */
    public static final LabelStyle TITLE = new LabelStyle(
            new Color(33, 150, 243),
            null,
            new Font("Segoe UI", Font.BOLD, 18)
    );

    /**
     * Warning or error label style with bold red text.
     */
    public static final LabelStyle WARNING = new LabelStyle(
            new Color(244, 67, 54),
            null,
            new Font("Segoe UI", Font.BOLD, 14)
    );

    /**
     * Success label style with bold green text.
     */
    public static final LabelStyle SUCCESS = new LabelStyle(
            new Color(76, 175, 80),
            null,
            new Font("Segoe UI", Font.BOLD, 14)
    );

    /**
     * Informational label style with teal text.
     */
    public static final LabelStyle INFO = new LabelStyle(
            new Color(0, 150, 136),
            null,
            new Font("Segoe UI", Font.PLAIN, 14)
    );
}
