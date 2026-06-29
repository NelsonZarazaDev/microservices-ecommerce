package com.ecommerce.product_service.service.impl;

import com.ecommerce.product_service.dto.ProductRequestDto;
import com.ecommerce.product_service.dto.ProductResponseDto;
import com.ecommerce.product_service.exception.ResourceNotFoundException;
import com.ecommerce.product_service.mapper.ProductMapper;
import com.ecommerce.product_service.model.Product;
import com.ecommerce.product_service.repository.ProductRepository;
import com.ecommerce.product_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;
    private final ProductMapper productMapper;

    @Override
    public ProductResponseDto createProduct(ProductRequestDto requestDto) {
        Product product = productMapper.toProduct(requestDto);
        Product createProduct = repository.save(product);
        return productMapper.toProductResponseDTO(createProduct);
    }

    @Override
    public List<ProductResponseDto> getAllsProducts() {
        return repository.findAll()
                .stream()
                .map(productMapper::toProductResponseDTO)
                .toList();
    }

    @Override
    public ProductResponseDto getProductById(String id) {
        Product product = repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Producto", "id", id));
        return productMapper.toProductResponseDTO(product);
    }

    @Override
    public ProductResponseDto updateProduct(String id, ProductRequestDto productRequest) {
        Product product = repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Producto", "id", id));
        productMapper.updateProductFromRequest(productRequest, product);
        Product updatedProduct = repository.save(product);
        return productMapper.toProductResponseDTO(updatedProduct);
    }

    @Override
    public void deleteProduct(String id) {
        if (!repository.existsById(id)){
            throw new ResourceNotFoundException("Producto no encontrado", "id", id);
        }
        repository.deleteById(id);
    }
}
