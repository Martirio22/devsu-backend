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

import com.ptec.cbanc.aplicacion.casosuso.entrada.IMovimientoUseCase;
import com.ptec.cbanc.presentacion.dto.request.MovimientoRequestDTO;
import com.ptec.cbanc.presentacion.dto.response.MovimientoResponseDTO;
import com.ptec.cbanc.presentacion.mapeador.IMovimientoDTOMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/movimiento")
public class MovimientoControlador {

	private final IMovimientoUseCase movimientoUseCase;
    private final IMovimientoDTOMapper mapper;

    public MovimientoControlador(IMovimientoUseCase movimientoUseCase, IMovimientoDTOMapper mapper) {
        this.movimientoUseCase = movimientoUseCase;
        this.mapper = mapper;
    }

    @GetMapping
    public List<MovimientoResponseDTO> listar() {
        return movimientoUseCase.listarMovimientos()
                .stream()
                .map(mapper::toResponseDTO)
                .toList();
    }

    @GetMapping("/{idMovimiento}")
    public MovimientoResponseDTO obtenerPorId(@PathVariable Long idMovimiento) {
        return mapper.toResponseDTO(movimientoUseCase.buscarMovimientoPorId(idMovimiento));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MovimientoResponseDTO crear(@Valid @RequestBody MovimientoRequestDTO request) {
        // request.idMovimiento idealmente null en POST
        return mapper.toResponseDTO(movimientoUseCase.guardarMovimiento(mapper.toDomain(request)));
    }

    @PutMapping("/{idMovimiento}")
    public MovimientoResponseDTO reemplazar(@PathVariable Long idMovimiento,
                                           @Valid @RequestBody MovimientoRequestDTO request) {
        request.setIdMovimiento(idMovimiento);
        return mapper.toResponseDTO(movimientoUseCase.guardarMovimiento(mapper.toDomain(request)));
    }

    // Opción C: PATCH = PUT (body completo)
    @PatchMapping("/{idMovimiento}")
    public MovimientoResponseDTO actualizar(@PathVariable Long idMovimiento,
                                           @Valid @RequestBody MovimientoRequestDTO request) {
        request.setIdMovimiento(idMovimiento);
        return mapper.toResponseDTO(movimientoUseCase.guardarMovimiento(mapper.toDomain(request)));
    }

    @DeleteMapping("/{idMovimiento}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long idMovimiento) {
        movimientoUseCase.eliminarMovimiento(idMovimiento);
    }
}
