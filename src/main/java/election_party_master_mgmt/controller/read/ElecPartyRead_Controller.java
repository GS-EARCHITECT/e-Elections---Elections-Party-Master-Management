package election_party_master_mgmt.controller.read;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import election_party_master_mgmt.model.dto.ElecPartyMaster_DTO;
import election_party_master_mgmt.service.read.I_ElecPartyMasterRead_Service;

@CrossOrigin
@RestController
@RequestMapping("/electionPartyReadMgmt")
public class ElecPartyRead_Controller 
{

	private static final Logger logger = LoggerFactory.getLogger(ElecPartyRead_Controller.class);

	@Autowired
	private I_ElecPartyMasterRead_Service electionPartyMasterReadServ;

	@GetMapping(value = "/getAllElectionParties", produces = { MediaType.APPLICATION_JSON_VALUE })
	public ResponseEntity<CopyOnWriteArrayList<ElecPartyMaster_DTO>> getAllElectionParties() 
	{
		CompletableFuture<CopyOnWriteArrayList<ElecPartyMaster_DTO>> future = electionPartyMasterReadServ.getAllElectionParties();
		CopyOnWriteArrayList<ElecPartyMaster_DTO> elecPartyMaster_DTOs = null;		
		elecPartyMaster_DTOs = future.join();
		return new ResponseEntity<>(elecPartyMaster_DTOs, HttpStatus.CREATED);
	}

	@GetMapping(value = "/getSelectElectionParties", produces = { MediaType.APPLICATION_JSON_VALUE })
	public ResponseEntity<CopyOnWriteArrayList<ElecPartyMaster_DTO>> getSelectElectionParties(@RequestBody CopyOnWriteArrayList<Long> elecPartySeqNos ) 
	{
		CompletableFuture<CopyOnWriteArrayList<ElecPartyMaster_DTO>> future = electionPartyMasterReadServ.getSelectElectionParties(elecPartySeqNos);
		CopyOnWriteArrayList<ElecPartyMaster_DTO> elecPartyMaster_DTOs = null;		
		elecPartyMaster_DTOs = future.join();
		return new ResponseEntity<>(elecPartyMaster_DTOs, HttpStatus.CREATED);
	}	
	
}