package lib.infrastructure.configurations.web_validators;

import java.util.Objects;

public abstract class ValidationRuleConfigModel {

	private int id;
	
	private String validationMessage;
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getValidationMessage() {
		return validationMessage;
	}

	public void setValidationMessage(String validationMessage) {
		this.validationMessage = validationMessage;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}
		if (object == null) {
			return false;
		}
		if (getClass() != object.getClass()) {
			return false;
		}
		ValidationRuleConfigModel other = (ValidationRuleConfigModel) object;
		return id == other.getId();
	}
	
}
