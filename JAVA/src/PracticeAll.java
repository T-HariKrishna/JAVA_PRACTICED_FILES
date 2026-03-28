import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class PracticeAll {

//	public static void main(String[] args) {
//		Scanner scan = new Scanner(System.in);
//		
//		String curDate="2025-12-07";
//		System.out.println("Enter Date in YYYY-MM-DD");
//		String expiryDate=scan.nextLine();
//		
//		String[] curDateParts = curDate.split("-");
//		String[] expiryDateParts = expiryDate.split("-");
//		
//		int cY=Integer.parseInt(curDateParts[0]);
//		int cM=Integer.parseInt(curDateParts[1]);
//		int cD=Integer.parseInt(curDateParts[2]);
//		
//		
//		int eY=Integer.parseInt(expiryDateParts[0]);
//		int eM=Integer.parseInt(expiryDateParts[1]);
//		int eD=Integer.parseInt(expiryDateParts[2]);
//		
//		
//		boolean isExpired=true;
//		
//		if (eY > cY) {
//            isExpired = true;
//            System.out.println("Expired in Years");
//        } 
//        else if (eY == cY && eM > cM) {
//            isExpired = true;
//            System.out.println("Expired in Months");
//        } 
//        else if (eY == cY && eM == cM && eD >= cD) {
//            isExpired = true;
//            System.out.println("Expired in Days");
//        } 
//        else {
//            isExpired = false;
//            System.out.println("Everything Fine");
//        }
//		
//		System.out.println("Expired -"+isExpired);
//	}

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
//		String curDate = "2025-12-07";
//		LocalDate curDate1 = LocalDate.parse(curDate);
//		System.out.println("Enter Expiry Date in YYYY-MM-DD");
//		String expiryDate=scan.nextLine();
//		LocalDate expiryDate1 = LocalDate.parse(expiryDate);	
//		System.out.println("Expired "+ curDate1.isBefore(expiryDate1));
	
		
//		LocalDate d = LocalDate.of(2025, 12, 7);
//		LocalDateTime dt = LocalDateTime.of(2023,2,2,4,55,55);
//
//
//	String formatD = d.format(DateTimeFormatter.ofPattern("dd-MM-YYYY"));
//	System.out.println(formatD);
//	
//	String formatD1 = dt.format(DateTimeFormatter.ofPattern("YYYY-dd-MMHH-mm-ss"));
//	System.out.println(formatD1);
//	
//	System.out.println(dt.toLocalTime());
//	
//	LocalDate localDate = LocalDate.parse(formatD);
//	System.out.println(localDate.getYear());
//	System.out.println(localDate.getMonth());
//	System.out.println(localDate.getMonthValue());
//	System.out.println(localDate.getDayOfMonth());
//	System.out.println(localDate.getDayOfYear());
//	System.out.println(localDate.getDayOfWeek());
		
		
		
		LocalDate c1 = LocalDate.parse("2025-12-07");
		LocalDate e1 = LocalDate.parse("2025-12-06");
		
		long days = ChronoUnit.DAYS.between(e1, c1);
		System.out.println(days);
		
//		Period p = Period.between(d1, d2);
//		
//		System.out.println(p.getYears());  // 1
//		System.out.println(p.getMonths()); // 3
//		System.out.println(p.getDays());   // 3
//
//		
//		
//		
//		LocalDateTime t1 = LocalDateTime.parse("2025-12-07T10:00");
//		LocalDateTime t2 = LocalDateTime.parse("2025-12-07T12:45");
//
//		Duration d = Duration.between(t1, t2);
//		System.out.println(d.toHours());   // 2
//		System.out.println(d.toMinutes()); // 165
//		System.out.println(d.);
	
	}

}
