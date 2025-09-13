package com.sourabh.consumer.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.sourabh.consumer.entity.ConsumerEntity;
import com.sourabh.entity.Contacts;

@Service
public class ConsumerServiceImpl implements ConsumerService {

    private final WebClient webClient = WebClient.create("http://localhost:8080");

    @Override
    public String saveContactDetails(ConsumerEntity contact) {
        // Producer returns plain "success"
        return webClient.post()
                .uri("/contact")
                .bodyValue(contact)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }

    @Override
    public List<ConsumerEntity> getAllContacts() {
        Contacts[] contacts = webClient.get()
                .uri("/contacts")
                .retrieve()
                .bodyToMono(Contacts[].class)
                .block();

        List<ConsumerEntity> result = new ArrayList<>();
        if (contacts != null) {
            for (Contacts c : contacts) {
                ConsumerEntity ce = new ConsumerEntity();
                ce.setId(c.getId());
                ce.setName(c.getName());
                ce.setPhno(c.getPhno());
                ce.setEmail(c.getEmail());
                result.add(ce);
            }
        }
        return result;
    }

    @Override
    public ConsumerEntity getById(Integer id) {
        Contacts c = webClient.get()
                .uri("/contact/{id}", id)
                .retrieve()
                .bodyToMono(Contacts.class)
                .block();
        if (c == null) return null;

        ConsumerEntity ce = new ConsumerEntity();
        ce.setId(c.getId());
        ce.setName(c.getName());
        ce.setPhno(c.getPhno());
        ce.setEmail(c.getEmail());
        return ce;
    }

    @Override
    public String deleteById(Integer id) {
        return webClient.delete()
                .uri("/contact/{id}", id)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
