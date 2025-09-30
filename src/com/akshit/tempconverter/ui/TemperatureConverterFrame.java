package com.akshit.tempconverter.ui;

import com.akshit.tempconverter.TemperatureConverter;
import com.akshit.tempconverter.TemperatureConverter.Unit;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.text.DecimalFormat;

public class TemperatureConverterFrame extends JFrame {
    private final JTextField inputField;
    private final JComboBox<Unit> fromUnitCombo;
    private final JComboBox<Unit> toUnitCombo;
    private final JButton swapButton;
    private final JButton convertButton;
    private final JLabel resultLabel;
    private final DefaultListModel<String> historyModel;
    private final JList<String> historyList;
    private final JButton clearHistoryButton;
    private final JToggleButton themeToggle;

    private final DecimalFormat decimalFormat = new DecimalFormat("#,##0.###");

    public TemperatureConverterFrame() {
        super("Temperature Converter");

        inputField = new JTextField();
        fromUnitCombo = new JComboBox<>(Unit.values());
        toUnitCombo = new JComboBox<>(Unit.values());
        swapButton = new ThemedButton("↔ Swap", ThemedButton.Variant.SECONDARY);
        convertButton = new ThemedButton("Convert", ThemedButton.Variant.PRIMARY);
        resultLabel = new JLabel("Enter a value and click Convert");
        historyModel = new DefaultListModel<>();
        historyList = new JList<>(historyModel);
        clearHistoryButton = new JButton("Clear History");
        themeToggle = new JToggleButton("Dark mode");

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(760, 520));
        setLocationByPlatform(true);

