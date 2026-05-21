package Model.Recruit;

import Model.Connector;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DAORecruit implements InterfaceDAORecruit {

    @Override
    public void insert(ModelRecruit recruit) {
        try {
            String query = "INSERT INTO recruit (nama, path, writing, coding, interview, score, status) "
                         + "VALUES (?, ?, ?, ?, ?, ?, ?);";

            PreparedStatement statement = Connector.Connect().prepareStatement(query);
            statement.setString(1, recruit.getNama());
            statement.setString(2, recruit.getPath());
            statement.setInt(3, recruit.getWriting());
            statement.setInt(4, recruit.getCoding());
            statement.setInt(5, recruit.getInterview());
            statement.setFloat(6, recruit.getScore());
            statement.setString(7, recruit.getStatus());

            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            System.out.println("Insert Failed: " + e.getLocalizedMessage());
        }
    }

    @Override
    public void update(ModelRecruit recruit) {
        try {
            String query = "UPDATE recruit SET nama=?, path=?, writing=?, coding=?, "
                         + "interview=?, score=?, status=? WHERE id=?;";

            PreparedStatement statement = Connector.Connect().prepareStatement(query);
            statement.setString(1, recruit.getNama());
            statement.setString(2, recruit.getPath());
            statement.setInt(3, recruit.getWriting());
            statement.setInt(4, recruit.getCoding());
            statement.setInt(5, recruit.getInterview());
            statement.setFloat(6, recruit.getScore());
            statement.setString(7, recruit.getStatus());
            statement.setInt(8, recruit.getId());

            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            System.out.println("Update Failed: " + e.getLocalizedMessage());
        }
    }

    @Override
    public void delete(int id) {
        try {
            String query = "DELETE FROM recruit WHERE id=?;";

            PreparedStatement statement = Connector.Connect().prepareStatement(query);
            statement.setInt(1, id);

            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            System.out.println("Delete Failed: " + e.getLocalizedMessage());
        }
    }

    @Override
    public List<ModelRecruit> getAll() {
        List<ModelRecruit> listRecruit = null;

        try {
            listRecruit = new ArrayList<>();

            Statement statement = Connector.Connect().createStatement();
            String query = "SELECT * FROM recruit;";
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {
                ModelRecruit r = new ModelRecruit();
                r.setId(resultSet.getInt("id"));
                r.setNama(resultSet.getString("nama"));
                r.setPath(resultSet.getString("path"));
                r.setWriting(resultSet.getInt("writing"));
                r.setCoding(resultSet.getInt("coding"));
                r.setInterview(resultSet.getInt("interview"));
                r.setScore(resultSet.getFloat("score"));
                r.setStatus(resultSet.getString("status"));

                listRecruit.add(r);
            }

            statement.close();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getLocalizedMessage());
        }

        return listRecruit;
    }
}
