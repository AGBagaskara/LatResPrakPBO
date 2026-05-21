package Model.Recruit;

import java.util.List;

public interface InterfaceDAORecruit {

    public void insert(ModelRecruit recruit);

    public void update(ModelRecruit recruit);

    public void delete(int id);

    public List<ModelRecruit> getAll();
}
