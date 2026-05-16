package election_party_master_mgmt.service.cud;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import election_party_master_mgmt.model.dto.ElecPartyMaster_DTO;

public interface I_ElecPartyMasterCUD_Service 
{
	public CompletableFuture<ElecPartyMaster_DTO> newElectionParty(ElecPartyMaster_DTO electionPartyDTO);
	public CompletableFuture<Void> updElectionParty(ElecPartyMaster_DTO electionPartyDTO);	
	public CompletableFuture<Void> delAllElectionParties();
	public CompletableFuture<Void> delSelectElectionParties(CopyOnWriteArrayList<Long> electionPartySeqNos);
}