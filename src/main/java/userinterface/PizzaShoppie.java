package userinterface;

import java.util.ArrayList;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Properties;

import org.apache.commons.logging.LogFactory;
import org.apache.commons.logging.Log;

import com.infy.exception.InfyAcademyException;

import model.Foodie;
import model.Pizza;
import model.PizzaSize;
import service.PizzaService;

public class PizzaShoppie {
	private static final Log LOGGER = LogFactory.getLog(PizzaShoppie.class);
	public static void main(String[] args) {
		Properties properties = new Properties();
		try (InputStream input = PizzaShoppie.class.getClassLoader()
				.getResourceAsStream("configuration.properties")) {
			if (input == null) {
				throw new IOException("configuration.properties was not found");
			}
			properties.load(input);

			List<Pizza> pizzasOrdered = new ArrayList<>();
			String[] pizzaSizes = properties.getProperty("pizza.sizes", "").split(",");
			for (String pizzaSize : pizzaSizes) {
				if (!pizzaSize.trim().isEmpty()) {
					pizzasOrdered.add(new Pizza(PizzaSize.valueOf(pizzaSize.trim().toUpperCase())));
				}
			}
			Foodie foodie = new Foodie(properties.getProperty("foodie.name"),
					Double.valueOf(properties.getProperty("foodie.walletBalance")), pizzasOrdered);
			PizzaService pizzaService = new PizzaService();
			try {
				Double totalCost = pizzaService.purchasePizza(foodie);
				LOGGER.info(properties.getProperty("PizzaShoppie.ORDER_SUCCESS") + totalCost);
			} catch (InfyAcademyException exception) {
				String message = properties.getProperty(exception.getMessage());
				if (message == null) {
					LOGGER.error(exception.toString(), exception);
				} else {
					LOGGER.info(message);
				}
			}
		} catch (IOException | RuntimeException exception) {
			LOGGER.error(exception.toString(), exception);
		}
	}
}
