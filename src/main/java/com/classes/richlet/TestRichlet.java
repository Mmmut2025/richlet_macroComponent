package com.classes.richlet;

import org.zkoss.zk.ui.GenericRichlet;
import org.zkoss.zk.ui.Page;
import org.zkoss.zul.Button;
import org.zkoss.zul.Label;
import org.zkoss.zul.Textbox;
import org.zkoss.zul.Window;

public class TestRichlet extends GenericRichlet{
	@Override
	public void service(Page page) throws Exception {
		page.setTitle("Richlet Page");
		Window w1 = new Window("Richlet page", "normal", false);
		
		w1.appendChild(new Label("Say something"));
		
		Textbox inputbox = new Textbox();
		inputbox.setId("msg");
		w1.appendChild(inputbox);
		
		Button b1 = new Button();
		b1.setLabel("Greet");
		w1.appendChild(b1);
		
		w1.setPage(page);
	}
}
