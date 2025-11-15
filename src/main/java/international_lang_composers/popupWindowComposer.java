package international_lang_composers;

import java.util.Locale;

import org.zkoss.web.Attributes;
import org.zkoss.zk.ui.Component;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.Sessions;
import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zul.Window;

public class popupWindowComposer extends SelectorComposer<Component>{
	@Wire Window popWindow;
	
	@Listen("onClick=#hindiBtn")
	public void tranlateIntoHindi() {
		Locale locale = Locale.of("hi","IN");
		Sessions.getCurrent().setAttribute(Attributes.PREFERRED_LOCALE, locale);
		Executions.sendRedirect("internationalLang.zul");
	}
	

	@Listen("onClick=#englishBtn")
	public void tranlateIntoEnglish() {
		Locale locale = Locale.of("en","IN");
		Sessions.getCurrent().setAttribute(Attributes.PREFERRED_LOCALE, locale);
		Executions.sendRedirect("internationalLang.zul");
	}
}
