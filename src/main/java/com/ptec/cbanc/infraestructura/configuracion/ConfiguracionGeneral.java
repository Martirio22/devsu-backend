package com.ptec.cbanc.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.ptec.cbanc.aplicacion.casosuso.entrada.IClienteUseCase;
import com.ptec.cbanc.aplicacion.casosuso.entrada.ICuentaUseCase;
import com.ptec.cbanc.aplicacion.casosuso.entrada.IMovimientoUseCase;
import com.ptec.cbanc.aplicacion.casosuso.entrada.IPersonaUseCase;
import com.ptec.cbanc.aplicacion.casosuso.impl.ClienteUseCaseImpl;
import com.ptec.cbanc.aplicacion.casosuso.impl.CuentaUseCaseImpl;
import com.ptec.cbanc.aplicacion.casosuso.impl.MovimientoUseCaseImpl;
import com.ptec.cbanc.aplicacion.casosuso.impl.PersonaUseCaseImpl;
import com.ptec.cbanc.dominio.repositorios.IClienteRepositorio;
import com.ptec.cbanc.dominio.repositorios.ICuentaRepositorio;
import com.ptec.cbanc.dominio.repositorios.IMovimientoRepositorio;
import com.ptec.cbanc.dominio.repositorios.IPersonaRepositorio;
import com.ptec.cbanc.infraestructura.persistencia.adaptadores.ClienteRepositorioImpl;
import com.ptec.cbanc.infraestructura.persistencia.adaptadores.CuentaRepositorioImpl;
import com.ptec.cbanc.infraestructura.persistencia.adaptadores.MovimientoRepositorioImpl;
import com.ptec.cbanc.infraestructura.persistencia.adaptadores.PersonaRepositorioImpl;
import com.ptec.cbanc.infraestructura.persistencia.mapeadores.IClienteJpaMapper;
import com.ptec.cbanc.infraestructura.persistencia.mapeadores.ICuentaJpaMapper;
import com.ptec.cbanc.infraestructura.persistencia.mapeadores.IMovimientoJpaMapper;
import com.ptec.cbanc.infraestructura.persistencia.mapeadores.IPersonaJpaMapper;
import com.ptec.cbanc.infraestructura.repositorio.IClienteJpaRepositorio;
import com.ptec.cbanc.infraestructura.repositorio.ICuentaJpaRepositorio;
import com.ptec.cbanc.infraestructura.repositorio.IMovimientoJpaRepositorio;
import com.ptec.cbanc.infraestructura.repositorio.IPersonaJpaRepositorio;

@Configuration
public class ConfiguracionGeneral {

	@Bean
	IPersonaRepositorio personaRepositorio(IPersonaJpaRepositorio jpaRepository, IPersonaJpaMapper entityMapper) {
		return new PersonaRepositorioImpl(jpaRepository, entityMapper);
	}
	
	@Bean
	IPersonaUseCase personaUseCase(IPersonaRepositorio repositorio) {
		return new PersonaUseCaseImpl(repositorio);
	}
	
	
	@Bean
	IClienteRepositorio clienteRepositorio(IClienteJpaRepositorio jpaRepository, IClienteJpaMapper entityMapper) {
		return new ClienteRepositorioImpl(jpaRepository, entityMapper);
	}
	
	@Bean
	IClienteUseCase clienteUseCase(IClienteRepositorio repositorio) {
		return new ClienteUseCaseImpl(repositorio);
	}
	
	
	//@Bean
	/*ICuentaRepositorio cuentaRepositorio(ICuentaJpaRepositorio jpaRepository, ICuentaJpaMapper entityMapper) {
		return new CuentaRepositorioImpl(jpaRepository, entityMapper);
	}*/
	@Bean
	ICuentaRepositorio cuentaRepositorio(ICuentaJpaRepositorio cuentaJpaRepo,
	                                     IClienteJpaRepositorio clienteJpaRepo,
	                                     ICuentaJpaMapper entityMapper) {
	    return new CuentaRepositorioImpl(cuentaJpaRepo, clienteJpaRepo, entityMapper);
	}
	
	@Bean
	ICuentaUseCase cuentaUseCase(ICuentaRepositorio repositorio) {
		return new CuentaUseCaseImpl(repositorio);
	}

	
	@Bean
	IMovimientoRepositorio movimientoRepositorio(IMovimientoJpaRepositorio movimientoRepo,
	                                             ICuentaJpaRepositorio cuentaRepo,
	                                             IMovimientoJpaMapper mapper) {
	    return new MovimientoRepositorioImpl(movimientoRepo, cuentaRepo, mapper);
	}
	
	@Bean
	IMovimientoUseCase movimientoUseCase(IMovimientoRepositorio repositorio) {
		return new MovimientoUseCaseImpl(repositorio);
	}
}
