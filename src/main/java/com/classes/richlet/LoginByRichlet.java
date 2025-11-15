package com.classes.richlet;



import org.zkoss.zk.ui.Page;
import org.zkoss.zk.ui.Richlet;
import org.zkoss.zk.ui.RichletConfig;
import org.zkoss.zk.ui.metainfo.LanguageDefinition;
import org.zkoss.zul.Box;
import org.zkoss.zul.Button;
import org.zkoss.zul.Div;
import org.zkoss.zul.Hbox;
import org.zkoss.zul.Include;
import org.zkoss.zul.Label;
import org.zkoss.zul.Textbox;
import org.zkoss.zul.Vbox;
import org.zkoss.zul.Window;

public class LoginByRichlet implements Richlet{

	
	@Override
	public void service(Page page) throws Exception {
		page.setTitle("Login Richlet Page");
		
		Div div = new Div();
		
		Window main = new Window("Login Page","normal",false);
		main.setHeight("100%");
		
		Box box = new Box();
		box.setPack("center");
		box.setAlign("center");
		box.setHeight("100%");
		box.setWidth("100%");
		
		
		Vbox vbox = new Vbox();
		vbox.setHeight("100%");
		vbox.setWidth("100%");
		vbox.setStyle("border:2px solid black; padding:20px");
		
		
		Hbox hbox = new Hbox();
		Label l1 = new Label("UserName");
		Textbox txtBox = new Textbox();
		txtBox.setId("userName");
		vbox.appendChild(l1);
		vbox.appendChild(txtBox);
		
		Hbox hbox2 = new Hbox();
		Label l2 = new Label("Password");
		Textbox passBox = new Textbox();
		passBox.setId("userPass");
		vbox.appendChild(l2);
		vbox.appendChild(passBox);
		
		Button btn = new Button("Submit");
		btn.setId("submitBtn");
		vbox.appendChild(btn);
		
		box.appendChild(vbox);
		
		main.appendChild(box);
		
		div.appendChild(main);
		
//		SecondRichlet sr = new SecondRichlet();
//		sr.service(page);
		
		
		
		
		div.setPage(page);
	}

	@Override
	public LanguageDefinition getLanguageDefinition() {
		return LanguageDefinition.lookup("xul/html");
	}

	
	@Override
	public void init(RichletConfig config) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void destroy() {
		// TODO Auto-generated method stub
		
	}

}
