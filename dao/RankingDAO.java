package tetris.dao;

import java.sql.Connection;

public class RankingDAO {
    private Connection connection;

    public RankingDAO() {
        connection = ConnectionManager.getInstance().getConnection();
    }

    // Métodos para guardar y consultar ranking
    // ...
}
