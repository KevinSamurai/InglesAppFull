package com.example.app_presentar.Model;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

public class Manager {
    //DECLARAMOS VARIABLES PARA LLAMAR LA CONEXION
    private ConexionBD conexionBD;
    private SQLiteDatabase db;

    public Manager(Context context){
        //LLAMAMOS AL CONSTRUCTOR DE LA CONEXION
        conexionBD = new ConexionBD(context);
    }
    //METODO PARA  ABRIR LA CONEXION BD MODO ESCRITURA
    public void openBdWr(){
        //abrimos la conexion modo escritura
        db = conexionBD.getWritableDatabase();
    }
    //METODO PARA ABRIR LA CONEXION BD MODO LECTURA
    public void openBdRd(){
        //abrimos la conexion modo lectura
        db=conexionBD.getReadableDatabase();
    }

    public void closeBd(){
        db.close();
    }

    //METODO PARA INSERTAR DATOS
public long insertarDatos(Datos datos){
        openBdWr();
    ContentValues values = new ContentValues();
    values.put("NOMBRE", datos.getNombre());
    values.put("APELLIDO", datos.getApellido());
    values.put("APODO",datos.getApodo());
    values.put("COLEGIO",datos.getColegio());
    values.put("GENERO",datos.getGenero());
    //insertamos datos en la base de datos
    long id=db.insert("DATOS", null, values);
    //cerramos base de datos
    return id;
}
}
