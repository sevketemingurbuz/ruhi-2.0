package sozluk.ruhi.business.requests;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateDiscussionRequest {
	
	private String title;
	private int userId;
	private CreateLeadSpiritRequest createLeadSpiritRequest;
	

}
