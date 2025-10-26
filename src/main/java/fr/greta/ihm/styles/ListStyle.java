package fr.greta.ihm.styles;

import java.awt.*;

/**
 * The {@code ListStyle} class defines the visual styling for lists
 * ({@link javax.swing.JList}) in the graphical user interface.
 * <p>
 * Each instance specifies the background color, text color, font, and
 * selection colors used for rendering list components.
 * </p>
 *
 * <h3>Usage Example:</h3>
 * <pre>{@code
 * JList<String> list = new JList<>(new String[]{"Item 1", "Item 2"});
 * ListStyle style = ListStyle.DEFAULT;
 * list.setBackground(style.backgroundColor);
 * list.setForeground(style.textColor);
 * list.setFont(style.font);
 * list.setSelectionBackground(style.selectionBackground);
 * list.setSelectionForeground(style.selectionForeground);
 * }</pre>
 *
 */
public class ListStyle {

    /**
     * Background color of the list.
     */
    public final Color backgroundColor;

    /**
     * Text color of list items.
     */
    public final Color textColor;

    /**
     * Font used for list items.
     */
    public final Font font;

    /**
     * Background color for selected items.
     */
    public final Color selectionBackground;

    /**
     * Text color for selected items.
     */
    public final Color selectionForeground;

    /**
     * Constructs a new {@code ListStyle} instance with specified colors and font.
     *
     * @param backgroundColor     the background color of the list
     * @param textColor           the text color of list items
     * @param font                the font used for list items
     * @param selectionBackground the background color of selected items
     * @param selectionForeground the text color of selected items
     */
    public ListStyle(Color backgroundColor, Color textColor, Font font, Color selectionBackground, Color selectionForeground) {
        this.backgroundColor = backgroundColor;
        this.textColor = textColor;
        this.font = font;
        this.selectionBackground = selectionBackground;
        this.selectionForeground = selectionForeground;
    }

    /**
     * Default list style: white background, black text, blue selection.
     */
    public static final ListStyle DEFAULT = new ListStyle(
            Color.WHITE,
            Color.BLACK,
            new Font("Segoe UI", Font.PLAIN, 14),
            new Color(45, 125, 250),
            Color.WHITE
    );
}
