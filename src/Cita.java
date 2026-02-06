class Cita {

    private String idCita;
    private String fechaHoraCita;
    private String motivo;
    private String doctorId;
    private String pacienteId;

    public Cita(String idCita, String fechaHoraCita, String motivo, String doctorId, String pacienteId) {
        this.idCita = idCita;
        this.fechaHoraCita = fechaHoraCita;
        this.motivo = motivo;
        this.doctorId = doctorId;
        this.pacienteId = pacienteId;
    }

    public String getIdCita() {
        return idCita;
    }

    public String getFechaHoraCita() {
        return fechaHoraCita;
    }

    public String getMotivo() {
        return motivo;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public String getPacienteId() {
        return pacienteId;
    }

    @Override
    public String toString() {
        return "Cita{" +
                "idCita='" + idCita + '\'' +
                ", fechaHoraCita='" + fechaHoraCita + '\'' +
                ", motivo='" + motivo + '\'' +
                ", doctorId='" + doctorId + '\'' +
                ", pacienteId='" + pacienteId + '\'' +
                '}';
    }
}