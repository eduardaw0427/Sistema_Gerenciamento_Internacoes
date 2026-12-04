package com.classes.BO;

import com.interfaces.IPersistencia;

public class SetorBO<T> extends GenericBO<T> {
    public SetorBO(IPersistencia<T> p) {
        super(p);
    } 

}
