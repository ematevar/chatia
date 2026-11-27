package com.ejemplo.chatia.infrastructure.adapter.out.ai;

import com.ejemplo.chatia.domain.port.out.IaPort;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

/**
 * Adaptador de salida para modelos compatibles con el API de OpenAI.
 * Funciona con OpenAI (ChatGPT) por defecto y con Google Gemini al activar el perfil "gemini".
 */
@Component
@Profile("!demo")
public class OpenAiAdapter implements IaPort {

    private final ChatClient chatClient;

    public OpenAiAdapter(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @Override
    public String preguntar(String mensaje) {
        return chatClient.prompt()
                .user(mensaje)
                .call()
                .content();
    }

    @Override
    public String resumir(String texto) {
        return chatClient.prompt()
                .system("Eres un asistente que resume conversaciones en 3 líneas")
                .user(texto)
                .call()
                .content();
    }
}
