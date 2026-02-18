package oopsconcept;

class Candidates{
	private int candidateId;
	private String candidateName;
	public int getCandidateId() {
		return candidateId;
	}
	public void setCandidateId(int candidateId) {
		this.candidateId = candidateId;
	}
	public String getCandidateName() {
		return candidateName;
	}
	public void setCandidateName(String candidateName) {
		this.candidateName = candidateName;
	}
	
	
}

public class Encapsulation {

	public static void main(String[] args) {
		Candidates ob = new Candidates();
		ob.setCandidateId(101);
		System.out.println(ob.getCandidateId());
		ob.setCandidateName("sachin");
		System.out.println(ob.getCandidateName());
	}
}
//Exception