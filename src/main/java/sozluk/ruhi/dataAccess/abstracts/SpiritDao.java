package sozluk.ruhi.dataAccess.abstracts;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import sozluk.ruhi.entities.concretes.Spirit;

public interface SpiritDao extends JpaRepository<Spirit, Long>{
	
	List<Spirit> getAllSpiritsByDiscussionId(int id); //fazladan bir spirit getiriyor
	
	List<Spirit> getSpiritsByDiscussionIdAndIsLeadFalse(int discussionId);
	
	Spirit getSpiritByDiscussionIdAndIsLeadTrue(int discussionId);

}