        configureComponents();
        setContentPane(buildContent());
        wireEvents();
        applyTheme();
    }

    private void configureComponents() {
        inputField.setColumns(12);
        inputField.putClientProperty("JTextField.placeholderText", "e.g. 36.6");
        Font baseFont = UIManager.getFont("Label.font");
        if (baseFont == null) {
            baseFont = new JLabel().getFont();
        }
        inputField.setFont(baseFont.deriveFont(16f));

        Font labelFont = baseFont.deriveFont(Font.PLAIN, 14f);
        resultLabel.setFont(baseFont.deriveFont(Font.BOLD, 18f));
        historyList.setVisibleRowCount(10);
        historyList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        historyList.setFont(baseFont.deriveFont(13f));

        fromUnitCombo.setFont(labelFont);
        toUnitCombo.setFont(labelFont);
        swapButton.setFont(labelFont);
        convertButton.setFont(labelFont);
        clearHistoryButton.setFont(labelFont);
        themeToggle.setFont(labelFont);

        clearHistoryButton.setText("Clear History");
        clearHistoryButton.setBorder(new LineBorder(Theme.danger()));
        clearHistoryButton.setBackground(Theme.danger());
        clearHistoryButton.setForeground(Color.WHITE);
        clearHistoryButton.setFocusPainted(false);
    }

    private JPanel buildContent() {
        JPanel root = new JPanel(new BorderLayout(16, 16));
        root.setBorder(new EmptyBorder(16, 16, 16, 16));

        GradientHeader header = new GradientHeader("Temperature Converter");
        JLabel title = header.getTitleLabel();
        Font headerBase = UIManager.getFont("Label.font");
        if (headerBase == null) { headerBase = new JLabel().getFont(); }
        title.setFont(Theme.titleFont(headerBase));
        header.add(themeToggle, BorderLayout.EAST);

        RoundedPanel inputCard = new RoundedPanel();
        inputCard.setLayout(new GridBagLayout());
        inputCard.setBorder(new EmptyBorder(16, 16, 16, 16));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridy = 0;

        gbc.gridx = 0;
        JLabel valueLabel = new JLabel("Value");
        inputCard.add(valueLabel, gbc);
        gbc.gridx = 1;
        inputCard.add(inputField, gbc);

        gbc.gridy = 1;
        gbc.gridx = 0;
        JLabel fromLabel = new JLabel("From");
        inputCard.add(fromLabel, gbc);
        gbc.gridx = 1;
        inputCard.add(fromUnitCombo, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        JLabel toLabel = new JLabel("To");
        inputCard.add(toLabel, gbc);
        gbc.gridx = 1;
        inputCard.add(toUnitCombo, gbc);

        gbc.gridy = 3;
        gbc.gridx = 0;
        inputCard.add(swapButton, gbc);
        gbc.gridx = 1;
        inputCard.add(convertButton, gbc);

        RoundedPanel resultCard = new RoundedPanel();
        resultCard.setLayout(new FlowLayout(FlowLayout.LEFT));
        resultCard.setBorder(new EmptyBorder(12, 16, 12, 16));
        resultCard.add(resultLabel);

        RoundedPanel historyCard = new RoundedPanel();
        historyCard.setLayout(new BorderLayout(8, 8));
        historyCard.setBorder(new EmptyBorder(12, 12, 12, 12));
        JLabel historyTitle = new JLabel("History");
        Font baseFont = UIManager.getFont("Label.font");
        if (baseFont == null) { baseFont = new JLabel().getFont(); }
        historyTitle.setFont(baseFont.deriveFont(Font.BOLD, 14f));
        historyCard.add(historyTitle, BorderLayout.NORTH);
        historyCard.add(new JScrollPane(historyList), BorderLayout.CENTER);
        JPanel historyButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        historyButtons.add(clearHistoryButton);
        historyCard.add(historyButtons, BorderLayout.SOUTH);

        JPanel center = new JPanel(new BorderLayout(16, 16));
        center.add(inputCard, BorderLayout.WEST);
        center.add(historyCard, BorderLayout.CENTER);

        JPanel rootContent = new JPanel(new BorderLayout(12, 12));
        rootContent.add(header, BorderLayout.NORTH);
        rootContent.add(resultCard, BorderLayout.SOUTH);
        root.add(rootContent, BorderLayout.NORTH);
        root.add(center, BorderLayout.CENTER);

        return root;
    }

    private void wireEvents() {
        convertButton.addActionListener(e -> doConvert());
        swapButton.addActionListener(e -> doSwap());
        clearHistoryButton.addActionListener(e -> historyModel.clear());
        themeToggle.addActionListener(e -> {
            Theme.toggle();
            themeToggle.setText(Theme.getMode() == Theme.Mode.DARK ? "Light mode" : "Dark mode");
            applyTheme();
            repaint();
        });

        inputField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    doConvert();
                }
            }
        });
    }

    private void applyTheme() {
        getContentPane().setBackground(Theme.bg());
        setBackground(Theme.bg());
        updateColorsRecursively(this);
    }

    private void updateColorsRecursively(Component component) {
        if (component instanceof JLabel label) {
            label.setForeground(Theme.textPrimary());
        }
        if (component instanceof JPanel panel) {
            if (panel instanceof RoundedPanel) {
                panel.setBackground(Theme.card());
                panel.setBorder(new LineBorder(Theme.border()));
            } else {
                panel.setBackground(Theme.bg());
            }
        }
        if (component instanceof JList<?> list) {
            list.setBackground(Theme.card());
            list.setForeground(Theme.textPrimary());
            list.setSelectionBackground(new Color(Theme.accent().getRGB() & 0x22FFFFFF, true));
            list.setSelectionForeground(Theme.textPrimary());
        }
        if (component instanceof JButton button) {
            // leave styling to the helper methods
        }
        if (component instanceof Container container) {
            for (Component child : container.getComponents()) {
                updateColorsRecursively(child);
            }
        }
    }

    private void stylePrimaryButton(AbstractButton button) {
        button.setBackground(Theme.accent());
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(new LineBorder(Theme.accent()));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private void styleSecondaryButton(AbstractButton button) {
        button.setBackground(Theme.card());
        button.setForeground(Theme.textPrimary());
        button.setFocusPainted(false);
        button.setBorder(new LineBorder(Theme.border()));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private void styleDangerButton(AbstractButton button) {
        button.setBackground(Theme.danger());
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(new LineBorder(Theme.danger()));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private void doSwap() {
        int fromIndex = fromUnitCombo.getSelectedIndex();
        int toIndex = toUnitCombo.getSelectedIndex();
        fromUnitCombo.setSelectedIndex(toIndex);
        toUnitCombo.setSelectedIndex(fromIndex);
    }

    private void doConvert() {
        String text = inputField.getText().trim();
        if (text.isEmpty()) {
            showError("Please enter a number to convert.");
            return;
        }

        double value;
        try {
            value = Double.parseDouble(text);
        } catch (NumberFormatException ex) {
            showError("Invalid number. Examples: -40, 0, 36.6, 100");
            return;
        }

        Unit from = (Unit) fromUnitCombo.getSelectedItem();
        Unit to = (Unit) toUnitCombo.getSelectedItem();

        if (from == null || to == null) {
            showError("Please select both units.");
            return;
        }

        double result = TemperatureConverter.convert(value, from, to);
        String resultText = decimalFormat.format(result);
        resultLabel.setText(value + " " + unitSymbol(from) + " = " + resultText + " " + unitSymbol(to));
        historyModel.addElement(value + " " + unitSymbol(from) + " -> " + resultText + " " + unitSymbol(to));
    }

    private void showError(String message) {
        resultLabel.setText(message);
    }

    private String unitSymbol(Unit unit) {
        return switch (unit) {
            case CELSIUS -> "°C";
            case FAHRENHEIT -> "°F";
            case KELVIN -> "K";
        };
    }
}


