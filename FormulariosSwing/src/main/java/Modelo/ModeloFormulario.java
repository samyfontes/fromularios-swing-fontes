package Modelo;

public class ModeloFormulario {
    private String nombre;
    private String apellido;
    private String dni;
    private String pasaporte;
    private String telefono;
    private String codigoPostal;
    private String domicilio;

    
    public void setNombre(String nombre) { this.nombre = nombre.trim(); }
    public void setApellido(String apellido) { this.apellido = apellido.trim(); }
    public void setDni(String dni) { this.dni = dni.trim(); }
    public void setPasaporte(String pasaporte) { this.pasaporte = pasaporte.trim(); }
    public void setTelefono(String telefono) { this.telefono = telefono.trim(); }
    public void setCodigoPostal(String cp) { this.codigoPostal = cp.trim(); }
    public void setDomicilio(String domicilio) { this.domicilio = domicilio.trim(); }

    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    
    public boolean nombreValido() {
        return nombre.matches("[A-Za-zÁÉÍÓÚáéíóúñÑ]{1,20}");
    }
    public boolean apellidoValido() {
        return apellido.matches("[A-Za-zÁÉÍÓÚáéíóúñÑ]{1,20}");
    }
    public boolean dniValido() {
        if (dni.isEmpty()) return true;
        if (!dni.matches("\\d{8}")) return false;
        int val = Integer.parseInt(dni);
        return val >= 10000000 && val <= 60000000;
    }
    public boolean pasaporteValido() {
        if (pasaporte.isEmpty()) return true;
        if (!pasaporte.matches("[A-Z]{1}\\d{8}")) return false;
        int val = Integer.parseInt(pasaporte.substring(1));
        return val >= 10000000 && val <= 60000000;
    }
    public boolean telefonoValido() {
        return telefono.matches("[0-9+()\\- ]{7,}");
    }
    public boolean cpValido() {
        return codigoPostal.matches("\\d{4}");
    }
    public boolean domicilioValido() {
        return domicilio.length() > 0 && domicilio.length() <= 50;
    }
    public boolean exclusividadDniPasaporte() {
        return !( !dni.isEmpty() && !pasaporte.isEmpty());
    }

    public String resumenErrores() {
        StringBuilder sb = new StringBuilder();
        if (!nombreValido()) sb.append("- Nombre inválido (solo letras, max 20)\n");
        if (!apellidoValido()) sb.append("- Apellido inválido (solo letras, max 20)\n");
        if (!dniValido()) sb.append("- DNI inválido (8 dígitos entre 10000000 y 60000000)\n");
        if (!pasaporteValido()) sb.append("- Pasaporte inválido (Letra + 8 dígitos entre 10000000 y 60000000)\n");
        if (!exclusividadDniPasaporte()) sb.append("- Solo DNI o Pasaporte puede estar completo, no ambos.\n");
        if (!telefonoValido()) sb.append("- Teléfono inválido (>=6 caracteres, dígitos y +()- )\n");
        if (!cpValido()) sb.append("- Código Postal inválido (4 dígitos)\n");
        if (!domicilioValido()) sb.append("- Domicilio inválido (1-50 caracteres)\n");
        return sb.toString();
    }
}
