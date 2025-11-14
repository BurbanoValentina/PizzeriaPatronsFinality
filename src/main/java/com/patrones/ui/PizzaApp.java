package com.patrones.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JToggleButton;
import javax.swing.SwingUtilities;

import com.patrones.dao.PizzaDAO;
import com.patrones.model.Pizza;
import com.patrones.observer.DuplicationPublisher;
import com.patrones.service.PizzaService;

public class PizzaApp extends JFrame {

	private static final long serialVersionUID = 1L;
	private static final Color TILE_COLOR = new Color(245, 245, 245);
	private static final Color TILE_SELECTED_COLOR = new Color(255, 224, 178);

	private final List<String> ingredientCatalog = List.of(
		"Cerdo",
		"Jamón",
		"Pepperoni",
		"Tocineta",
		"Pollo",
		"Tomate",
		"Pimentón",
		"Maíz",
		"Jalapeño",
		"Champiñón",
		"Piña",
		"Cebolla",
		"Orégano",
		"Cheddar",
		"Pepinillos"
	);

	private final Map<String, JToggleButton> ingredientToggleButtons = new LinkedHashMap<>();
	private final DefaultListModel<String> ingredientListModel = new DefaultListModel<>();
	private final JList<String> ingredientList = new JList<>(ingredientListModel);
	private final JTextField txtPizzaName = new JTextField();
	private final JTextArea log = new JTextArea(6, 40);

	private final PizzaDAO pizzaDAO = new PizzaDAO();
	private final DuplicationPublisher duplicationPublisher = new DuplicationPublisher();
	private final PizzaService service = new PizzaService(duplicationPublisher);

	private Pizza current = new Pizza("");

	public PizzaApp() {
		setTitle("Creador de pizzas");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setContentPane(buildMainPanel());
		duplicationPublisher.addListener((original, copy) ->
			log.append("Evento de duplicación: " + original.getName() + " → " + copy.getName() + System.lineSeparator())
		);
		pack();
		setLocationRelativeTo(null);
	}

	private JPanel buildMainPanel() {
		JPanel main = new JPanel(new BorderLayout(12, 12));
		main.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
		main.add(buildTopPanel(), BorderLayout.NORTH);
		main.add(buildCenterPanel(), BorderLayout.CENTER);
		main.add(buildBottomPanel(), BorderLayout.SOUTH);
		return main;
	}

	private JPanel buildTopPanel() {
		JPanel container = new JPanel(new BorderLayout(8, 8));
		JPanel namePanel = new JPanel(new BorderLayout(8, 8));
		namePanel.add(new JLabel("Nombre de la pizza:"), BorderLayout.WEST);
		namePanel.add(txtPizzaName, BorderLayout.CENTER);
		container.add(namePanel, BorderLayout.NORTH);
		container.add(buildIngredientGrid(), BorderLayout.CENTER);
		return container;
	}

	private JPanel buildIngredientGrid() {
		JPanel grid = new JPanel(new GridLayout(0, 5, 6, 6));
		for (String ingredient : ingredientCatalog) {
			JToggleButton toggle = createIngredientTile(ingredient);
			ingredientToggleButtons.put(ingredient, toggle);
			grid.add(toggle);
		}
		grid.setBorder(BorderFactory.createTitledBorder("Selecciona ingredientes"));
		return grid;
	}

	private JToggleButton createIngredientTile(String displayName) {
		JToggleButton button = new JToggleButton(displayName);
		button.setFocusPainted(false);
		button.setBackground(TILE_COLOR);
		button.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
		button.setPreferredSize(new Dimension(100, 60));
		button.addActionListener(e -> {
			updateTileStyle(button);
			rebuildPizzaFromSelection();
		});
		return button;
	}

	private void updateTileStyle(JToggleButton button) {
		button.setBackground(button.isSelected() ? TILE_SELECTED_COLOR : TILE_COLOR);
	}

	private void rebuildPizzaFromSelection() {
		List<String> selectedIngredients = getSelectedIngredientNames();
		ingredientListModel.clear();
		for (String name : selectedIngredients) {
			ingredientListModel.addElement(name);
		}
		String pizzaName = txtPizzaName.getText().trim();
		if (!selectedIngredients.isEmpty() && !pizzaName.isBlank()) {
			current = createPizzaFromSelection(pizzaName, selectedIngredients);
		} else {
			current = new Pizza(pizzaName);
		}
	}

	private List<String> getSelectedIngredientNames() {
		List<String> selected = new ArrayList<>();
		for (var entry : ingredientToggleButtons.entrySet()) {
			if (entry.getValue().isSelected()) {
				selected.add(entry.getKey());
			}
		}
		return selected;
	}

	private Pizza createPizzaFromSelection(String name, List<String> selected) {
		Pizza.Builder builder = new Pizza.Builder().name(name);
		for (String ingredient : selected) {
			applyIngredient(builder, ingredient);
		}
		return builder.build();
	}

	private void applyIngredient(Pizza.Builder builder, String ingredient) {
		switch (ingredient) {
			case "Cerdo" -> builder.withCerdo(true);
			case "Jamón" -> builder.withJamon(true);
			case "Pepperoni" -> builder.withPepperoni(true);
			case "Tocineta" -> builder.withTocineta(true);
			case "Pollo" -> builder.withPollo(true);
			case "Tomate" -> builder.withTomate(true);
			case "Pimentón" -> builder.withPimenton(true);
			case "Maíz" -> builder.withMaiz(true);
			case "Jalapeño" -> builder.withJalapeno(true);
			case "Champiñón" -> builder.withChampinon(true);
			case "Piña" -> builder.withPina(true);
			case "Cebolla" -> builder.withCebolla(true);
			case "Orégano" -> builder.withOregano(true);
			case "Cheddar" -> builder.withCheddar(true);
			case "Pepinillos" -> builder.withPepinillos(true);
			default -> throw new IllegalArgumentException("Ingrediente no soportado: " + ingredient);
		}
	}

