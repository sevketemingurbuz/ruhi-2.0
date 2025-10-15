package sozluk.ruhi.business.responses;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DiscussionSpiritsResponse {
	
	private String title;
	private SpiritDetailResponse leadSpirit;
	private List<SpiritDetailResponse> spirits;



}
