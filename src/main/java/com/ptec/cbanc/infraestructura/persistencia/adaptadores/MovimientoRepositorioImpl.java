package com.ptec.cbanc.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.ptec.cbanc.dominio.entidades.Movimiento;
import com.ptec.cbanc.dominio.repositorios.IMovimientoRepositorio;
import com.ptec.cbanc.infraestructura.persistencia.jpa.CuentaJpa;
import com.ptec.cbanc.infraestructura.persistencia.jpa.MovimientoJpa;
import com.ptec.cbanc.infraestructura.persistencia.mapeadores.IMovimientoJpaMapper;
import com.ptec.cbanc.infraestructura.repositorio.ICuentaJpaRepositorio;
import com.ptec.cbanc.infraestructura.repositorio.IMovimientoJpaRepositorio;

public class MovimientoRepositorioImpl implements IMovimientoRepositorio {
	
	private final IMovimientoJpaRepositorio movimientoJpaRepo;
    private final ICuentaJpaRepositorio cuentaJpaRepo;
    private final IMovimientoJpaMapper mapper;

    public MovimientoRepositorioImpl(IMovimientoJpaRepositorio movimientoJpaRepo,
                                     ICuentaJpaRepositorio cuentaJpaRepo,
                                     IMovimientoJpaMapper mapper) {
        this.movimientoJpaRepo = movimientoJpaRepo;
        this.cuentaJpaRepo = cuentaJpaRepo;
        this.mapper = mapper;
    }

    @Override
    public Movimiento guardarMovimiento(Movimiento movimiento) {

        MovimientoJpa entity = mapper.toEntity(movimiento);

        Long idCuenta = movimiento.getIdCuenta();
        CuentaJpa cuenta = cuentaJpaRepo.findById(idCuenta)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));

        entity.setCuenta(cuenta); // CLAVE

        MovimientoJpa guardado = movimientoJpaRepo.save(entity);
        return mapper.toDomain(guardado);
    }

	@Override
	public Optional<Movimiento> buscarMovimientoPorId(Long idMovimiento) {
		return movimientoJpaRepo.findById(idMovimiento).map(mapper::toDomain);
	}

	@Override
	public List<Movimiento> listarMovimientos() {
		return movimientoJpaRepo.findAll().stream().map(mapper::toDomain).toList();
	}

	@Override
	public void eliminarMovimiento(Long idMovimiento) {
		movimientoJpaRepo.deleteById(idMovimiento);
	}
	
	
	

}
