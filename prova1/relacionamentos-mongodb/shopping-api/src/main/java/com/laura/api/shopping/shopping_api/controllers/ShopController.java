package com.laura.api.shopping.shopping_api.controllers;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.laura.api.shopping.shopping_api.models.dto.ReportDTO;
import com.laura.api.shopping.shopping_api.models.dto.ShopDTO;
import com.laura.api.shopping.shopping_api.services.ShopService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/shopping")
@RequiredArgsConstructor
public class ShopController {

    private final ShopService shopService;

    @GetMapping
    public List<ShopDTO> getAll() {
        return shopService.getAll();
    }

    @GetMapping("/{id}")
    public ShopDTO findById(@PathVariable String id) {
        return shopService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ShopDTO create(@RequestBody @Valid ShopDTO shopDTO) {
        return shopService.save(shopDTO);
    }

    @GetMapping("/shopByUser")
    public List<ShopDTO> findByUserIdentifier(@RequestParam String userIdentifier) {
        return shopService.findByUserIdentifier(userIdentifier);
    }

    @GetMapping("/shopByDate")
    public List<ShopDTO> findByDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        return shopService.findByDate(startDate, endDate);
    }

    @GetMapping("/product/{productIdentifier}")
    public List<ShopDTO> findByProductIdentifier(@PathVariable String productIdentifier) {
        return shopService.findByProductIdentifier(productIdentifier);
    }

    @GetMapping("/search")
    public List<ShopDTO> search(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
            @RequestParam(required = false) Double minValue) {
        return shopService.search(startDate, endDate, minValue);
    }

    @GetMapping("/report")
    public List<ShopDTO> getReport(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        return shopService.findByDate(startDate, endDate);
    }
}
