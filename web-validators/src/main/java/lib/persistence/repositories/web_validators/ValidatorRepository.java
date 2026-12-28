package lib.persistence.repositories.web_validators;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import lib.persistence.entities.web_validators.Validator;
import lib.persistence.repositories.BaseRepository;

@Repository
public class ValidatorRepository extends BaseRepository<Validator> {	

	@Value("${spring.application.name}")
	private String applicationName;
	
	public ArrayList<Object[]> findAllByWebServiceName() {
		
		String webServiceNameParam = "webServiceNameParam";
		
		String dataQuery = "SELECT   validator.id, validator.name " +
				           "FROM     Validator validator " +
				           "WHERE    validator.webService.name = :" + webServiceNameParam + " " +
				           "ORDER BY validator.id ASC";

		ArrayList<Object[]> validators = (ArrayList<Object[]>) entityManager.createQuery(dataQuery, Object[].class)
																			.setParameter(webServiceNameParam, applicationName)
																			.getResultList();
		return validators;
	}
	
}
