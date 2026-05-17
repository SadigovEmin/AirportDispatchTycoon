package skyways.service;
import skyways.model.Aircraft;

public interface IGroundService {
    boolean canService(Aircraft plane);
    String serviceFlight(Aircraft plane);

}
