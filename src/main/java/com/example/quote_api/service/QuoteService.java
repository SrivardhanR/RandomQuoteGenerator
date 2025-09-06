package com.example.quote_api.service;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuoteService {
    private final List<String> quotes = List.of("Be yourself; everyone else is already taken. ― Oscar Wilde",
            "So many books, so little time. ― Frank Zappa",
            "Two things are infinite: the universe and human stupidity; and I'm not sure about the universe. ― Albert Einstein",
            "A room without books is like a body without a soul. ― Marcus Tullius Cicero",
            "Be who you are and say what you feel, because those who mind don't matter, and those who matter don't mind. ― Bernard M. Baruch",
            "Live as if you were to die tomorrow. Learn as if you were to live forever. ― Mahatma Gandhi",
            "We accept the love we think we deserve. ― Stephen Chbosky, The Perks of Being a Wallflower",
            "Without music, life would be a mistake. ― Friedrich Nietzsche, Twilight of the Idols",
            "I am so clever that sometimes I don't understand a single word of what I am saying. ― Oscar Wilde, The Happy Prince and Other Stories",
            "It is better to be hated for what you are than to be loved for what you are not. ― Andre Gide, Autumn Leaves",
            "Always forgive your enemies; nothing annoys them so much. ― Oscar Wilde",
            "A friend is someone who knows all about you and still loves you. ― Elbert Hubbard",
            "To live is the rarest thing in the world. Most people exist, that is all. ― Oscar Wilde");

    public String getRandomQuote(){
        int index = (int)(Math.random() * quotes.size());
        return quotes.get(index);
    }
}
