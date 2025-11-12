package com.salesianostriana.dam.tareaDTO_01;

public class AlumnoMapper {
    public AlumnoDTO toDTO (Alumnos alumno){
        if (alumno == null) return null;

        return new AlumnoDTO(
                alumno.get,
                alumno.getNombre(),
                alumno.getApellido1(),
                alumno.getApellido2(),
                alumno.getTelefono(),
                alumno.getEmail()
        );


    }


}
