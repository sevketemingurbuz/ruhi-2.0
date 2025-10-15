package sozluk.ruhi.business.responses;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AllUsersResponse {
	
	private int id;
	private String userName;
	private String email;

}
