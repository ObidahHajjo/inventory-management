package fr.greta.ihm;

import fr.greta.ihm.styles.ButtonStyle;
import fr.greta.ihm.styles.LabelStyle;
import fr.greta.ihm.styles.TextFieldStyle;
import fr.greta.ihm.styles.TextZoneStyle;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.text.JTextComponent;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

/**
 * The {@code Formulaire} class provides a generic framework for dynamically
 * building graphical user interfaces (GUIs) with Swing components.
 * <p>
 * It manages positioning, layout, event handling, and component storage.
 * The class supports dynamic addition of text fields, labels, lists, buttons,
 * combo boxes, text zones, and error/success messages with customizable styles.
 * </p>
 * <p>
 * This class is used extensively by higher-level GUI components such as
 * {@link fr.greta.ihm.GUISite}.
 * </p>
 *
 * @author
 * @version 1.0
 * @since 2025.1
 */
public class Formulaire {

    private final FormulaireInt app;
    private JFrame frame;
    private final JPanel panelMain;
    private final Map<String, JComponent> elements = new HashMap<>();
    private int xPos = 0;
    private int yPos = 0;
    private boolean isHorizontal = false;
    private boolean autoWidth = true;
    private int widthLabel = 100;
    private int widthText = 100;
    private int widthGap = 5;
    private int widthButton = 100;
    private final int heightText = 20;
    private final int fontSize = 11;
    private final String fontName = "Courier";
    private boolean synchrone = false;
    private String closeButton = "";
    private final Integer lock = 0;
    private Exception formException;

    /**
     * Creates a new {@code Formulaire} instance with a title, target application,
     * and specified dimensions.
     *
     * @param title  the window title
     * @param app    the form handler implementing {@link FormulaireInt}
     * @param width  the preferred window width
     * @param height the preferred window height
     */
    public Formulaire(String title, FormulaireInt app, int width, int height) {
        this(title, app, false, width, height, true);
    }

    /**
     * Creates a new {@code Formulaire} with a title and handler, using default layout and size.
     *
     * @param title the window title
     * @param app   the form handler
     */
    public Formulaire(String title, FormulaireInt app) {
        this(title, app, false, 0, 0, true);
    }

    /**
     * Core constructor that allows full configuration of synchronization, size, and frame options.
     *
     * @param title     the window title
     * @param app       the form handler implementing {@link FormulaireInt}
     * @param synchrone whether to block execution until form closure
     * @param width     form width
     * @param height    form height
     * @param withFrame whether to include a surrounding JFrame
     */
    public Formulaire(String title, FormulaireInt app, boolean synchrone, int width, int height, boolean withFrame) {
        this.app = app;
        this.synchrone = synchrone;
        panelMain = new JPanel(null);

        if (withFrame) {
            frame = new JFrame(title);
            frame.add(panelMain);
            if (width <= 0 || height <= 0) frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
            else frame.setPreferredSize(new Dimension(width + 15, height + 40));

            frame.addWindowListener(new WindowAdapter() {
                public void windowClosing(WindowEvent e) {
                    frame.dispose();
                    if (synchrone) unlock();
                }
            });
        }
    }

    /**
     * Sets the absolute position for the next added component.
     *
     * @param x X-coordinate position
     * @param y Y-coordinate position
     */
    public void setPosition(int x, int y) {
        xPos = x;
        yPos = y;
    }

    /**
     * Moves the current component position by the specified offset.
     *
     * @param dx the horizontal offset
     * @param dy the vertical offset
     */
    public void addPosition(int dx, int dy) {
        xPos += dx;
        yPos += dy;
    }

    /**
     * Moves the layout cursor to the next line.
     *
     * @param xStart the starting X position for the next line
     */
    public void nextLine(int xStart) {
        xPos = xStart;
        yPos += heightText + 3;
    }

    /**
     * Enables horizontal layout mode.
     */
    public void horizontal() {
        isHorizontal = true;
    }

    /**
     * Enables vertical layout mode.
     */
    public void vertical() {
        isHorizontal = false;
    }

    /**
     * Enables or disables automatic width adjustment for components.
     *
     * @param auto true to enable auto width, false to disable
     */
    public void setAutoWidth(boolean auto) {
        autoWidth = auto;
    }

