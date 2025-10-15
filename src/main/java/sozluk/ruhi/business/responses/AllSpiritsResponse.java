package sozluk.ruhi.business.responses;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AllSpiritsResponse {

	private String content;
	//private AllUsersResponse userId; bi terslik var 
	private String userName;
	
}
