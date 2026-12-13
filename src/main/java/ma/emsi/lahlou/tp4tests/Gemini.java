package ma.emsi.lahlou.tp4tests;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.listener.ChatModelListener;
import dev.langchain4j.model.chat.listener.ChatModelRequestContext;
import dev.langchain4j.model.chat.listener.ChatModelResponseContext;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;

import java.time.Duration;
import java.util.List;

final class Gemini {
    private Gemini() {
    }

    static ChatModel modele() {
        String cle = System.getenv("GEMINI_KEY");
        if (cle == null || cle.isBlank()) {
            throw new IllegalStateException("La variable GEMINI_KEY est absente.");
        }
        return GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.0)
                .timeout(Duration.ofSeconds(60))
                .maxRetries(0)
                .listeners(List.of(new ChatModelListener() {
                    @Override
                    public void onRequest(ChatModelRequestContext contexte) {
                        contexte.chatRequest().messages().reversed().stream()
                                .filter(UserMessage.class::isInstance)
                                .map(UserMessage.class::cast)
                                .findFirst()
                                .ifPresent(message -> System.out.println("[Requête Gemini]\n" + message.singleText()));
                    }

                    @Override
                    public void onResponse(ChatModelResponseContext contexte) {
                        System.out.println("[Réponse Gemini]\n" + contexte.chatResponse().aiMessage().text());
                    }
                }))
                .build();
    }
}
