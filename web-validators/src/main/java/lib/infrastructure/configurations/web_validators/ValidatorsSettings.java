package lib.infrastructure.configurations.web_validators;

import java.util.LinkedHashMap;

public class ValidatorsSettings {

	private LinkedHashMap<ValidatorConfigModel, LinkedHashMap<String, ValidationRuleConfigModel>> validators;

	public LinkedHashMap<ValidatorConfigModel, LinkedHashMap<String, ValidationRuleConfigModel>> getValidators() {
		return validators;
	}

	public void setValidators(LinkedHashMap<ValidatorConfigModel, LinkedHashMap<String, ValidationRuleConfigModel>> validators) {
		this.validators = validators;
	}	
	
}
