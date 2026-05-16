package election_party_master_mgmt.model.master;

import java.io.Serializable;
import javax.persistence.*;

/**
 * The persistent class for the ELEC_PARTY_MASTER database table.
 * 
 */
@Entity
@Table(name = "ELEC_PARTY_MASTER")
public class ElecPartyMaster implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ELECTION_PARTY_SEQUENCE")
	@SequenceGenerator(name = "ELECTION_PARTY_SEQUENCE", sequenceName = "ELECTION_PARTY_SEQUENCE", allocationSize = 1)
	@Column(name = "ELECTION_PARTY_SEQ_NO")
	private long electionPartySeqNo;

	@Column(name = "ELECTION")
	private String election;

	@Column(name = "ELECTION_SEQ_NO")
	private Long electionSeqNo;

	@Column(name = "PARTY_SEQ_NO")
	private Long partySeqNo;

	public ElecPartyMaster() {
	}

	public long getElectionPartySeqNo() {
		return this.electionPartySeqNo;
	}

	public void setElectionPartySeqNo(long electionPartySeqNo) {
		this.electionPartySeqNo = electionPartySeqNo;
	}

	public String getElection() {
		return this.election;
	}

	public void setElection(String election) {
		this.election = election;
	}

	public Long getElectionSeqNo() {
		return this.electionSeqNo;
	}

	public void setElectionSeqNo(Long electionSeqNo) {
		this.electionSeqNo = electionSeqNo;
	}

	public Long getPartySeqNo() {
		return this.partySeqNo;
	}

	public void setPartySeqNo(Long partySeqNo) {
		this.partySeqNo = partySeqNo;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + (int) (electionPartySeqNo ^ (electionPartySeqNo >>> 32));
		result = prime * result + ((electionSeqNo == null) ? 0 : electionSeqNo.hashCode());
		result = prime * result + ((partySeqNo == null) ? 0 : partySeqNo.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ElecPartyMaster other = (ElecPartyMaster) obj;
		if (electionPartySeqNo != other.electionPartySeqNo)
			return false;
		if (electionSeqNo == null) {
			if (other.electionSeqNo != null)
				return false;
		} else if (!electionSeqNo.equals(other.electionSeqNo))
			return false;
		if (partySeqNo == null) {
			if (other.partySeqNo != null)
				return false;
		} else if (!partySeqNo.equals(other.partySeqNo))
			return false;
		return true;
	}

	public ElecPartyMaster(long electionPartySeqNo, String election, Long electionSeqNo, Long partySeqNo) {
		super();
		this.electionPartySeqNo = electionPartySeqNo;
		this.election = election;
		this.electionSeqNo = electionSeqNo;
		this.partySeqNo = partySeqNo;
	}

}