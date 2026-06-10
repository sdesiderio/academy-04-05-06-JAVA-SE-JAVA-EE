package sys.bean;

import java.util.Objects;

public class Tutorial {

	private String code;
	private String title;

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}


	public Tutorial(String code, String title) {
		
		this.code = code;
		this.title = title;
	}

	@Override
	public String toString() {
		return "Tutorial [code=" + code + ", title=" + title + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(code, title);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Tutorial other = (Tutorial) obj;
		return Objects.equals(code, other.code) && Objects.equals(title, other.title);
	}
	
	

}
