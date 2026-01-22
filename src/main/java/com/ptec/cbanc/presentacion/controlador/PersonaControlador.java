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

import com.ptec.cbanc.aplicacion.casosuso.entrada.IPersonaUseCase;
import com.ptec.cbanc.presentacion.dto.request.PersonaRequestDTO;
import com.ptec.cbanc.presentacion.dto.response.PersonaResponseDTO;
import com.ptec.cbanc.presentacion.mapeador.IPersonaDTOMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/persona")
public class PersonaControlador {

	private final IPersonaUseCase personaUseCase;
	private final IPersonaDTOMapper mapper;
	
	public PersonaControlador(IPersonaUseCase personaUseCase, IPersonaDTOMapper mapper) {
		super();
		this.personaUseCase = personaUseCase;
		this.mapper = mapper;
	}
	
	@GetMapping
	public List<PersonaResponseDTO> listarPersonas() {
		return personaUseCase.listarPersonas().stream().map(mapper:: toResponseDTO).toList();
	}
	
	@GetMapping("/{idPersona}")
    public PersonaResponseDTO obtenerPorId(@PathVariable("idPersona") Long idPersona) {
        return mapper.toResponseDTO(personaUseCase.buscarPerosnaPorId(idPersona));
    }
	
	@PostMapping
	@ResponseStatus(code = HttpStatus.CREATED)
	public PersonaResponseDTO guardarPersona(@Valid @RequestBody PersonaRequestDTO request) {
		return mapper.toResponseDTO(personaUseCase.guardarPersona(mapper.toDomain(request)));
	}
	
	@PutMapping("/{idPersona}")
    public PersonaResponseDTO reemplazar(@PathVariable("idPersona") Long idPersona,
                                        @Valid @RequestBody PersonaRequestDTO request) {
        request.setIdPersona(idPersona);
        return mapper.toResponseDTO(personaUseCase.guardarPersona(mapper.toDomain(request)));
    }

    @PatchMapping("/{idPersona}")
    public PersonaResponseDTO actualizarParcial(@PathVariable("idPersona") Long idPersona,
                                               @RequestBody PersonaRequestDTO request) {
        request.setIdPersona(idPersona);
        return mapper.toResponseDTO(personaUseCase.guardarPersona(mapper.toDomain(request)));
    }
	
	@DeleteMapping("/{idPersona}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable("idPersona") Long idPersona) {
        personaUseCase.eliminarPersona(idPersona);
    }
}
