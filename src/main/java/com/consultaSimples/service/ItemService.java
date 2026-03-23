package com.consultaSimples.service;

import com.consultaSimples.dto.ApiResponse;
import com.consultaSimples.dto.ItemDTO;
import com.consultaSimples.entity.Item;
import com.consultaSimples.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ItemService {

    private final ItemRepository repository;
    private final RestTemplate restTemplate = new RestTemplate();

    public ItemService(ItemRepository repository) {
        this.repository = repository;
    }

    public void buscarESalvar() {

        String poeUrl = "";

        ApiResponse response = restTemplate.getForObject(poeUrl, ApiResponse.class);

        for (ItemDTO dto : response.getCore().items) {
            Item item = new Item();
            item.setId(dto.getId());
            item.setName(dto.getName());
            item.setValue(dto.getValue());

            repository.save(item);
        }
    }

}
