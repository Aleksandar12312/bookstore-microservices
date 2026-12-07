package com.projekat.inventory_service.service;

import com.projekat.inventory_service.exception.PublisherNotFoundException;
import com.projekat.inventory_service.model.Publisher;
import com.projekat.inventory_service.repository.PublisherRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PublisherService {

    private final PublisherRepository publisherRepository;

    public Publisher createPublisher(Publisher publisher) {
        return publisherRepository.save(publisher);
    }

    public List<Publisher> getAllPublishers() {
        return publisherRepository.findAll();
    }

    public Publisher getPublisherById(Integer id) {
        return publisherRepository.findById(id)
                .orElseThrow(() -> new PublisherNotFoundException("Publisher not found with id: " + id));
    }

    public Publisher updatePublisher(Integer id, Publisher publisher) {
        Publisher existing = getPublisherById(id);
        existing.setPublisherName(publisher.getPublisherName());
        return publisherRepository.save(existing);
    }


    public void deletePublisher(Integer id) {
        Publisher publisher = getPublisherById(id);
        publisherRepository.delete(publisher);
    }
}
