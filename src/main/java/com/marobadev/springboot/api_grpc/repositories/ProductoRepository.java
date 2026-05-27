package com.marobadev.springboot.api_grpc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.marobadev.springboot.api_grpc.model.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, String> {

}
