package election_party_master_mgmt.controller.cud;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import election_party_master_mgmt.model.dto.ElecPartyMaster_DTO;
import election_party_master_mgmt.service.cud.I_ElecPartyMasterCUD_Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@CrossOrigin
@RestController
@RequestMapping("/electionPartyCUDMgmt")
public class ElecPartyCUD_Controller 
{

	private static final Logger logger = LoggerFactory.getLogger(ElecPartyCUD_Controller.class);

	@Autowired
	private I_ElecPartyMasterCUD_Service electionPartyMasterCUDServ;

	@PostMapping("/new")
	public ResponseEntity<ElecPartyMaster_DTO> newElection(@RequestBody ElecPartyMaster_DTO electionPartyDTO) 
	{
		CompletableFuture<ElecPartyMaster_DTO> future = electionPartyMasterCUDServ.newElectionParty(electionPartyDTO);
		ElecPartyMaster_DTO elecPartyMaster_DTO = null;		
		elecPartyMaster_DTO = future.join();		
		HttpHeaders httpHeaders = new HttpHeaders();
		return new ResponseEntity<>(elecPartyMaster_DTO, httpHeaders, HttpStatus.CREATED);
	}

	@PutMapping("/updElectionParty")
	public void updElectionParty(@RequestBody ElecPartyMaster_DTO electionPartyDTO) 
	{
		CompletableFuture<Void> future = electionPartyMasterCUDServ.updElectionParty(electionPartyDTO);				
		future.join();
	}
	
	@DeleteMapping("/delSelectElectionParties")
	public void delSelectElectionParties(@RequestBody CopyOnWriteArrayList<Long> cList) 
	{
		CompletableFuture<Void> future = electionPartyMasterCUDServ.delSelectElectionParties(cList);
		future.join();
	}

	@DeleteMapping("/delAllElectionParties")
	public void deleteAllElecParties() 
	{
		CompletableFuture<Void> future = electionPartyMasterCUDServ.delAllElectionParties();
		future.join();
	
	}

}