package com.classes.BO;

import com.interfaces.IPersistencia;

public class PacienteBO<T> extends GenericBO<T> {
    public PacienteBO(IPersistencia<T> p) {
        super(p);
    } 

}
