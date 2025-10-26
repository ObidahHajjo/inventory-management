package fr.greta.ihm.styles;

import java.awt.*;

/**
 * The {@code PanelStyle} class defines the visual styling for panels
 * ({@link javax.swing.JPanel}) in the graphical user interface.
 * <p>
 * Each instance specifies the background color used for rendering panels.
 * </p>
 *
 * <h3>Usage Example:</h3>
 * <pre>{@code
 * JPanel panel = new JPanel();
 * panel.setBackground(PanelStyle.DEFAULT.backgroundColor);
 * }</pre>
 *
 */
public class PanelStyle {

    /**
     * Background color of the panel.
     */
    public final Color backgroundColor;

    /**
     * Constructs a new {@code PanelStyle} instance with the specified background color.
     *
     * @param backgroundColor the background color of the panel
     */
    public PanelStyle(Color backgroundColor) {
        this.backgroundColor = backgroundColor;
    }

    /**
     * Default panel style with white background.
     */
    public static final PanelStyle DEFAULT = new PanelStyle(Color.WHITE);

    /**
     * Dark panel style with light gray background.
     */
    public static final PanelStyle DARK = new PanelStyle(new Color(240, 240, 240));
}
