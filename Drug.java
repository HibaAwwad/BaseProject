package Try;



public class Drug {
	private String Drugname;
	private String TradeName;
	private String CphoneNumber;
	


	public Drug( String Drugname, String TradeName, String CphoneNumber ) {
		super();
		Drugname = Drugname;
		TradeName = TradeName;
		this.CphoneNumber = CphoneNumber;
		
		
	}



	public String getDrugname() {
		return Drugname;
	}



	public void setDrugname(String drugname) {
		Drugname = drugname;
	}



	public String getTradeName() {
		return TradeName;
	}



	public void setTradeName(String tradeName) {
		TradeName = tradeName;
	}



	public String getCphoneNumber() {
		return CphoneNumber;
	}



	public void setCphoneNumber(String cphoneNumber) {
		CphoneNumber = cphoneNumber;
	}
}
