package tetris.dao;

import java.sql.Connection;

public class GameDAO {
    private Connection connection;

    public GameDAO() {
        connection = ConnectionManager.getInstance().getConnection();
    }

    // Métodos para guardar y cargar partidas
    // ...
}
