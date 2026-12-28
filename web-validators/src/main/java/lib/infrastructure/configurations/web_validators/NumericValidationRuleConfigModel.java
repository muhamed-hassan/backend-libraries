package lib.infrastructure.configurations.web_validators;

public class NumericValidationRuleConfigModel extends ValidationRuleConfigModel {

	private String validationComparisonOperator;
	
	private float validationThresholdValue;
	
	public String getValidationComparisonOperator() {
		return validationComparisonOperator;
	}

	public void setValidationComparisonOperator(String validationComparisonOperator) {
		this.validationComparisonOperator = validationComparisonOperator;
	}

	public float getValidationThresholdValue() {
		return validationThresholdValue;
	}

	public void setValidationThresholdValue(float validationThresholdValue) {
		this.validationThresholdValue = validationThresholdValue;
	}
	
}
