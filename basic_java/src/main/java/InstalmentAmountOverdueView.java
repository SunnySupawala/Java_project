import java.math.BigDecimal;
import java.util.Date;

public class InstalmentAmountOverdueView {
	
	private String status;
	private Date startDate;
	private String cbInvoicingCompany;
	private BigDecimal totAmountOverdue;
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Date getStartDate() {
		return startDate;
	}
	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}
	public String getCbInvoicingCompany() {
		return cbInvoicingCompany;
	}
	public void setCbInvoicingCompany(String cbInvoicingCompany) {
		this.cbInvoicingCompany = cbInvoicingCompany;
	}
	public BigDecimal getTotAmountOverdue() {
		return totAmountOverdue;
	}
	public void setTotAmountOverdue(BigDecimal totAmountOverdue) {
		this.totAmountOverdue = totAmountOverdue;
	}
	
	
	
}
