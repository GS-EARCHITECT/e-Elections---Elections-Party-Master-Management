package election_party_master_mgmt.service.read;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import election_party_master_mgmt.model.dto.ElecPartyMaster_DTO;

public interface I_ElecPartyMasterRead_Service 
{
	public CompletableFuture<CopyOnWriteArrayList<ElecPartyMaster_DTO>> getAllElectionParties();
	public CompletableFuture<CopyOnWriteArrayList<ElecPartyMaster_DTO>> getSelectElectionParties(CopyOnWriteArrayList<Long> electionPartySeqNos);
}