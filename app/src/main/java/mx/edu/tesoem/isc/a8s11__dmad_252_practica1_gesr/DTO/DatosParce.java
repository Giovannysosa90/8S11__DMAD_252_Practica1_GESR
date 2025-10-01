package mx.edu.tesoem.isc.a8s11__dmad_252_practica1_gesr.DTO;

import android.os.Parcel;
import android.os.Parcelable;

public class DatosParce implements Parcelable {
    private String nombre;

    private String edad;

    private String correo;

    private char sexo;

    public DatosParce() {

    }

    public DatosParce(String nombre, String edad, String correo, char sexo) {
        this.nombre = nombre;
        this.edad = edad;
        this.correo = correo;
        this.sexo = sexo;
    }

    protected DatosParce(Parcel in) {
        nombre = in.readString();
        edad = in.readString();
        correo = in.readString();
        sexo = (char) in.readInt();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(nombre);
        dest.writeString(edad);
        dest.writeString(correo);
        dest.writeInt((int) sexo);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<DatosParce> CREATOR = new Creator<DatosParce>() {
        @Override
        public DatosParce createFromParcel(Parcel in) {
            return new DatosParce(in);
        }

        @Override
        public DatosParce[] newArray(int size) {
            return new DatosParce[size];
        }
    };

    public String getEdad() {
        return edad;
    }

    public void setEdad(String edad) {
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }
}
