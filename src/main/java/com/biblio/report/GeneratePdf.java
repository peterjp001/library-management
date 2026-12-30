package com.biblio.report;
 
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet; 
import javax.servlet.http.HttpServletResponse;

import com.biblio.dao.MemberDao;
import com.biblio.dao.BookDao;
import com.biblio.dao.LoanDao;
import com.biblio.dao.ReservationDao;
import com.biblio.model.Member;
import com.biblio.model.Book;
import com.biblio.model.MemberLoan;
import com.itextpdf.kernel.colors.WebColors;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter; 
import com.itextpdf.layout.Document;
import com.itextpdf.layout.borders.Border;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;   


public class GeneratePdf extends HttpServlet{
	 
	private static final long serialVersionUID = 1L;
	private BookDao bookDao = new BookDao();
	private MemberDao memberDao = new MemberDao();
	private LoanDao loanDao = new LoanDao();
	private ReservationDao resDao = new ReservationDao();
	
	
//	SETTING HEADEAR CONFIGURATION
	protected Document settingHeaders(HttpServletResponse response, String OutputfileName) throws IOException {
		DateFormat dFormat = new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss");
		String currentDate = dFormat.format(new Date());		  
		response.setContentType("application/pdf");
		String headerKey = "Content-Disposition";
		String headerValue = "attachment; filename="+OutputfileName+"_"+currentDate+".pdf";
		response.setHeader(headerKey, headerValue);
		PdfDocument pdf = new PdfDocument (new PdfWriter (response.getOutputStream()));
		Document document = new Document (pdf, PageSize.A4); 
		return document;
	}
	
	
//	SETTING PDF HEADER
	protected Table pdfHeader() {
		Table table = new Table(new float[]{ 550f});
	    table.addCell(
	    			new Cell()
	    			.setPadding(0).setBorder(Border.NO_BORDER)
	    			.setTextAlignment(TextAlignment.CENTER)
	            	.add(new Paragraph("EPISCOPAL UNIVERSITY OF HAITI (UNEPH) "
	            			+ "\n 14 Rue L\u00e9gitime. Champ-de-Mars "
	            			+ "\n HT-6120, Port-au-Prince, Haiti "
	            			+ "\n Phone:(+509) 2227-7962 / 3129-8661 / 3312-7558 / 2226-8752 "
	            			+ "\n Emails: contact@uneph.org / unephhaiti@hotmail.com "
	            			+ "\n Website: www.uneph.edu.ht")
	            	.setMultipliedLeading(1.2f).setFontSize(9)
	            	));
	    return table;
	}
	
