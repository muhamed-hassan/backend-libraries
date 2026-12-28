package lib.domain.web_validators;

import java.util.ArrayList;
import java.util.LinkedHashMap;

import javax.persistence.Tuple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lib.infrastructure.configurations.web_validators.NumericValidationRuleConfigModel;
import lib.infrastructure.configurations.web_validators.TextualValidationRuleConfigModel;
import lib.infrastructure.configurations.web_validators.ValidationRuleConfigModel;
import lib.infrastructure.configurations.web_validators.ValidatorConfigModel;
import lib.persistence.entities.web_validators.NumericValidationRule;
import lib.persistence.entities.web_validators.TextualValidationRule;
import lib.persistence.entities.web_validators.ValidationRule;
import lib.persistence.repositories.web_validators.ValidationRuleRepository;
import lib.persistence.repositories.web_validators.ValidatorRepository;

@Service
public class ValidatorService {
	
	@Autowired
	private ValidatorRepository validatorRepository;
	
	@Autowired
	private ValidationRuleRepository validationRuleRepository;
	
	public LinkedHashMap<ValidatorConfigModel, LinkedHashMap<String, ValidationRuleConfigModel>> getAllValidators() {
		
		/**
		 * Key:   ValidatorConfigModel -> (id, name) of each validator entity
		 * Value: a record holding the validation rules of validator in the form of
		 *        - map of validation rules
		 *           - Key:   fieldName
		 *           - Value: instance of TextualValidationRuleConfigModel or NumericValidationRuleConfigModel  
		 */
		LinkedHashMap<ValidatorConfigModel, LinkedHashMap<String, ValidationRuleConfigModel>> transformedValidators = 
				new LinkedHashMap<ValidatorConfigModel, LinkedHashMap<String, ValidationRuleConfigModel>>();
			
		ArrayList<Tuple> validators = validatorRepository.findAllByWebServiceName(); // 0: validatorId, 1: validatorName
		ArrayList<ValidationRule> validationRules = validationRuleRepository.findAllByWebServiceName();
		for (int cursorOverValidators = 0; cursorOverValidators < validators.size(); cursorOverValidators++) {
			
			Tuple tuple = validators.get(cursorOverValidators);
			
			ValidatorConfigModel validatorConfigModel = new ValidatorConfigModel();
			validatorConfigModel.setId(tuple.get(0, Integer.class));
			validatorConfigModel.setName(tuple.get(1, String.class));
			
			LinkedHashMap<String, ValidationRuleConfigModel> transformedValidationRules = 
					new LinkedHashMap<String, ValidationRuleConfigModel>();
			for (int cursorOverValidationRules = 0; cursorOverValidationRules < validationRules.size(); cursorOverValidationRules++) {
				
				ValidationRule validationRule = validationRules.get(cursorOverValidationRules);
				if (validationRule.getValidator().getId() == validatorConfigModel.getId()) {
					
					if (validationRule instanceof TextualValidationRule) {
						
						TextualValidationRule textualValidationRule = (TextualValidationRule) validationRule;
						
						TextualValidationRuleConfigModel textualValidationRuleConfigModel = new TextualValidationRuleConfigModel();
						textualValidationRuleConfigModel.setId(textualValidationRule.getId());
						textualValidationRuleConfigModel.setValidationMessage(textualValidationRule.getValidationMessage());
						textualValidationRuleConfigModel.setRequiredMessage(textualValidationRule.getRequiredMessage());
						textualValidationRuleConfigModel.setValidationRegexPattern(textualValidationRule.getValidationRegexPattern());
						transformedValidationRules.put(textualValidationRule.getFieldName(), textualValidationRuleConfigModel);
						
					} else if (validationRule instanceof NumericValidationRule) {
						
						NumericValidationRule numericValidationRule = (NumericValidationRule) validationRule;
						
						NumericValidationRuleConfigModel numericValidationRuleConfigModel = new NumericValidationRuleConfigModel();
						numericValidationRuleConfigModel.setId(numericValidationRule.getId());
						numericValidationRuleConfigModel.setValidationMessage(numericValidationRule.getValidationMessage());
						numericValidationRuleConfigModel.setValidationComparisonOperator(numericValidationRule.getValidationComparisonOperator());
						numericValidationRuleConfigModel.setValidationThresholdValue(numericValidationRule.getValidationThresholdValue());
						transformedValidationRules.put(numericValidationRule.getFieldName(), numericValidationRuleConfigModel);
						
					}
				}
			}
						
			transformedValidators.put(validatorConfigModel, transformedValidationRules);
		}
		
		return transformedValidators;
	}

}