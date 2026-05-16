package election_party_master_mgmt.service.cud;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import election_party_master_mgmt.model.dto.ElecPartyMaster_DTO;
import election_party_master_mgmt.model.master.ElecPartyMaster;
import election_party_master_mgmt.model.repo.cud.ElecPartyMasterCUD_Repo;

@Service("electionPartyMasterCUDServ")
@Scope(value = "prototype", proxyMode = ScopedProxyMode.INTERFACES)
@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
public class ElecPartyMasterCUD_Service implements I_ElecPartyMasterCUD_Service {
	// private static final Logger logger =
	// LoggerFactory.getLogger(ElecPartyMasterService.class);

	@Autowired
	private ElecPartyMasterCUD_Repo electionPartyMasterCUDRepo;

	@Autowired
	private Executor asyncExecutor;

	public CompletableFuture<ElecPartyMaster_DTO> newElectionParty(ElecPartyMaster_DTO cDTO) {
		CompletableFuture<ElecPartyMaster_DTO> future = CompletableFuture.supplyAsync(() -> {
			ElecPartyMaster_DTO eDTO = null;
			if (!electionPartyMasterCUDRepo.existsById(cDTO.getElectionPartySeqNo())) {
				ElecPartyMaster electionMaster = electionPartyMasterCUDRepo.save(this.setElecPartyMaster(cDTO));
				eDTO = getElecPartyMaster_DTO(electionMaster);
			}
			return eDTO;
		}, asyncExecutor);

		return future;
	}

	public CompletableFuture<Void> updElectionParty(ElecPartyMaster_DTO eDTO) 
	{
		CompletableFuture<Void> future = CompletableFuture.runAsync(() -> 
		{
			ElecPartyMaster elecMaster = null;
			if (electionPartyMasterCUDRepo.existsById(eDTO.getElectionPartySeqNo())) 
			{
				elecMaster = this.setElecPartyMaster(eDTO);				
				elecMaster.setElectionPartySeqNo(eDTO.getElectionPartySeqNo()); 
				electionPartyMasterCUDRepo.save(elecMaster);
			}
			return;
			},asyncExecutor);
		
		return future;
	}

	public CompletableFuture<Void> delAllElectionParties() 
	{
		CompletableFuture<Void> future = CompletableFuture.runAsync(() -> 
		{
			electionPartyMasterCUDRepo.deleteAll();
			return;
		},asyncExecutor);		
		return future;
	
	}

	public CompletableFuture<Void> delSelectElectionParties(CopyOnWriteArrayList<Long> electionPartySeqNos) 
	{
		CompletableFuture<Void> future = CompletableFuture.runAsync(() -> 
		{
			electionPartyMasterCUDRepo.deleteAllById(electionPartySeqNos);
			return;
		},asyncExecutor);		
		return future;
	}

	private synchronized ElecPartyMaster_DTO getElecPartyMaster_DTO(ElecPartyMaster cMaster) {
		ElecPartyMaster_DTO cDTO = null;
		cDTO = new ElecPartyMaster_DTO();
		cDTO.setElectionSeqNo(cMaster.getElectionSeqNo());
		cDTO.setElection(cMaster.getElection());
		cDTO.setElectionPartySeqNo(cMaster.getElectionPartySeqNo());
		cDTO.setPartySeqNo(cMaster.getPartySeqNo());
		return cDTO;
	}

	private synchronized ElecPartyMaster setElecPartyMaster(ElecPartyMaster_DTO cDTO) {
		ElecPartyMaster cMaster = new ElecPartyMaster();
		cMaster.setElection(cDTO.getElection());
		cMaster.setPartySeqNo(cDTO.getPartySeqNo());
		cMaster.setElectionSeqNo(cDTO.getElectionSeqNo());
		return cMaster;
	}

}