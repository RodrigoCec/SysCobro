package com.mycompany.database;

public class DatabaseConfig {
    // Configuración de la base de datos
    public static final String HOST = "localhost";
    public static final String PORT = "3306";
    public static final String DATABASE = "bdagua2025";
    public static final String URL = "jdbc:mysql://" + HOST + ":" + PORT + "/" + DATABASE;
    public static final String USER = "root";
    public static final String PASSWORD = "";
    
    // Parámetros adicionales de conexión
    public static final String TIMEZONE = "UTC";
    public static final String ENCODING = "UTF-8";
    public static final int MAX_POOL_SIZE = 10;
    public static final int TIMEOUT = 30000; // 30 segundos
    
    // URL completa con parámetros
    public static final String FULL_URL = URL 
            + "?useUnicode=true"
            + "&characterEncoding=" + ENCODING
            + "&serverTimezone=" + TIMEZONE
            + "&connectTimeout=" + TIMEOUT;
} 