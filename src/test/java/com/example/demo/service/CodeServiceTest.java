package com.example.demo.service;

import com.example.demo.entity.VirtualCard;
import com.example.demo.exception.CardAlreadyActiveException;
import com.example.demo.exception.CardNotFoundException;
import com.example.demo.repository.VirtualCardRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CardServiceTest {

    @Mock
    private VirtualCardRepository virtualCardRepository;

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private CardService cardService;

    @BeforeEach
    void setUp() {
        cardService = new CardService(virtualCardRepository, passwordEncoder);
    }

    @Test
    void storesHashedPinAndActivates() {
        VirtualCard card = new VirtualCard();
        when(virtualCardRepository.findById(1L)).thenReturn(Optional.of(card));

        cardService.activate(1L, "1234");

        assertTrue(card.isActive());
        assertNotEquals("1234", card.getPinHash());
        assertTrue(passwordEncoder.matches("1234", card.getPinHash()));
    }

    @Test
    void throwsWhenCardMissing() {
        when(virtualCardRepository.findById(9L)).thenReturn(Optional.empty());

        assertThrows(CardNotFoundException.class, () -> cardService.activate(9L, "1234"));
    }

    @Test
    void throwsWhenAlreadyActive() {
        VirtualCard card = new VirtualCard();
        card.setActive(true);
        when(virtualCardRepository.findById(1L)).thenReturn(Optional.of(card));

        assertThrows(CardAlreadyActiveException.class, () -> cardService.activate(1L, "1234"));
        verify(virtualCardRepository, never()).save(card);
    }
}