    /**
     * Sets the default label width for future components.
     *
     * @param width the width in pixels
     */
    public void setWidthLabel(int width) {
        widthLabel = width;
    }

    /**
     * Sets the default text field width.
     *
     * @param width the width in pixels
     */
    public void setWidthText(int width) {
        widthText = width;
    }

    /**
     * Sets the horizontal spacing between components.
     *
     * @param width the gap width in pixels
     */
    public void setWidthGap(int width) {
        widthGap = width;
    }

    /**
     * Sets the default button width.
     *
     * @param width the width in pixels
     */
    public void setWidthButton(int width) {
        widthButton = width;
    }

    /**
     * Displays the form and waits for closure if in synchronous mode.
     *
     * @throws FormulaireException if an error occurs during form interaction
     */
    public void show() throws FormulaireException {
        if (frame != null) {
            frame.pack();
            frame.setVisible(true);
        }
        if (synchrone) waitForUnlock();
        if (formException != null) {
            Exception ex = formException;
            formException = null;
            throw new FormulaireException(ex);
        }
    }

    /**
     * Displays the form at a specific screen position.
     *
     * @param x X coordinate
     * @param y Y coordinate
     * @throws FormulaireException if an error occurs during display
     */
    public void show(int x, int y) throws FormulaireException {
        if (frame != null) frame.setLocation(x, y);
        show();
    }

    /**
     * Closes the form and releases any synchronization lock.
     */
    public void close() {
        if (frame != null) frame.dispose();
        if (synchrone) unlock();
    }

    /**
     * Removes a component from the form by its identifier.
     *
     * @param name the unique component name
     */
    public void removeComponent(String name) {
        JComponent comp = elements.get(name);
        if (comp == null) return;

        Container parent = comp.getParent();
        if (parent != null) parent.remove(comp);
        panelMain.remove(comp);
        elements.remove(name);
        panelMain.revalidate();
        panelMain.repaint();

        if (frame != null) {
            frame.validate();
            frame.repaint();
        }
    }

    /**
     * Adds a styled label to the form.
     *
     * @param text  the label text
     * @param style the label style
     */
    public void addLabel(String name,String text, LabelStyle style) {
        JLabel label = createLabel(text);
        label.setBackground(style.backgroundColor);
        label.setForeground(style.textColor);
        label.setFont(style.font);

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panel.add(label);
        panel.setBounds(xPos, yPos, label.getPreferredSize().width + 10, label.getPreferredSize().height);

        elements.put(name, label);
        addComponent(panel);
        updatePosition(widthLabel, heightText);
    }

    /**
     * Adds a text field to the form.
     *
     * @param name         the identifier for the text field
     * @param labelText    the label displayed near the text field
     * @param editable     whether the field is editable
     * @param value        initial value of the text field
     * @param style        style configuration for the field
     * @param isHorizontal whether to align label and field horizontally
     */
    public void addTextField(String name, String labelText, boolean editable, String value,
                             TextFieldStyle style, boolean isHorizontal) {

        JLabel label = new JLabel(labelText, SwingConstants.CENTER);
        label.setFont(style.font);
        label.setForeground(style.textColor);

        JTextField textField = new JTextField(value != null ? value : "");
        textField.setEditable(editable);
        textField.setForeground(style.textColor);
        textField.setBackground(style.backgroundColor);
        textField.setFont(style.font);
        textField.setBorder(new LineBorder(style.borderColor));

        FontMetrics metrics = textField.getFontMetrics(textField.getFont());
        int textWidth = Math.max(metrics.stringWidth(textField.getText() + "   "), 150);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();

        if (isHorizontal) {
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.anchor = GridBagConstraints.WEST;
            gbc.insets = new Insets(0, 0, 0, 5);
            panel.add(label, gbc);

            gbc.gridx = 1;
            gbc.weightx = 1.0;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            panel.add(textField, gbc);
        } else {
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.anchor = GridBagConstraints.CENTER;
            gbc.insets = new Insets(0, 0, 2, 0);
            label.setPreferredSize(new Dimension(textWidth, heightText));
            panel.add(label, gbc);

            gbc.gridy = 1;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            textField.setPreferredSize(new Dimension(textWidth, heightText));
            panel.add(textField, gbc);
            panel.setPreferredSize(new Dimension(textWidth, heightText * 2 + 5));
        }

        panelMain.add(panel);
        elements.put(name, textField);

        int panelHeight = isHorizontal ? heightText : heightText * 2 + 5;
        int panelWidth = isHorizontal ? widthLabel + 5 + textWidth : textWidth;
        panel.setBounds(xPos, yPos, panelWidth, panelHeight);
        updatePosition(panelWidth, panelHeight);
    }

