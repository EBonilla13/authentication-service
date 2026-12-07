package com.auth.service_authentication.infrastructure.adapter.out.persistence.mappers;

import com.auth.service_authentication.application.dtos.out.PagedDtoOut;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class PageMapper {

    public PageMapper(){}

    // Esta clase esta disenada con Genericos para transformar una lista paginada con la interface Page a una Clase propia denominada
    // PagedResponse evitando usar la interface en la capa de aplicacion.
    // <E, D> E es elemento de entrada (Puede ser una entidad de la capa de infraestructura) y D el elemento de salida (Puede ser
    //  un DTO de la capa de aplicacion)
    // Para construir el objeto se le debe de pasar una lista que implemente la interface Page<E> ademas, se hace uso de la interface
    // funcional Function<E, D> que recibe E y produce D. Tambien requiere de mas atributos la lista que implementa Page<E>
    public <E, D> PagedDtoOut<D> map(
            Page<E> page,
            Function<E, D> mapper){

        return new PagedDtoOut<>(
                page.getContent()
                        .stream()
                        .map(mapper)
                        .collect(Collectors.toList()),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isLast()
        );
    }
}
