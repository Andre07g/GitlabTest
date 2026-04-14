package com.example.controller;

import org.zkoss.zk.ui.Component;
import org.zkoss.zk.ui.event.Event;
import org.zkoss.zk.ui.event.EventListener;
import org.zkoss.zk.ui.util.GenericForwardComposer;
import org.zkoss.zul.Button;
import org.zkoss.zul.Label;

public class HelloController extends GenericForwardComposer {

    private Label lblMessage;
    private Button btnClick;

    public void doAfterCompose(Component comp) throws Exception {
        super.doAfterCompose(comp);
        lblMessage.setValue("Controlador inicializado correctamente");
    }

    public void onClick$btnClick() {
        lblMessage.setValue("¡Botón clickeado!");
    }
}