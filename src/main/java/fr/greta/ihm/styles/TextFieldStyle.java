package fr.greta.ihm.styles;

import java.awt.*;

/**
 * The {@code TextFieldStyle} class defines visual styling for
 * {@link javax.swing.JTextField} components in the GUI.
 * <p>
 * It specifies background color, text color, border color, and font.
 * </p>
 *
 * <h3>Usage Example:</h3>
 * <pre>{@code
 * JTextField field = new JTextField();
 * field.setBackground(TextFieldStyle.DEFAULT.backgroundColor);
 * field.setForeground(TextFieldStyle.DEFAULT.textColor);
 * field.setBorder(new LineBorder(TextFieldStyle.DEFAULT.borderColor));
 * field.setFont(TextFieldStyle.DEFAULT.font);
 * }</pre>
 *
 */
public class TextFieldStyle {

    /**
     * Background color of the text field.
     */
    public final Color backgroundColor;

    /**
     * Text color of the text field.
     */
    public final Color textColor;

    /**
     * Border color of the text field.
     */
    public final Color borderColor;

    /**
     * Font used in the text field.
     */
    public final Font font;

    /**
     * Constructs a new {@code TextFieldStyle} with the specified properties.
     *
     * @param backgroundColor background color of the text field
     * @param textColor       text color
     * @param borderColor     border color
     * @param font            font of the text field
     */
    public TextFieldStyle(Color backgroundColor, Color textColor, Color borderColor, Font font) {
        this.backgroundColor = backgroundColor;
        this.textColor = textColor;
        this.borderColor = borderColor;
        this.font = font;
    }

    /**
     * Default text field style (white background, black text, gray border).
     */
    public static final TextFieldStyle DEFAULT = new TextFieldStyle(
            Color.WHITE, Color.BLACK, new Color(180, 180, 180), new Font("Segoe UI", Font.PLAIN, 14)
    );

    /**
     * Red-highlight text field style for errors or warnings.
     */
    public static final TextFieldStyle RED = new TextFieldStyle(
            Color.WHITE, Color.RED, new Color(180, 180, 180), new Font("Segoe UI", Font.PLAIN, 14)
    );
}
