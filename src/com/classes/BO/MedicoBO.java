package com.classes.BO;

import com.interfaces.IPersistencia;

public class MedicoBO<T> extends GenericBO<T> {
    public MedicoBO(IPersistencia<T> p) {
        super(p);
    } 

}
