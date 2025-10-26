package fr.greta.ihm.styles;

import java.awt.*;

/**
 * The {@code ComboBoxStyle} class defines the visual styling for combo boxes
 * (drop-down lists) used throughout the graphical user interface.
 * <p>
 * Each instance specifies the background color, text color, and font used
 * for rendering a {@link javax.swing.JComboBox}. Using predefined styles
 * such as {@link #DEFAULT} helps ensure a consistent look and feel across
 * all forms in the application.
 * </p>
 *
 * <h3>Usage Example:</h3>
 * <pre>{@code
 * JComboBox<String> comboBox = new JComboBox<>();
 * ComboBoxStyle style = ComboBoxStyle.DEFAULT;
 * comboBox.setBackground(style.backgroundColor);
 * comboBox.setForeground(style.textColor);
 * comboBox.setFont(style.font);
 * }</pre>
 *
 */
public class ComboBoxStyle {

    /**
     * The background color of the combo box.
     */
    public final Color backgroundColor;

    /**
     * The color of the text displayed inside the combo box.
     */
    public final Color textColor;

    /**
     * The font used to render the combo box’s text.
     */
    public final Font font;

    /**
     * Constructs a custom {@code ComboBoxStyle} instance.
     *
     * @param backgroundColor the background color of the combo box
     * @param textColor       the color of the text displayed in the combo box
     * @param font            the font applied to the combo box text
     */
    public ComboBoxStyle(Color backgroundColor, Color textColor, Font font) {
        this.backgroundColor = backgroundColor;
        this.textColor = textColor;
        this.font = font;
    }

    /**
     * The default combo box style used throughout the application.
     * <p>
     * Features a white background, black text, and the standard
     * Segoe UI font for readability and consistency.
     * </p>
     */
    public static final ComboBoxStyle DEFAULT = new ComboBoxStyle(
            Color.WHITE,
            Color.BLACK,
            new Font("Segoe UI", Font.PLAIN, 14)
    );
}
