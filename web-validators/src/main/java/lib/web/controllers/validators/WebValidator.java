package lib.web.controllers.validators;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;

import lib.infrastructure.configurations.web_validators.NumericValidationRuleConfigModel;
import lib.infrastructure.configurations.web_validators.TextualValidationRuleConfigModel;
import lib.infrastructure.configurations.web_validators.ValidationRuleConfigModel;
import lib.infrastructure.configurations.web_validators.ValidatorConfigModel;
import lib.infrastructure.configurations.web_validators.ValidatorsSettings;
import lib.persistence.entities.web_validators.NumericValidationRule.ComparisonOperator;
import lib.web.controllers.error_handler.WebValidationException;

public abstract class WebValidator {
	
	@Autowired
	private ValidatorsSettings validatorsSettings;
	
	private LinkedHashMap<String, ValidationRuleConfigModel> validationRules;
	
	@PostConstruct
	public void initValidationRules() {
		
		LinkedHashMap<ValidatorConfigModel, LinkedHashMap<String, ValidationRuleConfigModel>> validators = 
				validatorsSettings.getValidators();
		
		Iterator<Map.Entry<ValidatorConfigModel, LinkedHashMap<String, ValidationRuleConfigModel>>> iterator = 
				validators.entrySet().iterator();
		
		while (iterator.hasNext()) {
			
			Map.Entry<ValidatorConfigModel, LinkedHashMap<String, ValidationRuleConfigModel>> entry = 
					iterator.next();
			
			if (entry.getKey().getName().equals(this.getClass().getSimpleName())) {
				
				validationRules = entry.getValue();
				break;
			}		    
		}
	}
	
	protected <M> LinkedHashMap<String, String> initializeModelValidation(M model) {
		
		LinkedHashMap<String, String> errors = new LinkedHashMap<String, String>(0);
		
		try {

			Method[] functionsOfTheModel = model.getClass().getMethods();
			for (int cursor = 0; cursor < functionsOfTheModel.length; cursor++) {

				Method function = functionsOfTheModel[cursor];
				String functionName = function.getName();
				if (functionName.startsWith("get") && function.getDeclaringClass() != Object.class) {

					String fieldName = functionName.substring(3);
					fieldName = Character.toLowerCase(fieldName.charAt(0)) + fieldName.substring(1);
					Object retrievedValue = functionsOfTheModel[cursor].invoke(model);
					
					ValidationRuleConfigModel validationRuleConfigModel = validationRules.get(fieldName);
					String errorMessage = null;
					
					if (validationRuleConfigModel instanceof TextualValidationRuleConfigModel) {
						
						TextualValidationRuleConfigModel textualValidationRuleConfigModel = (TextualValidationRuleConfigModel) validationRuleConfigModel;
						errorMessage = validateTextualValue((String) retrievedValue, textualValidationRuleConfigModel); 
												
					} else if (validationRuleConfigModel instanceof NumericValidationRuleConfigModel) {
						
						NumericValidationRuleConfigModel numericValidationRuleConfigModel = (NumericValidationRuleConfigModel) validationRuleConfigModel;						
						errorMessage = validateNumericValue((float) retrievedValue, numericValidationRuleConfigModel);
						
					}
					
					if (errorMessage != null) {
						errors.put(fieldName, errorMessage);
					}
				}
			}

		} catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | SecurityException e) {}
		
		return errors;
	}
	
	protected void finalizeValidation(LinkedHashMap<String, String> errors) {
		
		if (!errors.isEmpty()) {	
			
			WebValidationException webValidationException = new WebValidationException();
			webValidationException.setErrors(errors);
			throw webValidationException;
		}
	}
	
	private boolean doesItHasAnEmptyValue(String textualValue) {
		
		return textualValue == null || textualValue.isEmpty();
	}
	
	private String validateTextualValue(String textualValue, TextualValidationRuleConfigModel textualValidationRuleConfigModel) {
		
		String errorMessage = null;
		if (doesItHasAnEmptyValue(textualValue)) {	
			
			errorMessage = textualValidationRuleConfigModel.getRequiredMessage();			
		} else {			
			
			textualValue = textualValue.trim();
			if (!textualValue.matches(textualValidationRuleConfigModel.getValidationRegexPattern())) {
				errorMessage = textualValidationRuleConfigModel.getValidationMessage();
			}			
		}
		
		return errorMessage;
	}
	
	private String validateNumericValue(float fieldValue, NumericValidationRuleConfigModel numericValidationRuleConfigModel) {
		
		boolean invalidNumericValue = false;
		
		if (ComparisonOperator.EQ.getOperator().equals(numericValidationRuleConfigModel.getValidationComparisonOperator())) {
		
			invalidNumericValue = fieldValue == numericValidationRuleConfigModel.getValidationThresholdValue();
			
		} else if (ComparisonOperator.NE.getOperator().equals(numericValidationRuleConfigModel.getValidationComparisonOperator())) {
			
			invalidNumericValue = fieldValue != numericValidationRuleConfigModel.getValidationThresholdValue();
			
		} else if (ComparisonOperator.GE.getOperator().equals(numericValidationRuleConfigModel.getValidationComparisonOperator())) {
			
			invalidNumericValue = fieldValue >= numericValidationRuleConfigModel.getValidationThresholdValue();
			
		} else if (ComparisonOperator.LE.getOperator().equals(numericValidationRuleConfigModel.getValidationComparisonOperator())) {
			
			invalidNumericValue = fieldValue <= numericValidationRuleConfigModel.getValidationThresholdValue();
			
		} else if (ComparisonOperator.GT.getOperator().equals(numericValidationRuleConfigModel.getValidationComparisonOperator())) {
			
			invalidNumericValue = fieldValue > numericValidationRuleConfigModel.getValidationThresholdValue();
			
		} else if (ComparisonOperator.LT.getOperator().equals(numericValidationRuleConfigModel.getValidationComparisonOperator())) {
			
			invalidNumericValue = fieldValue < numericValidationRuleConfigModel.getValidationThresholdValue();
			
		}
		
		String errorMessage = null;
		if (invalidNumericValue) {
			
			errorMessage = numericValidationRuleConfigModel.getValidationMessage();
		}
					
		return errorMessage;
	}

}
