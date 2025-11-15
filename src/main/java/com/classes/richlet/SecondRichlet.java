package com.classes.richlet;


import org.zkoss.zk.ui.GenericRichlet;
import org.zkoss.zk.ui.Page;
import org.zkoss.zul.Borderlayout;
import org.zkoss.zul.Center;
import org.zkoss.zul.Hbox;
import org.zkoss.zul.Inputgroup;
import org.zkoss.zul.Label;
import org.zkoss.zul.South;
import org.zkoss.zul.Textbox;
import org.zkoss.zul.Vbox;
import org.zkoss.zul.Window;

public class SecondRichlet extends GenericRichlet{

	@Override
	public void service(Page page) throws Exception {
		page.setTitle("2nd Richlet page");
		
		Window main = new Window("window of 2nd richlet","normal" , false);
		main.setHeight("100%");
		
		Borderlayout bl = new Borderlayout();
		
		Center center = new Center();
		Vbox box = new Vbox();
		box.setId("messageBox");
		center.appendChild(box);
		bl.appendChild(center);
		
		
		South south = new South();
		Inputgroup ig = new Inputgroup();
		ig.appendChild(new Label("Username"));
		Textbox userName = new Textbox();
		userName.setId("uId");
		ig.appendChild(userName);
		
		Inputgroup ig2 = new Inputgroup();
		ig2.appendChild(new Label("Say something"));
		Textbox msgBOx = new Textbox();
		msgBOx.setId("msg");
		ig2.appendChild(msgBOx);
		
		Hbox hbox = new Hbox();
		hbox.appendChild(ig);
		hbox.appendChild(ig2);
		
		south.appendChild(hbox);
		
		bl.appendChild(south);
		
		main.appendChild(bl);
		
		main.setPage(page);
	}
}
