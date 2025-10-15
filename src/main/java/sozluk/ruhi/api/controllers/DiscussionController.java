package sozluk.ruhi.api.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import sozluk.ruhi.business.abstracts.DiscussionService;
import sozluk.ruhi.business.requests.CreateDiscussionRequest;
import sozluk.ruhi.business.responses.AllDiscussionsResponse;
import sozluk.ruhi.business.responses.DiscussionSpiritsResponse;

@RestController
@RequestMapping("/api/discussion")
public class DiscussionController {
	
	private final DiscussionService discussionService;
	
	public DiscussionController(DiscussionService discussionService) {
		this.discussionService= discussionService;
	}
	
	@PostMapping("/add")
	public void add(@RequestBody CreateDiscussionRequest discussionRequest) {
		this.discussionService.add(discussionRequest);
	}
	
	@GetMapping("/getall")
	public List<AllDiscussionsResponse> getAll(){
		return this.discussionService.getAll();
	}
	
	@GetMapping("/getSpiritsByDiscussion")
	public DiscussionSpiritsResponse getSpiritsByDiscussion(int id){
		return this.discussionService.getSpiritsByDiscussion(id);
	}
	
	@GetMapping("/getLeadAndSpiritsByDiscussion")
	public DiscussionSpiritsResponse getSpiritsAndLeadDiscussion(int id) {
		return this.discussionService.getSpiritsAndLeadByDiscussion(id);
	}

}
