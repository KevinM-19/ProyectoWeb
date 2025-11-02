package modelo;

import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import modelo.Departamento;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2025-11-01T20:24:07")
@StaticMetamodel(Empleado.class)
public class Empleado_ { 

    public static volatile SingularAttribute<Empleado, Departamento> idDep;
    public static volatile SingularAttribute<Empleado, Integer> idEmp;
    public static volatile SingularAttribute<Empleado, String> cargo;
    public static volatile SingularAttribute<Empleado, String> nombre;

}