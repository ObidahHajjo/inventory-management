package fr.greta.ihm.styles;

import java.awt.*;

/**
 * The {@code TextZoneStyle} class defines visual styling for
 * multi-line text areas ({@link javax.swing.JTextArea}) in the GUI.
 * <p>
 * It supports background color, text color, font, editability, line wrapping,
 * and word-wrapping options.
 * </p>
 *
 * <h3>Usage Example:</h3>
 * <pre>{@code
 * JTextArea area = new JTextArea();
 * area.setBackground(TextZoneStyle.DEFAULT.backgroundColor);
 * area.setForeground(TextZoneStyle.DEFAULT.textColor);
 * area.setFont(TextZoneStyle.DEFAULT.font);
 * area.setEditable(TextZoneStyle.DEFAULT.editable);
 * area.setLineWrap(TextZoneStyle.DEFAULT.lineWrap);
 * area.setWrapStyleWord(TextZoneStyle.DEFAULT.wrapStyleWord);
 * }</pre>
 *
 */
public class TextZoneStyle {

    /**
     * Background color of the text area.
     */
    public final Color backgroundColor;

    /**
     * Text color of the text area.
     */
    public final Color textColor;

    /**
     * Font used in the text area.
     */
    public final Font font;

    /**
     * Whether the text area is editable.
     */
    public final boolean editable;

    /**
     * Whether lines should wrap when reaching the right edge.
     */
    public final boolean lineWrap;

    /**
     * Whether words should wrap at word boundaries.
     */
    public final boolean wrapStyleWord;

    /**
     * Constructs a new {@code TextZoneStyle} with the specified properties.
     *
     * @param backgroundColor background color
     * @param textColor       text color
     * @param font            font
     * @param editable        whether editable
     * @param lineWrap        whether lines should wrap
     * @param wrapStyleWord   whether word boundaries should be respected when wrapping
     */
    public TextZoneStyle(Color backgroundColor, Color textColor, Font font, boolean editable, boolean lineWrap, boolean wrapStyleWord) {
        this.backgroundColor = backgroundColor;
        this.textColor = textColor;
        this.font = font;
        this.editable = editable;
        this.lineWrap = lineWrap;
        this.wrapStyleWord = wrapStyleWord;
    }

    /**
     * Default editable text area style (white background, black text, wrap enabled).
     */
    public static final TextZoneStyle DEFAULT = new TextZoneStyle(
            Color.WHITE, Color.BLACK, new Font("Courier", Font.PLAIN, 12), true, true, true
    );

    /**
     * Read-only text area style (light gray background, wrap enabled).
     */
    public static final TextZoneStyle READ_ONLY = new TextZoneStyle(
            new Color(240, 240, 240), Color.BLACK, new Font("Courier", Font.PLAIN, 12), false, true, true
    );
}
