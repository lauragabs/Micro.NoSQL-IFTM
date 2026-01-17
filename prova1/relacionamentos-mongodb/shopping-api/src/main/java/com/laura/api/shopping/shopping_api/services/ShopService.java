package com.laura.api.shopping.shopping_api.services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.laura.api.shopping.shopping_api.models.Item;
import com.laura.api.shopping.shopping_api.models.Shop;
import com.laura.api.shopping.shopping_api.models.dto.ItemDTO;
import com.laura.api.shopping.shopping_api.models.dto.ReportDTO;
import com.laura.api.shopping.shopping_api.models.dto.ShopDTO;
import com.laura.api.shopping.shopping_api.repositories.ShopRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ShopService {

    private final ShopRepository shopRepository;

    public ShopDTO save(ShopDTO shopDTO) {
        shopDTO.setDate(LocalDateTime.now());
        shopDTO.setTotal(shopDTO.getItems().stream()
                .mapToDouble(ItemDTO::getPrice)
                .sum());

        Shop shop = toEntity(shopDTO);
        Shop saved = shopRepository.save(shop);
        return toDTO(saved);
    }

    public List<ShopDTO> getAll() {
        return shopRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ShopDTO findById(String id) {
        Shop shop = shopRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Shop not found"));
        return toDTO(shop);
    }

    public List<ShopDTO> findByUserIdentifier(String userIdentifier) {
        return shopRepository.findByUserIdentifier(userIdentifier).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<ShopDTO> findByDate(LocalDateTime startDate, LocalDateTime endDate) {
        return shopRepository.findByDateBetween(startDate, endDate).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<ShopDTO> findByProductIdentifier(String productIdentifier) {
        return shopRepository.findByProductIdentifier(productIdentifier).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<ShopDTO> search(LocalDateTime startDate, LocalDateTime endDate, Double minValue) {
        List<Shop> shops = shopRepository.findAll();

        return shops.stream()
                .filter(shop -> {
                    boolean matches = true;
                    if (startDate != null) {
                        matches = matches && !shop.getDate().isBefore(startDate);
                    }
                    if (endDate != null) {
                        matches = matches && !shop.getDate().isAfter(endDate);
                    }
                    if (minValue != null) {
                        matches = matches && shop.getTotal() >= minValue;
                    }
                    return matches;
                })
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ReportDTO getReportByDate(LocalDateTime startDate, LocalDateTime endDate) {
        List<Shop> shops = shopRepository.findByDateBetween(startDate, endDate);
        Integer count = shops.size();
        Double total = shops.stream()
                .mapToDouble(Shop::getTotal)
                .sum();
        return new ReportDTO(count, total);
    }

    private ShopDTO toDTO(Shop shop) {
        if (shop == null)
            return null;

        List<ItemDTO> itemDTOs = shop.getItems().stream()
                .map(item -> {
                    ItemDTO itemDTO = new ItemDTO();
                    itemDTO.setProductIdentifier(item.getProductIdentifier());
                    itemDTO.setPrice(item.getPrice());
                    return itemDTO;
                })
                .collect(Collectors.toList());

        return new ShopDTO(
                shop.getId(),
                shop.getUserIdentifier(),
                shop.getDate(),
                itemDTOs,
                shop.getTotal());
    }

    private Shop toEntity(ShopDTO dto) {
        if (dto == null)
            return null;

        List<Item> items = dto.getItems().stream()
                .map(itemDTO -> {
                    Item item = new Item();
                    item.setProductIdentifier(itemDTO.getProductIdentifier());
                    item.setPrice(itemDTO.getPrice());
                    return item;
                })
                .collect(Collectors.toList());

        return new Shop(
                dto.getId(),
                dto.getUserIdentifier(),
                dto.getDate(),
                items,
                dto.getTotal());
    }
}
