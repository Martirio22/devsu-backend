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

import com.ptec.cbanc.aplicacion.casosuso.entrada.IClienteUseCase;
import com.ptec.cbanc.presentacion.dto.request.ClienteRequestDTO;
import com.ptec.cbanc.presentacion.dto.request.PersonaRequestDTO;
import com.ptec.cbanc.presentacion.dto.response.ClienteResponseDTO;
import com.ptec.cbanc.presentacion.dto.response.PersonaResponseDTO;
import com.ptec.cbanc.presentacion.mapeador.IClienteDTOMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/cliente")
public class ClienteControlador {

	private final IClienteUseCase clienteUseCase;
	private final IClienteDTOMapper mapper;
	
	public ClienteControlador(IClienteUseCase clienteUseCase, IClienteDTOMapper mapper) {
		super();
		this.clienteUseCase = clienteUseCase;
		this.mapper = mapper;
	}
	
	@GetMapping
    public List<ClienteResponseDTO> listarClientes() {
        return clienteUseCase.listarClientes()
                .stream()
                .map(mapper::toResponseDTO)
                .toList();
    }

    @GetMapping("/{idPersona}")
    public ClienteResponseDTO buscarClientePorId(@PathVariable("idPersona") Long idPersona) {
        return mapper.toResponseDTO(clienteUseCase.buscarClientePorId(idPersona));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClienteResponseDTO guardarCliente(@Valid @RequestBody ClienteRequestDTO request) {
        // En POST, ideal que request.idPersona venga null
        return mapper.toResponseDTO(clienteUseCase.guardarCliente(mapper.toDomain(request)));
    }

    @PutMapping("/{idPersona}")
    public ClienteResponseDTO reemplazar(@PathVariable("idPersona") Long idPersona,
                                         @Valid @RequestBody ClienteRequestDTO request) {
        request.setIdPersona(idPersona);
        return mapper.toResponseDTO(clienteUseCase.guardarCliente(mapper.toDomain(request)));
    }

    @PatchMapping("/{idPersona}")
    public ClienteResponseDTO actualizarParcial(@PathVariable("idPersona") Long idPersona,
                                                @Valid @RequestBody ClienteRequestDTO request) {
        request.setIdPersona(idPersona);
        return mapper.toResponseDTO(clienteUseCase.guardarCliente(mapper.toDomain(request)));
    }

    @DeleteMapping("/{idPersona}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminarCliente(@PathVariable("idPersona") Long idPersona) {
        clienteUseCase.eliminarCliente(idPersona);
    }
}
