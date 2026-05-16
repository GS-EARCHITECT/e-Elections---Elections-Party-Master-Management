package election_party_master_mgmt.model.repo.read;

import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import election_party_master_mgmt.model.master.ElecPartyMaster;

@Repository("elecPartyMasterReadRepo")
public interface ElecPartyMasterRead_Repo extends JpaRepository<ElecPartyMaster, Long> 
{
	@Query(value = "select * FROM ELEC_PARTY_MASTER WHERE election_party_seq_no IN :elecPartySeqNos", nativeQuery = true)
	CopyOnWriteArrayList<ElecPartyMaster> getSelectElectionParties(@Param("elecPartySeqNos") CopyOnWriteArrayList<Long> elecPartySeqNos);

	@Query(value = "select * FROM ELEC_PARTY_MASTER", nativeQuery = true)
	CopyOnWriteArrayList<ElecPartyMaster> getAllElectionParties();

}