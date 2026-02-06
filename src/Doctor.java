public class Doctor {

    private String id;
    private String NombreDr;
    private String Especialidad;

    public Doctor(String id, String NombreDr, String Especialidad) {
        this.id = id;
        this.NombreDr = NombreDr;
        this.Especialidad = Especialidad;
    }
        public String getId() {
            return id;
        }

        public String getNombreDr() {
            return NombreDr;
        }

        public String Especialidad() {
            return Especialidad;
        }

        @Override
        public String toString() {
            return "Doctor{" +
                    "id='" + id + '\'' +
                    ", NombreDr='" + NombreDr + '\'' +
                    ", Especialidad='" + Especialidad + '\'' +
                    '}';
        }
    }


