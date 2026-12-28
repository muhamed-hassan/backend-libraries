package lib.infrastructure.configurations.web_validators;

import java.util.LinkedHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import lib.domain.web_validators.ValidatorService;

@Configuration
public class ValidatorsLoader {

	@Autowired
	private ValidatorService validatorService;
	
	@Bean
	public ValidatorsSettings validatorsSettings() {
		
		LinkedHashMap<ValidatorConfigModel, LinkedHashMap<String, ValidationRuleConfigModel>> validators = 
				validatorService.getAllValidators();
		
		ValidatorsSettings validatorsSettings = new ValidatorsSettings();
		validatorsSettings.setValidators(validators);
		return validatorsSettings;
	}
	
}
