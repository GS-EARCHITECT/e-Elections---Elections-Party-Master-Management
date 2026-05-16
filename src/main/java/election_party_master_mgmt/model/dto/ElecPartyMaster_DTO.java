package election_party_master_mgmt.model.dto;

import java.io.Serializable;

public class ElecPartyMaster_DTO implements Serializable 
{
	/**
	 * 
	 */
	private static final long serialVersionUID = -7801485083428690781L;

	private long electionPartySeqNo;
	private String election;
	private Long electionSeqNo;
	private Long partySeqNo;

	public long getElectionPartySeqNo() {
		return electionPartySeqNo;
	}

	public void setElectionPartySeqNo(long electionPartySeqNo) {
		this.electionPartySeqNo = electionPartySeqNo;
	}

	public String getElection() {
		return election;
	}

	public void setElection(String election) {
		this.election = election;
	}

	public Long getElectionSeqNo() {
		return electionSeqNo;
	}

	public void setElectionSeqNo(Long electionSeqNo) {
		this.electionSeqNo = electionSeqNo;
	}

	public Long getPartySeqNo() {
		return partySeqNo;
	}

	public void setPartySeqNo(Long partySeqNo) {
		this.partySeqNo = partySeqNo;
	}

	public ElecPartyMaster_DTO(long electionPartySeqNo, String election, Long electionSeqNo, Long partySeqNo) {
		super();
		this.electionPartySeqNo = electionPartySeqNo;
		this.election = election;
		this.electionSeqNo = electionSeqNo;
		this.partySeqNo = partySeqNo;
	}

	public ElecPartyMaster_DTO() {
		super();
	}

}