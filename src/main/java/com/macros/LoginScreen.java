package com.macros;

import java.beans.EventSetDescriptor;

import org.zkoss.zk.ui.HtmlMacroComponent;
import org.zkoss.zk.ui.event.Events;
import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zul.Button;
import org.zkoss.zul.Textbox;

public class LoginScreen extends HtmlMacroComponent{
	@Wire Textbox uName;
	@Wire Textbox uPass;
	
	@Wire Button submit;
	
	public LoginScreen() {
		setMacroURI("WEB-INF/macrosfile/login.zul");
	}
	
	@Override
	public void afterCompose() {
		super.afterCompose();
		submit.addForward(Events.ON_CLICK , this , "onSubmit");
	}
	
	public String getUserName() {
		return uName.getText();
	}
	
	public String getUserPassword() {
		return uPass.getText();
	}
	
	@Listen("onClick=#reset")
	public void resetAll() {
		uName.setText("");
		uPass.setText("");
	}
}
