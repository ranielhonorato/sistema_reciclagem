package service;

import entities.Cargo;
import java.util.List;
import repository.CargoRepository;

public class CargoService {
    private final CargoRepository cargoRepository;

    public CargoService() {
        this.cargoRepository = new CargoRepository();
    }

    public CargoService(CargoRepository cargoRepository) {
        this.cargoRepository = cargoRepository;
    }

    public Integer getIDCargo(Cargo cargo) {
        return cargo.getIdCargo();
    }

    public int cadastrarCargo(Cargo cargo) {
        return cargoRepository.cadastrar(cargo);
    }

    public List<Cargo> listarTodosOsCargos() {
        return cargoRepository.listarTodos();
    }

    public Cargo getCargo(int idCargo) {
        return cargoRepository.getCargo(idCargo);
    }

    public boolean deletarCargo(int idCargo) {
        return cargoRepository.deletarCargo(idCargo);
    }

    public boolean editarNomeCargo(int idCargo, String novoNome) {
        return cargoRepository.editarNomeCargo(idCargo, novoNome);
    }

    public boolean editarSalarioCargo(int idCargo, double novoSalario) {
        return cargoRepository.editarSalarioCargo(idCargo, novoSalario);
    }

    public boolean editarDescricaoCargo(int idCargo, String novaDescricao) {
        return cargoRepository.editarDescricaoCargo(idCargo, novaDescricao);
    }
}