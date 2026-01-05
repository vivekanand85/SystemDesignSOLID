package dsamaterial;

public class SingleResponsibility {

}

//Each class have one responsibilty
class ReportGenerator{
	public String generateReport() {
		return "Report data";
	}
}

class FileSaver{
	public void save(String data) {
		//saving this file to mysql
		//mongoDB
	}
}

class EmailSender{
	public void send(String data) {
		//send mail
	}
}
