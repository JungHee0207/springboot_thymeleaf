package day17;

// 문서 상태 enum
enum DocumentStatus{
	DRAFT{

		@Override
		public String getMessage() {
			// TODO Auto-generated method stub
			return "문서가 초안 상태 입니다. 수정이 가능 합니다.";
		}
		
	}, IN_REVIEW{

		@Override
		public String getMessage() {
			// TODO Auto-generated method stub
			return "문서가 검토 중입니다. 수정이 제한 됩니다.";
		}
		
	}, APPROVED{

		@Override
		public String getMessage() {
			// TODO Auto-generated method stub
			return "문서가 승인 되었습니다. 변경 할 수 없습니다.";
		}
		
	}, REJECTED{

		@Override
		public String getMessage() {
			// TODO Auto-generated method stub
			return "문서가 반려 되었습니다. 다시 작성 해주세요";
		}
		
	};
	
	public abstract String getMessage();
	
}

public class EnumEx02 {

	public static void main(String[] args) {
		// 
		Doucument doc= new Doucument("기획안 초안", DocumentStatus.DRAFT);
		doc.printStatatus();
		
		doc.setStatus(DocumentStatus.IN_REVIEW);
		doc.printStatatus();
		
		doc.setStatus(DocumentStatus.APPROVED);
		doc.printStatatus();
		
		doc.setStatus(DocumentStatus.REJECTED);
		doc.printStatatus();
	}

}

// 문서 클래스
class Doucument{
	private String title;
	private DocumentStatus status;
	
	public Doucument(String title, DocumentStatus documentStatus ) {
		this.title = title;
		this.status = documentStatus;
	}
	
	public void printStatatus() {
		System.out.println("["+title+"] 상태:"+status);
		System.out.println("->"+ status.getMessage());
	}

	public DocumentStatus getStatus() {
		return status;
	}

	public void setStatus(DocumentStatus status) {
		this.status = status;
	}
	
	
}
