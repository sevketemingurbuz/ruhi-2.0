package sozluk.ruhi.business.abstracts;

import java.util.List;

import sozluk.ruhi.business.requests.CreateDiscussionRequest;
import sozluk.ruhi.business.responses.AllDiscussionsResponse;
import sozluk.ruhi.business.responses.DiscussionSpiritsResponse;

public interface DiscussionService{

	void add(CreateDiscussionRequest discussionRequest);
	List<AllDiscussionsResponse> getAll();
	DiscussionSpiritsResponse getSpiritsByDiscussion(int id);
	DiscussionSpiritsResponse getSpiritsAndLeadByDiscussion(int id);
} 
