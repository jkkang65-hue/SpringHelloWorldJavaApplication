import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;


public class TextEditor {
	
	@Autowired
	SpellChecker spellChecker;

//	public void setSpellChecker(SpellChecker spellChecker) {
//		this.spellChecker = spellChecker;
//		
//		System.out.println("this.spellChecker = spellChecker;");
//	}
	
	public SpellChecker getSpellChecker() {
		return spellChecker;
	}
	
	public void spellCheck() {
		spellChecker.checkSpelling();
	}
}