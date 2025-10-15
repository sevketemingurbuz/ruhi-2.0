package sozluk.ruhi.business.responses;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AllDiscussionsResponse { //Sectionin içindekileri listelerken anlamli
	
	private String title;
	private int userId;
	private List<AllSpiritsResponse> spiritsResponse;

}
