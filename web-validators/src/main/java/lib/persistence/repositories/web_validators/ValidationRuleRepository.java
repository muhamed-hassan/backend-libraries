package lib.persistence.repositories.web_validators;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import lib.persistence.entities.web_validators.ValidationRule;
import lib.persistence.repositories.BaseRepository;

@Repository
public class ValidationRuleRepository extends BaseRepository<ValidationRule> {

	@Value("${spring.application.name}")
	private String applicationName;
	
	public ArrayList<ValidationRule> findAllByWebServiceName() {
		
		String webServiceNameParam = "webServiceNameParam";
		
		String dataQuery = "SELECT   validationRule " +
				           "FROM     ValidationRule validationRule " +
				           "WHERE    validationRule.validator.webService.name = :" + webServiceNameParam + " " +
				           "ORDER BY validationRule.id ASC";

		ArrayList<ValidationRule> validationRules = (ArrayList<ValidationRule>) entityManager.createQuery(dataQuery, ValidationRule.class)
																								.setParameter(webServiceNameParam, applicationName)
																								.getResultList();
		return validationRules;
	}
	
}
