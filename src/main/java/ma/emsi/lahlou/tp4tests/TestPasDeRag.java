package ma.emsi.lahlou.tp4tests;

import dev.langchain4j.model.input.PromptTemplate;
import dev.langchain4j.rag.DefaultRetrievalAugmentor;
import dev.langchain4j.rag.query.router.QueryRouter;

import java.util.List;
import java.util.Locale;
import java.util.Map;

public class TestPasDeRag {
    public static void main(String[] args) {
        var modele = Gemini.modele();
        var recuperateur = new RagDocuments().indexer("rag.pdf");
        var decision = PromptTemplate.from("""
                Le document traite du fine-tuning, du RAG et des embeddings.
                Est-il utile pour répondre à cette question ? Réponds par oui, non ou peut-être.
                Question : {{question}}
                """);
        QueryRouter routeur = requete -> {
            String prompt = decision.apply(Map.of("question", requete.text())).text();
            String choix = modele.chat(prompt).strip().toLowerCase(Locale.ROOT);
            return choix.startsWith("non") ? List.of() : List.of(recuperateur);
        };
        var augmentation = DefaultRetrievalAugmentor.builder().queryRouter(routeur).build();
        Essai.interroger(Essai.assistant(modele).retrievalAugmentor(augmentation).build(), args,
                "Bonjour !", "En quoi le chevauchement des segments aide-t-il le RAG ?");
    }
}
