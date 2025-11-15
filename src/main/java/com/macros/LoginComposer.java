package com.macros;

import org.zkoss.zk.ui.Component;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zul.Messagebox;

import dao.UserDao;

public class LoginComposer extends SelectorComposer<Component>{
	@Wire LoginScreen ls;
	
	@Override
	public void doAfterCompose(Component comp) throws Exception {
		super.doAfterCompose(comp);
	}
	
	@Listen("onSubmit=#ls")
	public void submitData() {
		String name = ls.getUserName();
		String pass = ls.getUserPassword();
		
		if(UserDao.validateUser(name,pass)) {
			Messagebox.show("You successfully login");
			Executions.sendRedirect("WEB-INF/macrosfile/calculator.zul");
		}
		else {
			Messagebox.show("You are not authorized to access page");
		}
	}
}