	private void refreshIngredientList() {
		ingredientListModel.clear();
		for (String name : current.getSelectedIngredients()) {
			ingredientListModel.addElement(name);
		}
	}

	private void syncSelectionWithPizza(Pizza pizza) {
		for (var entry : ingredientToggleButtons.entrySet()) {
			JToggleButton button = entry.getValue();
			boolean selected = pizzaHasIngredient(pizza, entry.getKey());
			button.setSelected(selected);
			updateTileStyle(button);
		}
		current = pizza;
		txtPizzaName.setText(pizza.getName());
		refreshIngredientList();
	}

	private boolean pizzaHasIngredient(Pizza pizza, String ingredient) {
		return switch (ingredient) {
			case "Cerdo" -> pizza.isWithCerdo();
			case "Jamón" -> pizza.isWithJamon();
			case "Pepperoni" -> pizza.isWithPepperoni();
			case "Tocineta" -> pizza.isWithTocineta();
			case "Pollo" -> pizza.isWithPollo();
			case "Tomate" -> pizza.isWithTomate();
			case "Pimentón" -> pizza.isWithPimenton();
			case "Maíz" -> pizza.isWithMaiz();
			case "Jalapeño" -> pizza.isWithJalapeno();
			case "Champiñón" -> pizza.isWithChampinon();
			case "Piña" -> pizza.isWithPina();
			case "Cebolla" -> pizza.isWithCebolla();
			case "Orégano" -> pizza.isWithOregano();
			case "Cheddar" -> pizza.isWithCheddar();
			case "Pepinillos" -> pizza.isWithPepinillos();
			default -> false;
		};
	}

	private void onDuplicatePizza() {
		List<String> selected = getSelectedIngredientNames();
		if (selected.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Selecciona al menos un ingrediente.", "Aviso",
				JOptionPane.WARNING_MESSAGE);
			return;
		}
		String currentName = txtPizzaName.getText().trim();
		if (currentName.isBlank()) {
			JOptionPane.showMessageDialog(this, "Asigna un nombre a la pizza antes de duplicarla.",
				"Aviso", JOptionPane.WARNING_MESSAGE);
			return;
		}
		current = createPizzaFromSelection(currentName, selected);
		refreshIngredientList();
		String newName = JOptionPane.showInputDialog(this, "Nombre para la copia:");
		if (newName == null) {
			return;
		}
		String trimmedName = newName.trim();
		if (trimmedName.isEmpty()) {
			JOptionPane.showMessageDialog(this, "El nombre de la pizza no puede estar vacío.",
				"Aviso", JOptionPane.WARNING_MESSAGE);
			return;
		}
		Pizza copy = service.duplicateIngredients(current, trimmedName);
		try {
			pizzaDAO.save(copy);
			syncSelectionWithPizza(copy);
			txtPizzaName.setText(currentName);
			log.append("Duplicada pizza: " + copy.getName() + System.lineSeparator());
		} catch (SQLException ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void onSavePizza() {
		List<String> selected = getSelectedIngredientNames();
		if (selected.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Selecciona al menos un ingrediente.", "Aviso",
				JOptionPane.WARNING_MESSAGE);
			return;
		}
		String name = txtPizzaName.getText().trim();
		if (name.isBlank()) {
			JOptionPane.showMessageDialog(this, "Ingresa un nombre para la pizza.", "Aviso",
				JOptionPane.WARNING_MESSAGE);
			return;
		}
		current = createPizzaFromSelection(name, selected);
		refreshIngredientList();
		try {
			pizzaDAO.save(current);
			log.append("Guardada pizza: " + current.getName() + " con "
				+ current.getSelectedIngredients().size() + " ingredientes" + System.lineSeparator());
			clearSelection();
		} catch (SQLException ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	private JPanel buildCenterPanel() {
		JPanel panel = new JPanel(new BorderLayout(8, 8));
		panel.setBorder(BorderFactory.createTitledBorder("Ingredientes seleccionados"));
		ingredientList.setVisibleRowCount(12);
		panel.add(new JScrollPane(ingredientList), BorderLayout.CENTER);
		return panel;
	}

	private JPanel buildBottomPanel() {
		JPanel panel = new JPanel(new BorderLayout(8, 8));
		JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
		buttons.add(new JButton(new AbstractAction("Duplicar pizza") {
			private static final long serialVersionUID = 1L;
			@Override
			public void actionPerformed(ActionEvent e) {
				onDuplicatePizza();
			}
		}));
		buttons.add(new JButton(new AbstractAction("Guardar") {
			private static final long serialVersionUID = 1L;
			@Override
			public void actionPerformed(ActionEvent e) {
				onSavePizza();
			}
		}));
		panel.add(buttons, BorderLayout.NORTH);
		log.setEditable(false);
		log.setLineWrap(true);
		log.setWrapStyleWord(true);
		log.setBorder(BorderFactory.createTitledBorder("Eventos"));
		panel.add(new JScrollPane(log), BorderLayout.CENTER);
		return panel;
	}

	private void clearSelection() {
		for (JToggleButton button : ingredientToggleButtons.values()) {
			button.setSelected(false);
			updateTileStyle(button);
		}
		txtPizzaName.setText("");
		rebuildPizzaFromSelection();
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> new PizzaApp().setVisible(true));
	}
}
