package international_lang_composers;

import java.util.Locale;

import org.zkoss.web.Attributes;
import org.zkoss.zk.ui.Component;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.Sessions;
import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Listen;


public class SetLocaleLang extends SelectorComposer<Component>{
	@Listen("onClick=#panjabiLang")
	public void setPanjabiLang() {
		Locale locale = Locale.of("pa","IN");
		Sessions.getCurrent().setAttribute(Attributes.PREFERRED_LOCALE, locale);
		Executions.sendRedirect("");
	}
	
	@Listen("onClick=#englishLang")
	public void setEnglishLang() {
		Locale locale = Locale.of("en","IN");
		Sessions.getCurrent().setAttribute(Attributes.PREFERRED_LOCALE, locale);
		Executions.sendRedirect("");
	}
	
	@Listen("onClick=#hindiLang")
	public void setHindiLang() {
		Locale locale = Locale.of("hi","IN");
		Sessions.getCurrent().setAttribute(Attributes.PREFERRED_LOCALE, locale);
		Executions.sendRedirect("");
	}
}