    /**
     * Adds a multi-line text area to the form.
     *
     * @param name   unique identifier
     * @param label  display label
     * @param style  visual configuration
     * @param width  width of the text zone
     * @param height height of the text zone
     */
    public void addTextZone(String name, String label, TextZoneStyle style, int width, int height) {
        JLabel l = createLabel(label);
        JTextArea area = new JTextArea();
        area.setEditable(style.editable);
        area.setBackground(style.backgroundColor);
        area.setForeground(style.textColor);
        area.setFont(style.font);
        area.setLineWrap(style.lineWrap);
        area.setWrapStyleWord(style.wrapStyleWord);

        JScrollPane scroll = new JScrollPane(area);
        scroll.setBounds(0, 20, width, height - 20);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        JPanel panel = new JPanel(null);
        panel.add(l);
        panel.add(scroll);
        panel.setBounds(xPos, yPos, width, height);

        elements.put(name, area);
        addComponent(panel);
        updatePosition(width, height);
    }

    /**
     * Adds a button to the form and binds its click event to {@link FormulaireInt#submit(Formulaire, String)}.
     *
     * @param name      unique button name
     * @param text      button text
     * @param labelText label above the button
     * @param style     visual button style
     */
    public void addButton(String name, String text, String labelText, ButtonStyle style) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = createLabel("<html><body style='text-align:center'>" + labelText + "</body></html>");
        label.setHorizontalAlignment(SwingConstants.CENTER);
        JButton button = createStyledButton("<html>" + text + "</html>", style);

        panel.add(label, BorderLayout.NORTH);
        panel.add(button, BorderLayout.CENTER);
        panel.setBounds(xPos, yPos, 150, 70);

