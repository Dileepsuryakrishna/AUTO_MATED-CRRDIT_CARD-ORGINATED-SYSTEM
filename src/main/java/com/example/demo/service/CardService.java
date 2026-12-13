package com.example.demo.service;

import com.example.demo.dto.MessageResponse;
import com.example.demo.entity.VirtualCard;
import com.example.demo.exception.CardAlreadyActiveException;
import com.example.demo.exception.CardNotFoundException;
import com.example.demo.repository.VirtualCardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CardService {

    private final VirtualCardRepository virtualCardRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public MessageResponse activate(Long cardId, String pin) {
        VirtualCard card = virtualCardRepository.findById(cardId)
                .orElseThrow(() -> new CardNotFoundException("Card not found with id " + cardId));

        if (card.isActive()) {
            throw new CardAlreadyActiveException("Card is already activated");
        }

        card.setPinHash(passwordEncoder.encode(pin));
        card.setActive(true);
        virtualCardRepository.save(card);
        return new MessageResponse("Card activated successfully");
    }
}