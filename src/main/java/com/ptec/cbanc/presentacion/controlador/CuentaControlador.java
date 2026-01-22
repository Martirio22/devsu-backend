package com.ptec.cbanc.presentacion.controlador;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.ptec.cbanc.aplicacion.casosuso.entrada.ICuentaUseCase;
import com.ptec.cbanc.presentacion.dto.request.CuentaRequestDTO;
import com.ptec.cbanc.presentacion.dto.response.CuentaResponseDTO;
import com.ptec.cbanc.presentacion.mapeador.ICuentaDTOMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/cuenta")
public class CuentaControlador {

	private final ICuentaUseCase cuentaUseCase;
    private final ICuentaDTOMapper mapper;

    public CuentaControlador(ICuentaUseCase cuentaUseCase, ICuentaDTOMapper mapper) {
        this.cuentaUseCase = cuentaUseCase;
        this.mapper = mapper;
    }

    @GetMapping
    public List<CuentaResponseDTO> listar() {
        return cuentaUseCase.listarCuentas()
                .stream()
                .map(mapper::toResponseDTO)
                .toList();
    }

    @GetMapping("/{idCuenta}")
    public CuentaResponseDTO obtenerPorId(@PathVariable Long idCuenta) {
        return mapper.toResponseDTO(cuentaUseCase.buscarCuentaPorId(idCuenta));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CuentaResponseDTO crear(@Valid @RequestBody CuentaRequestDTO request) {
        // request.idCuenta idealmente null en POST
        return mapper.toResponseDTO(cuentaUseCase.guardarCuenta(mapper.toDomain(request)));
    }

    @PutMapping("/{idCuenta}")
    public CuentaResponseDTO reemplazar(@PathVariable Long idCuenta,
                                        @Valid @RequestBody CuentaRequestDTO request) {
        request.setIdCuenta(idCuenta);
        return mapper.toResponseDTO(cuentaUseCase.guardarCuenta(mapper.toDomain(request)));
    }

    // Opción C: PATCH = PUT (body completo)
    @PatchMapping("/{idCuenta}")
    public CuentaResponseDTO actualizar(@PathVariable Long idCuenta,
                                        @Valid @RequestBody CuentaRequestDTO request) {
        request.setIdCuenta(idCuenta);
        return mapper.toResponseDTO(cuentaUseCase.guardarCuenta(mapper.toDomain(request)));
    }

    @DeleteMapping("/{idCuenta}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long idCuenta) {
        cuentaUseCase.eliminarCuenta(idCuenta);
    }
}
