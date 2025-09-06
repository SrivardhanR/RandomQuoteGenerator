package com.example.quote_api.controller;

import com.example.quote_api.dto.QuoteDTO;
import com.example.quote_api.service.QuoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class QuoteController {

    @Autowired
    private QuoteService quoteService;

    @GetMapping("/quote")
    public ResponseEntity<QuoteDTO> getQuote(){
        String quote = quoteService.getRandomQuote();
        return ResponseEntity.ok(new QuoteDTO(quote));
    }
}