	protected Table pdfHeading(String title) {
		Table table = new Table(new float[]{ 550f});
		table.addCell(new Cell()
    			.setPadding(0).setBorder(Border.NO_BORDER)
    			.setTextAlignment(TextAlignment.CENTER)
            	.add(new Paragraph("UNEPH Library \n"+title).setBold()
            	.setMultipliedLeading(1.2f).setFontSize(12)
            	)); 
		return table;
	}
 
	
	private Table th(float[] header,List<String> title)
	{
		Table table = new Table(header);
		for(int i = 0; i<title.size(); i++) {
			table.addCell(new Cell().add(new Paragraph(title.get(i)).setFontSize(9).setFontColor(WebColors.getRGBColor("white"))));
		}
		return table.setBackgroundColor(WebColors.getRGBColor("black"));
	}
	
	
	
	
//	**************************************************************** REPORT BOOK PDF ********************************************************************
	
	
//	TABLE BOOK DATA
	protected Table tbBook() {
		List<Book> listBook =  bookDao.selectAllBooks();
		Table table = new Table(new float[]{ 90f,90f,90f,90f,90f,90f}); 
		for(Book book:listBook) {
			
			table.addCell(new Cell().add(new Paragraph(book.getTitle()).setFontSize(9)));
			table.addCell(new Cell().add(new Paragraph(book.getAuthor()).setFontSize(9)));
			table.addCell(new Cell().add(new Paragraph(book.getPublication_date()).setFontSize(9)));
			table.addCell(new Cell().add(new Paragraph(book.getCategory()).setFontSize(9)));
			table.addCell(new Cell().add(new Paragraph(book.getQuantity()).setFontSize(9)));
			table.addCell(new Cell().add(new Paragraph(book.getBook_condition()).setFontSize(9)));
		}
		return table;
	}

	
	
// GENERATING  BOOK PDF 
	protected void bookReport( HttpServletResponse response) throws ServletException, IOException {	
		Document document =this.settingHeaders(response, "book_list_report");
		document.add(this.pdfHeader());
		document.add(new Paragraph("\n\n"));
		document.add(this.pdfHeading("Book List Report"));
		document.add(new Paragraph("\n"));
		
		
		float header[] = new float[]{ 90f,90f,90f,90f,90f,90f};
		List<String> title =new ArrayList<>(List.of("TITLE","AUTHOR","PUBLICATION DATE","CATEGORY","QUANTITY","CONDITION"));
		document.add(this.th(header,title));
		
		
		document.add(this.tbBook());
		document.close();
	}
	
//	**************************************************************** REPORT MEMBER PDF ********************************************************************
	
	
//	TABLE MEMBER DATA
	protected Table tbMember() {
		List<Member> listMember =  memberDao.selectAllMembers();
		Table table = new Table(new float[]{ 90f,90f,90f,90f,90f,90f}); 
		for(Member member:listMember) {
			
			table.addCell(new Cell().add(new Paragraph(member.getLast_name()).setFontSize(9)));
			table.addCell(new Cell().add(new Paragraph(member.getFirst_name()).setFontSize(9)));
			table.addCell(new Cell().add(new Paragraph(member.getGender()).setFontSize(9)));
			table.addCell(new Cell().add(new Paragraph(member.getAddress()).setFontSize(9)));
			table.addCell(new Cell().add(new Paragraph(member.getEmail()).setFontSize(9)));
			table.addCell(new Cell().add(new Paragraph(member.getProfession()).setFontSize(9)));
		}
		return table;
	}

	
	
//	GENERATION MEMBER PDF
	protected void memberReport( HttpServletResponse response) throws ServletException, IOException {	
		Document document =this.settingHeaders(response, "member_list_report");
		document.add(this.pdfHeader());
		document.add(new Paragraph("\n\n"));
		document.add(this.pdfHeading("Member List Report"));
		document.add(new Paragraph("\n"));
		
		float header[] = new float[]{ 90f,90f,90f,90f,90f,90f};
		List<String> title =new ArrayList<>(List.of("LAST NAME","FIRST NAME","GENDER","ADDRESS","EMAIL","PROFESSION"));
		document.add(this.th(header,title));
		document.add(this.tbMember());
		document.close();
	}
	
//	**************************************************************** REPORT LOAN PDF ********************************************************************
	
	
//	TABLE LOAN DATA
	protected Table tbLoan() {
		List<MemberLoan> listLoan =  loanDao.selectAllLoans();
		Table table = new Table(new float[]{ 90f,90f,90f,90f,90f,90f}); 
		for(MemberLoan loan:listLoan) {
			
			table.addCell(new Cell().add(new Paragraph(loan.getLast_name()+' '+loan.getFirst_name()).setFontSize(9)));
			table.addCell(new Cell().add(new Paragraph(loan.getPhone()).setFontSize(9)));
			table.addCell(new Cell().add(new Paragraph(loan.getTitle()).setFontSize(9)));
			table.addCell(new Cell().add(new Paragraph(loan.getAuthor()).setFontSize(9)));
			table.addCell(new Cell().add(new Paragraph(loan.getLoan_date().toString()).setFontSize(9)));
			table.addCell(new Cell().add(new Paragraph(loan.getReturn_date().toString()).setFontSize(9)));
		}
		return table;
	}

	
	
//	GENERATION LOAN PDF
	protected void loanReport( HttpServletResponse response) throws ServletException, IOException {	
		Document document =this.settingHeaders(response, "loan_list_report");
		document.add(this.pdfHeader());
		document.add(new Paragraph("\n\n"));
		document.add(this.pdfHeading("Loan List Report"));
		document.add(new Paragraph("\n"));
		
		float header[] = new float[]{ 90f,90f,90f,90f,90f,90f};
		List<String> title =new ArrayList<>(List.of("MEMBER","PHONE","BOOK","AUTHOR","LOAN DATE","RETURN DATE"));
		document.add(this.th(header,title));
		document.add(this.tbLoan());
		document.close();
	}
	
//	**************************************************************** REPORT RESERVATION PDF ********************************************************************
	
	
//	TABLE BOOK DATA
	protected Table tbReservation() {
		List<MemberLoan> listRes =  resDao.selectAllRes();
		Table table = new Table(new float[]{ 110f,110f,110f,110f,110f}); 
		for(MemberLoan loan:listRes) {
			
			table.addCell(new Cell().add(new Paragraph(loan.getLast_name()+' '+loan.getFirst_name()).setFontSize(9)));
			table.addCell(new Cell().add(new Paragraph(loan.getPhone()).setFontSize(9)));
			table.addCell(new Cell().add(new Paragraph(loan.getAddress()).setFontSize(9)));
			table.addCell(new Cell().add(new Paragraph(loan.getTitle()).setFontSize(9)));
			table.addCell(new Cell().add(new Paragraph(loan.getAuthor()).setFontSize(9))); 
		}
		return table;
	}

	
	
//	GENERATION MEMBER PDF
	protected void reservationReport( HttpServletResponse response) throws ServletException, IOException {	
		Document document =this.settingHeaders(response, "reservation_list_report");
		document.add(this.pdfHeader());
		document.add(new Paragraph("\n\n"));
		document.add(this.pdfHeading("Reservation List Report"));
		document.add(new Paragraph("\n"));
		
		float header[] = new float[]{ 110f,110f,110f,110f,110f};
		List<String> title =new ArrayList<>(List.of("MEMBER","PHONE","ADDRESS","BOOK","AUTHOR"));
		document.add(this.th(header,title));
		document.add(this.tbReservation());
		document.close();
	}
	
	
}