        elements.put(name, button);
        button.addActionListener(e -> handleSubmit(name));
        addComponent(panel);
        updatePosition(widthButton, heightText + 20);
    }

    /**
     * Adds a list component to the form, supporting maps, collections, or arrays as data sources.
     *
     * @param name     component identifier
     * @param title    display label
     * @param editable whether list interaction is allowed
     * @param values   list data
     * @param width    component width
     * @param height   component height
     * @param multiple whether multiple selections are allowed
     */
    public void addList(String name, String title, boolean editable, Object values, int width, int height, boolean multiple) {
        JLabel label = createLabel(title);
        Object[] dataArray;

        if (values == null) dataArray = new Object[0];
        else if (values instanceof Collection<?> coll) dataArray = coll.toArray();
        else if (values instanceof Map<?, ?> map) dataArray = map.values().toArray();
        else if (values.getClass().isArray()) dataArray = (Object[]) values;
        else dataArray = new Object[]{values};

        JList<Object> list = new JList<>(dataArray);
        list.setEnabled(editable);
        list.setSelectionMode(multiple
                ? ListSelectionModel.MULTIPLE_INTERVAL_SELECTION
                : ListSelectionModel.SINGLE_SELECTION);

        list.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                          boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setText(value != null ? value.toString() : "");
                return this;
            }
        });

        JScrollPane scroll = new JScrollPane(list);
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(label, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        panel.setBounds(xPos, yPos, width, height);

        elements.put(name, list);
        addComponent(panel);
        updatePosition(width, height);
    }

    /**
     * Adds a red-colored error label to the form.
     */
    public void addError() {
        JLabel errorLabel = new JLabel("");
        LabelStyle style = LabelStyle.WARNING;
        errorLabel.setForeground(style.textColor);
        errorLabel.setBackground(style.backgroundColor);
        errorLabel.setFont(style.font);
        JPanel panel = new JPanel(null);
        errorLabel.setBounds(0, 0, 500, 20);
        panel.add(errorLabel);
        panel.setBounds(this.xPos, this.yPos, 500, 20);
        elements.put("ERROR", errorLabel);
        addComponent(panel);
        updatePosition(0, 30);
    }

    /**
     * Adds a green-colored success message label to the form.
     */
    public void addSuccess() {
        JLabel successLabel = new JLabel("");
        LabelStyle style = LabelStyle.SUCCESS;
        successLabel.setForeground(style.textColor);
        successLabel.setBackground(style.backgroundColor);
        successLabel.setFont(style.font);
        JPanel panel = new JPanel(null);
        successLabel.setBounds(0, 0, 500, 20);
        panel.add(successLabel);
        panel.setBounds(this.xPos, this.yPos, 500, 20);
        elements.put("SUCCESS", successLabel);
        addComponent(panel);
        updatePosition(0, 30);
    }

    /**
     * Displays a typed input dialog and returns the user input converted to the given type.
     *
     * @param title   dialog title
     * @param message message text
     * @param type    expected return type (String, Integer, etc.)
     * @param <T>     generic type of return value
     * @return user input converted to {@code T}, or null if cancelled/invalid
     */
    @SuppressWarnings("unchecked")
    public <T> T showInputDialog(String title, String message, Class<T> type) {
        String value = JOptionPane.showInputDialog(null, message, title, JOptionPane.QUESTION_MESSAGE);
        if (value == null || value.isBlank())
            return null;
        try {
            if (type == Integer.class) {
                return (T) Integer.valueOf(value.trim());
            } else if (type == Double.class) {
                return (T) Double.valueOf(value.trim());
            } else if (type == Float.class) {
                return (T) Float.valueOf(value.trim());
            } else if (type == Long.class) {
                return (T) Long.valueOf(value.trim());
            } else if (type == Boolean.class) {
                return (T) Boolean.valueOf(value.trim());
            } else if (type == String.class) {
                return (T) value.trim();
            } else {
                throw new IllegalArgumentException("Unsupported type: " + type.getName());
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid input for " + type.getSimpleName() + ": " + value, "Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    // ---- Value Handling and Utility Methods ----

    /**
     * Returns the textual value of a named component.
     *
     * @param name component identifier
     * @return current text or selected value, or empty string if not applicable
     */
    public String getValue(String name) {
        JComponent comp = elements.get(name);
        if (comp instanceof JPanel panel) {
            for (Component c : panel.getComponents()) {
                if (c instanceof JTextField tf) return tf.getText();
                if (c instanceof JTextArea ta) return ta.getText();
            }
        } else if (comp instanceof JTextField tf) return tf.getText();
        else if (comp instanceof JTextArea ta) return ta.getText();
        else if (comp instanceof JList list)
            return list.getSelectedValue() != null ? list.getSelectedValue().toString() : "";
        return "";
    }

    /**
     * Sets the text or content of a named component.
     *
     * @param name  component identifier
     * @param value new value to set
     */
    public void setValue(String name, String value) {
        JComponent comp = elements.get(name);
        if (comp instanceof JTextComponent tc) {
            tc.setText(value);
        } else if (comp instanceof JLabel label) {
            label.setText(value);
        } else if (comp instanceof JList<?> jList) {
            @SuppressWarnings("unchecked") JList<Object> list = (JList<Object>) jList;
            if (value != null && !value.isEmpty()) {
                list.setListData(new Object[]{value});
            } else {
                list.setListData(new Object[0]);
            }
        } else if (comp instanceof JPanel panel) {
            for (Component c : panel.getComponents()) {
                if (c instanceof JLabel lbl) {
                    lbl.setText(value);
                    break;
                }
            }
        }
    }

    /**
     * Sets the data of a list component.
     *
     * @param name   list identifier
     * @param values new data source (array, map, or collection)
     */

    @SuppressWarnings("unchecked")
    public void setListData(String name, Object values) {
        JComponent comp = elements.get(name);
        if (!(comp instanceof JList list)) return;
        Object[] dataArray;
        if (values == null) dataArray = new Object[0];
        else if (values instanceof Collection<?> coll) dataArray = coll.toArray();
        else if (values instanceof Map<?, ?> map) dataArray = map.values().toArray();
        else if (values.getClass().isArray()) dataArray = (Object[]) values;
        else dataArray = new Object[]{values};
        list.setListData(dataArray);
    }

    /**
     * Returns the selected value of a list component.
     *
     * @param name list identifier
     * @param <T>  type of expected return value
     * @return selected value, or null if none
     */
    @SuppressWarnings("unchecked")
    public <T> T getSelectedValue(String name) {
        JComponent comp = elements.get(name);
        if (comp instanceof JList<?> list) return (T) list.getSelectedValue();
        if (comp instanceof JPanel panel) {
            for (Component c : panel.getComponents()) {
                if (c instanceof JList<?> list2) return (T) list2.getSelectedValuesList();
            }
        }
        return null;
    }

    /**
     * Returns all selected values in a list.
     *
     * @param name list identifier
     * @param <T>  generic return type
     * @return list of selected values (empty if none)
     */
    @SuppressWarnings("unchecked")
    public <T> List<T> getSelectedValues(String name) {
        JComponent comp = elements.get(name);
        if (comp instanceof JList<?> list) return (List<T>) list.getSelectedValuesList();
        if (comp instanceof JPanel panel) {
            for (Component c : panel.getComponents()) {
                if (c instanceof JList<?> list2) return (List<T>) list2.getSelectedValuesList();
            }
        }
        return List.of();
    }

    /**
     * Returns a component by name and type.
     *
     * @param name component identifier
     * @param type expected type
     * @param <T>  component class type
     * @return component instance, or null if not found
     */
    public <T> T getComponent(String name, Class<T> type) {
        JComponent comp = elements.get(name);
        if (comp == null) return null;
        if (type.isInstance(comp)) return type.cast(comp);
        if (comp instanceof JPanel panel) {
            for (Component c : panel.getComponents()) {
                if (type.isInstance(c)) return type.cast(c);
                if (c instanceof JPanel panel2) {
                    for (Component c2 : panel2.getComponents()) {
                        if (type.isInstance(c2)) return type.cast(c2);
                    }
                }
            }
        }
        return null;
    }

    /**
     * Sets which button will close the form upon activation.
     *
     * @param name button identifier
     */
    public void setCloseButton(String name) {
        closeButton = name;
    }

    // ---- Private Helper Methods ----

    /**
     * Creates a button with style effects for hover, press, and release.
     *
     * @param text  button text
     * @param style button visual style
     * @return configured {@link JButton}
     */
    private JButton createStyledButton(String text, ButtonStyle style) {
        JButton button = new JButton(text);
        button.setFont(style.font);
        button.setForeground(style.textColor);
        button.setBackground(style.primaryColor);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setBorder(new LineBorder(style.pressedColor, 1, true));
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(style.hoverColor);
            }

            public void mouseExited(MouseEvent e) {
                button.setBackground(style.primaryColor);
            }

            public void mousePressed(MouseEvent e) {
                button.setBackground(style.pressedColor);
            }

            public void mouseReleased(MouseEvent e) {
                button.setBackground(button.getBounds().contains(e.getPoint()) ? style.hoverColor : style.primaryColor);
            }
        });
        button.setBounds(xPos, yPos, widthButton, 70 + 20);
        return button;
    }

    /**
     * Creates a label with the default font and style.
     *
     * @param text label text
     * @return configured {@link JLabel}
     */
    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font(fontName, Font.BOLD, fontSize));
        return label;
    }

    /**
     * Adds a new component to the main panel and triggers repaint.
     *
     * @param comp component to add
     */
    private void addComponent(JComponent comp) {
        panelMain.add(comp);
        panelMain.revalidate();
        panelMain.repaint();
        if (frame != null) frame.repaint();
    }

    /**
     * Updates position tracking after adding a component.
     *
     * @param width  component width
     * @param height component height
     */
    private void updatePosition(int width, int height) {
        if (isHorizontal) xPos += width + widthGap;
        else yPos += height + 3;
    }

    /**
     * Handles a button click event and delegates to {@link FormulaireInt#submit(Formulaire, String)}.
     *
     * @param name button identifier
     */
    private void handleSubmit(String name) {
        try {
            if (app != null) app.submit(this, name);
            if (name.equals(closeButton) && frame != null) close();
        } catch (Exception ex) {
            ex.printStackTrace();
            if (synchrone) {
                if (frame != null) close();
                formException = ex;
                unlock();
            }
        }
    }

    /**
     * Blocks execution until {@link #unlock()} is called (synchronous mode).
     */
    private void waitForUnlock() {
        synchronized (lock) {
            try {
                lock.wait();
            } catch (InterruptedException ignored) {
            }
        }
    }

    /**
     * Unlocks the form, allowing synchronous operations to resume.
     */
    private void unlock() {
        synchronized (lock) {
            lock.notify();
        }
    }
}
