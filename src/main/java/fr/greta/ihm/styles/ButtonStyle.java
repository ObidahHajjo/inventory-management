package fr.greta.ihm.styles;

import java.awt.*;

/**
 * The {@code ButtonStyle} class defines a reusable visual configuration
 * for GUI buttons across the application.
 * <p>
 * Each instance of {@code ButtonStyle} encapsulates colors and font styling
 * for different button states (default, hover, pressed, and text), allowing
 * a consistent and theme-based look for all forms in the IHM package.
 * </p>
 *
 * <h3>Usage Example:</h3>
 * <pre>{@code
 * JButton addButton = new JButton("Add");
 * ButtonStyle style = ButtonStyle.ADD;
 * addButton.setBackground(style.primaryColor);
 * addButton.setForeground(style.textColor);
 * addButton.setFont(style.font);
 * }</pre>
 *
 * <p>
 * Predefined static styles such as {@link #ADD}, {@link #MODIFY}, {@link #REMOVE},
 * and {@link #SUBMIT} can be used directly to maintain consistency across the UI.
 * </p>
 *
 */
public class ButtonStyle {

    /**
     * The default color of the button in its normal (idle) state.
     */
    public final Color primaryColor;

    /**
     * The color of the button when hovered by the mouse pointer.
     */
    public final Color hoverColor;

    /**
     * The color of the button when being pressed or clicked.
     */
    public final Color pressedColor;

    /**
     * The color of the button’s text label.
     */
    public final Color textColor;

    /**
     * The font used for the button’s text.
     */
    public final Font font;

    /**
     * Constructs a custom {@code ButtonStyle} instance.
     *
     * @param primary the base background color for the button
     * @param hover   the color applied when the mouse hovers over the button
     * @param pressed the color applied when the button is pressed
     * @param text    the color of the text label
     * @param font    the font used for the button label
     */
    public ButtonStyle(Color primary, Color hover, Color pressed, Color text, Font font) {
        this.primaryColor = primary;
        this.hoverColor = hover;
        this.pressedColor = pressed;
        this.textColor = text;
        this.font = font;
    }

    /**
     * A green style used for “Add” actions.
     */
    public static final ButtonStyle ADD = new ButtonStyle(
            new Color(76, 175, 80),          // green
            new Color(56, 142, 60),
            new Color(46, 125, 50),
            Color.WHITE,
            new Font("Segoe UI", Font.BOLD, 14)
    );

    /**
     * A blue style used for “Modify” actions.
     */
    public static final ButtonStyle MODIFY = new ButtonStyle(
            new Color(33, 150, 243),         // blue
            new Color(25, 118, 210),
            new Color(21, 101, 192),
            Color.WHITE,
            new Font("Segoe UI", Font.BOLD, 14)
    );

    /**
     * A red style used for “Remove” or “Delete” actions.
     */
    public static final ButtonStyle REMOVE = new ButtonStyle(
            new Color(244, 67, 54),          // red
            new Color(211, 47, 47),
            new Color(198, 40, 40),
            Color.WHITE,
            new Font("Segoe UI", Font.BOLD, 14)
    );

    /**
     * A neutral gray style for standard buttons.
     */
    public static final ButtonStyle DEFAULT = new ButtonStyle(
            new Color(158, 158, 158),        // gray
            new Color(117, 117, 117),
            new Color(97, 97, 97),
            Color.BLACK,
            new Font("Segoe UI", Font.BOLD, 14)
    );

    /**
     * A teal style typically used for “Submit” buttons.
     */
    public static final ButtonStyle SUBMIT = new ButtonStyle(
            new Color(0, 150, 136),          // teal
            new Color(0, 137, 123),
            new Color(0, 121, 107),
            Color.WHITE,
            new Font("Segoe UI", Font.BOLD, 14)
    );

    /**
     * A light gray style used for “Cancel” buttons.
     */
    public static final ButtonStyle CANCEL = new ButtonStyle(
            new Color(189, 189, 189),        // light gray
            new Color(158, 158, 158),
            new Color(130, 130, 130),
            Color.BLACK,
            new Font("Segoe UI", Font.BOLD, 14)
    );

    /**
     * A red style for “Exit” or “Close” buttons.
     */
    public static final ButtonStyle EXIT = new ButtonStyle(
            new Color(244, 67, 54),      // red
            new Color(211, 47, 47),
            new Color(198, 40, 40),
            Color.WHITE,
            new Font("Segoe UI", Font.BOLD, 14)
    );
}
