package validator;

import java.util.List;

import org.apache.commons.logging.LogFactory;
import org.apache.commons.logging.Log;

import com.infy.exception.InfyAcademyException;

import model.Foodie;
import model.Pizza;

public class PizzaValidator {
	private static final Log LOGGER = LogFactory.getLog(PizzaValidator.class);

	public void validate(Foodie foodie) throws InfyAcademyException {
		if (foodie == null) {
			NullPointerException exception = new NullPointerException();
			LOGGER.error(exception.toString(), exception);
			throw exception;
		}

		String errorStatus = null;
		
		if (!isValidWalletBalance(foodie.getWalletBalance())) {
			errorStatus = "Validator.INVALID_WALLET_BALANCE";
		}
		else if (!isValidPizzasOrdered(foodie.getPizzasOrdered())) {
			errorStatus = "Validator.INVALID_PIZZAS_ORDERED";
		}
		if (errorStatus != null) {
			InfyAcademyException exception = new InfyAcademyException(errorStatus);
			LOGGER.error(exception.toString(), exception);
			throw exception;
		}
	}

	public Boolean isValidWalletBalance(Double walletBalance) {
		try {
			return walletBalance != null && walletBalance > 0;
		} catch (RuntimeException exception) {
			LOGGER.error(exception.toString(), exception);
			throw exception;
		}
	}

	public Boolean isValidPizzasOrdered(List<Pizza> pizzasOrdered) {
		try {
			return pizzasOrdered != null && !pizzasOrdered.isEmpty();
		} catch (RuntimeException exception) {
			LOGGER.error(exception.toString(), exception);
			throw exception;
		}
	}
}
