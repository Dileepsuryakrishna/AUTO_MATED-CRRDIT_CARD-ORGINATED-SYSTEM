package com.example.demo.controller;

import com.example.demo.dto.ActivateCardRequest;
import com.example.demo.dto.ErrorResponse;
import com.example.demo.dto.MessageResponse;
import com.example.demo.service.CardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cards")
@RequiredArgsConstructor
@Tag(name = "Cards")
public class CardController {

    private final CardService cardService;

    @PostMapping("/{cardId}/activate")
    @Operation(summary = "Activate a virtual card by setting a 4-digit PIN")
    @ApiResponse(responseCode = "200", description = "Card activated",
            content = @Content(schema = @Schema(implementation = MessageResponse.class)))
    @ApiResponse(responseCode = "400", description = "Invalid PIN or card id",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Card not found",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "409", description = "Card already active",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    public ResponseEntity<MessageResponse> activate(@PathVariable Long cardId,
                                                    @Valid @RequestBody ActivateCardRequest request) {
        return ResponseEntity.ok(cardService.activate(cardId, request.pin()));
    }
}