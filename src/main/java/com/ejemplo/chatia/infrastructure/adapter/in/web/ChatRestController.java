package com.ejemplo.chatia.infrastructure.adapter.in.web;

import com.ejemplo.chatia.domain.model.Consulta;
import com.ejemplo.chatia.domain.port.in.ChatUseCase;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/chat")
public class ChatRestController {

    private final ChatUseCase chatUseCase;

    public ChatRestController(ChatUseCase chatUseCase) {
        this.chatUseCase = chatUseCase;
    }

    @PostMapping
    public Consulta chat(@RequestBody Map<String, String> body) {
        return chatUseCase.conversar(body.get("mensaje"));
    }

    @GetMapping("/historial")
    public List<Consulta> historial() {
        return chatUseCase.historial();
    }

    @GetMapping("/chiste")
    public Map<String, String> chiste(@RequestParam String tema) {
        return Map.of("tema", tema, "chiste", chatUseCase.chiste(tema));
    }

    @GetMapping("/resumen")
    public Map<String, String> resumen() {
        return Map.of("resumen", chatUseCase.resumen());
    }
}
