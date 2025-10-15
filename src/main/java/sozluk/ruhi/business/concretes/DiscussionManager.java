package sozluk.ruhi.business.concretes;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import sozluk.ruhi.business.abstracts.DiscussionService;
import sozluk.ruhi.business.requests.CreateDiscussionRequest;
import sozluk.ruhi.business.responses.AllDiscussionsResponse;
import sozluk.ruhi.business.responses.AllSpiritsResponse;
import sozluk.ruhi.business.responses.DiscussionSpiritsResponse;
import sozluk.ruhi.business.responses.SpiritDetailResponse;
import sozluk.ruhi.dataAccess.abstracts.DiscussionDao;
import sozluk.ruhi.dataAccess.abstracts.SpiritDao;
import sozluk.ruhi.dataAccess.abstracts.UserDao;
import sozluk.ruhi.entities.concretes.Discussion;
import sozluk.ruhi.entities.concretes.Spirit;
import sozluk.ruhi.entities.concretes.User;

@Service
public class DiscussionManager implements DiscussionService{
	
	private final DiscussionDao discussionDao;
	private final SpiritDao spiritDao;
	private final UserDao userDao;
	
	public DiscussionManager(DiscussionDao discussionDao, SpiritDao spiritDao, UserDao userDao) {
		this.discussionDao= discussionDao;
		this.userDao= userDao;
		this.spiritDao= spiritDao;
	}
	
	@Override
	@Transactional
	public void add(CreateDiscussionRequest discussionRequest) {
		User user = userDao.findById(discussionRequest.getUserId()).orElseThrow();
		Discussion discussion = new Discussion();
		discussion.setTitle(discussionRequest.getTitle());
		discussion.setUser(user);
		
		Spirit spirit = new Spirit();
		spirit.setContent(discussionRequest.getCreateLeadSpiritRequest().getContent());
		spirit.setLead(true);
		spirit.setUser(user);
		spirit.setDiscussion(discussion);
		
		discussion.setLeadSpirit(spirit);
		discussion.getSpirits().add(spirit); //kisaltilmis versiyonu
		
		discussionDao.save(discussion);
	}
	
	public List<AllDiscussionsResponse> getAll(){ //anlamsiz
		List<Discussion> discussions = this.discussionDao.findAll();
		List<AllDiscussionsResponse> discussionsResponses = new ArrayList<AllDiscussionsResponse>();

		for (Discussion discussion:discussions) {
			AllDiscussionsResponse discussionsResponseItem = new AllDiscussionsResponse();
			discussionsResponseItem.setTitle(discussion.getTitle());
			discussionsResponseItem.setUserId(discussion.getId());
			
			List<Spirit> spirits = this.spiritDao.getAllSpiritsByDiscussionId(discussion.getId());
			List<AllSpiritsResponse> spiritsResponses = new ArrayList<AllSpiritsResponse>();
			for (Spirit spirit: spirits) {
				AllSpiritsResponse spiritsResponseItem = new AllSpiritsResponse();
					spiritsResponseItem.setContent(spirit.getContent());
					spiritsResponseItem.setUserName(spirit.getUser().getUserName());
					spiritsResponses.add(spiritsResponseItem);
			}
			discussionsResponseItem.setSpiritsResponse(spiritsResponses);
			discussionsResponses.add(discussionsResponseItem);
		}
		return discussionsResponses;
	}
	
	@Override
	public DiscussionSpiritsResponse getSpiritsByDiscussion(int discussionId) {
		Discussion discussion = discussionDao.findById(discussionId).orElse(null);
		DiscussionSpiritsResponse discussionSpiritsResponse = new DiscussionSpiritsResponse();
		
		Spirit leadSpirit = new Spirit();
		SpiritDetailResponse leadSpiritResponse = new SpiritDetailResponse();
		leadSpiritResponse.setContent(discussion.getLeadSpirit().getContent());
		leadSpiritResponse.setUserName(discussion.getUser().getUserName());
		
		List<Spirit> spirits = this.spiritDao.getSpiritsByDiscussionIdAndIsLeadFalse(discussionId); 
		List<SpiritDetailResponse> spiritsResponses = new ArrayList<SpiritDetailResponse>();
		for (Spirit spirit:spirits) {
			SpiritDetailResponse spiritsResponseItem = new SpiritDetailResponse();
			spiritsResponseItem.setUserName(spirit.getUser().getUserName());
			spiritsResponseItem.setContent(spirit.getContent());
			spiritsResponses.add(spiritsResponseItem);
		}
		discussionSpiritsResponse.setTitle(discussion.getTitle()); //10.10 13.13
		discussionSpiritsResponse.setLeadSpirit(leadSpiritResponse);
		discussionSpiritsResponse.setSpirits(spiritsResponses);
		return discussionSpiritsResponse;
	}
	
	@Override
	public DiscussionSpiritsResponse getSpiritsAndLeadByDiscussion(int id) {
		
		Discussion discussion = this.discussionDao.findById(id).orElseThrow();
		DiscussionSpiritsResponse discussionSpiritsResponse = new DiscussionSpiritsResponse();
		
		discussionSpiritsResponse.setTitle(discussion.getTitle());
		
		List<Spirit> spirits = this.spiritDao.getAllSpiritsByDiscussionId(id);
		List<SpiritDetailResponse> spiritDetailResponse = new ArrayList<SpiritDetailResponse>();
		
		for (Spirit spirit:spirits) {
			SpiritDetailResponse spiritDetailDto = new SpiritDetailResponse();
			spiritDetailDto.setContent(spirit.getContent());
			spiritDetailDto.setUserName(spirit.getUser().getUserName());
			spiritDetailResponse.add(spiritDetailDto);
		}
		
		discussionSpiritsResponse.setSpirits(spiritDetailResponse);
		
		
		return discussionSpiritsResponse;
	}
	
	

}
