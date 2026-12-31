package com.back.domain.search.service;


import com.back.domain.product.service.ProductService;
import com.back.domain.search.document.SearchProduct;
import com.back.domain.search.repository.SearchProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class SearchProductService {

    private final ProductService productService;
    private final SearchProductRepository searchProductRepository;

    public Page<SearchProduct> search(String keyword, Pageable pageable) {
        return searchProductRepository.findByName(keyword, pageable);
    }

    public void syncAll() {
        searchProductRepository.deleteAll();

        List<SearchProduct> searchProducts = productService.findAll().stream()
                .map(SearchProduct::from)
                .toList();

        searchProductRepository.saveAll(searchProducts);

        log.info("검색용 상품 {}건 저장", searchProducts.size());
    }
}
