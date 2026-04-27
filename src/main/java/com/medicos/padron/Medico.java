package com.medicos.padron;

public class Medico {
        private String nombre;
        private String cedula;
        private String especialidad;
        private String institucion;
        private String tipoContrato;

        public Medico(String nombre, String cedula, String especialidad, String institucion, String tipoContrato) {
            this.nombre = nombre;
            this.cedula = cedula;
            this.especialidad = especialidad;
            this.institucion = institucion;
            this.tipoContrato = tipoContrato;
        }


        public String getNombre() { return nombre; }
        public String getCedula() { return cedula; }
        public String getEspecialidad() { return especialidad; }
        public String getInstitucion() { return institucion; }
        public String getTipoContrato() { return tipoContrato; }
    }

