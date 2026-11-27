package com.ejemplo.chatia.infrastructure.config;

import com.ejemplo.chatia.application.service.ChatService;
import com.ejemplo.chatia.domain.port.in.ChatUseCase;
import com.ejemplo.chatia.domain.port.out.ConsultaRepositoryPort;
import com.ejemplo.chatia.domain.port.out.IaPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/*
 * Reto 2: ¿Qué se necesitaría cambiar para usar Ollama (modelo local gratuito) en lugar de OpenAI?
 *
 * 1. Dependencia en pom.xml:
 *    Reemplazar org.springframework.ai:spring-ai-starter-model-openai por
 *    org.springframework.ai:spring-ai-starter-model-ollama (manteniendo el mismo spring-ai-bom).
 *
 * 2. Propiedades en application.properties (o application-ollama.properties):
 *    Reemplazar spring.ai.openai.* por:
 *      spring.ai.ollama.base-url=http://localhost:11434
 *      spring.ai.ollama.chat.model=llama3.2
 *      spring.ai.ollama.chat.temperature=0.3
 *
 * 3. Clases a crear o ajustar en infraestructura:
 *    Crear OllamaAdapter en infrastructure.adapter.out.ai implementando IaPort con ChatClient.Builder
 *    y anotarlo con @Component y el perfil correspondiente (por ejemplo, @Profile("ollama")).
 *
 * 4. Impacto en domain y application:
 *    Ninguna clase de domain ni de application cambia, porque el negocio solo depende de IaPort (R1 y R2).
 */
@Configuration
public class BeanConfig {

    @Bean
    public ChatUseCase chatUseCase(IaPort iaPort, ConsultaRepositoryPort repo) {
        return new ChatService(iaPort, repo);
    }
}
