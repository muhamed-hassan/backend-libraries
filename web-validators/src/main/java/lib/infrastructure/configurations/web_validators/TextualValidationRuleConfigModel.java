package lib.infrastructure.configurations.web_validators;

public class TextualValidationRuleConfigModel extends ValidationRuleConfigModel {

	private String requiredMessage; 
	
	private String validationRegexPattern;

	public String getRequiredMessage() {
		return requiredMessage;
	}

	public void setRequiredMessage(String requiredMessage) {
		this.requiredMessage = requiredMessage;
	}

	public String getValidationRegexPattern() {
		return validationRegexPattern;
	}

	public void setValidationRegexPattern(String validationRegexPattern) {
		this.validationRegexPattern = validationRegexPattern;
	}
	
}
