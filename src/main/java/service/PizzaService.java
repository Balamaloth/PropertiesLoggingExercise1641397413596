package service;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.infy.exception.InfyAcademyException;

import model.Foodie;
import model.Pizza;
import validator.PizzaValidator;

public class PizzaService {
	private static final Log LOGGER = LogFactory.getLog(PizzaService.class);

	public Double purchasePizza(Foodie foodie) throws InfyAcademyException {
		try {
			PizzaValidator pizzaValidator = new PizzaValidator();
			pizzaValidator.validate(foodie);
			Double totalCost = this.calculateCost(foodie.getPizzasOrdered());
			if (totalCost > foodie.getWalletBalance()) {
				throw new InfyAcademyException("Service.INSUFFICIENT_WALLET_BALANCE");
			}
			LOGGER.info("Foodie " + foodie.getName() + " ordered pizzas for a total cost of " + totalCost);
			return totalCost;
		} catch (InfyAcademyException exception) {
			LOGGER.error(exception.toString(), exception);
			throw exception;
		} catch (RuntimeException exception) {
			LOGGER.error(exception.toString(), exception);
			throw exception;
		}
	}
	
	//return the total cost of all the Pizza objects in the List
	public Double calculateCost(List<Pizza> pizzasOrdered) {
		try {
			return pizzasOrdered.stream().mapToDouble(pizza -> pizza.getCost()).sum();
		} catch (RuntimeException exception) {
			LOGGER.error(exception.toString(), exception);
			throw exception;
		}
	}
}
