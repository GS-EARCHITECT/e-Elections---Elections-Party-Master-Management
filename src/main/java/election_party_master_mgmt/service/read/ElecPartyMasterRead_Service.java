package election_party_master_mgmt.service.read;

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
import election_party_master_mgmt.model.repo.read.ElecPartyMasterRead_Repo;

@Service("electionPartyMasterReadServ")
@Scope(value = "prototype", proxyMode = ScopedProxyMode.INTERFACES)
@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
public class ElecPartyMasterRead_Service implements I_ElecPartyMasterRead_Service 
{
	// private static final Logger logger =
	// LoggerFactory.getLogger(ElecPartyMasterService.class);

	@Autowired
	private ElecPartyMasterRead_Repo electionPartyMasterReadRepo;
	
	@Autowired
	private Executor asyncExecutor;

	public CompletableFuture<CopyOnWriteArrayList<ElecPartyMaster_DTO>> getAllElectionParties() 
	{
		CompletableFuture<CopyOnWriteArrayList<ElecPartyMaster_DTO>> future = CompletableFuture.supplyAsync(() -> 
		{
		CopyOnWriteArrayList<ElecPartyMaster> electionList = electionPartyMasterReadRepo.getAllElectionParties();
		CopyOnWriteArrayList<ElecPartyMaster_DTO> cDTOs = new CopyOnWriteArrayList<ElecPartyMaster_DTO>();
		cDTOs = electionList != null ? this.getElecPartyMasterDtos(electionList) : null;
		return cDTOs;		
		},asyncExecutor);
		
		return future;
	}

	public CompletableFuture<CopyOnWriteArrayList<ElecPartyMaster_DTO>> getSelectElectionParties(CopyOnWriteArrayList<Long> electionPartySeqNos) 
	{
		CompletableFuture<CopyOnWriteArrayList<ElecPartyMaster_DTO>> future = CompletableFuture.supplyAsync(() -> 
		{
		CopyOnWriteArrayList<ElecPartyMaster_DTO> cDTOs = new CopyOnWriteArrayList<ElecPartyMaster_DTO>();
		CopyOnWriteArrayList<ElecPartyMaster> electionMasters = (CopyOnWriteArrayList<ElecPartyMaster>) electionPartyMasterReadRepo.getSelectElectionParties(electionPartySeqNos);
		cDTOs = electionMasters != null ? this.getElecPartyMasterDtos(electionMasters) : null;
		return cDTOs;
		},asyncExecutor);		
		return future;
	}

	private CopyOnWriteArrayList<ElecPartyMaster_DTO> getElecPartyMasterDtos(CopyOnWriteArrayList<ElecPartyMaster> cMasters) {
		ElecPartyMaster_DTO cDTO = null;
		CopyOnWriteArrayList<ElecPartyMaster_DTO> cDTOs = new CopyOnWriteArrayList<ElecPartyMaster_DTO>();

		for (int i = 0; i < cMasters.size(); i++) {
			cDTO = this.getElecPartyMaster_DTO(cMasters.get(i));
			cDTOs.add(cDTO);
		}
		return cDTOs;
	}

	private ElecPartyMaster_DTO getElecPartyMaster_DTO(ElecPartyMaster cMaster) {
		ElecPartyMaster_DTO cDTO = null;
		cDTO = new ElecPartyMaster_DTO();
		cDTO.setElectionSeqNo(cMaster.getElectionSeqNo());
		cDTO.setElection(cMaster.getElection());
		cDTO.setElectionPartySeqNo(cMaster.getElectionPartySeqNo());
		cDTO.setPartySeqNo(cMaster.getPartySeqNo());
		return cDTO;
	}


}