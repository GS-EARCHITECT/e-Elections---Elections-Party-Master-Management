package election_party_master_mgmt.model.repo.cud;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import election_party_master_mgmt.model.master.ElecPartyMaster;

@Repository("elecPartyMasterCUDRepo")
public interface ElecPartyMasterCUD_Repo extends JpaRepository<ElecPartyMaster, Long> 
{}