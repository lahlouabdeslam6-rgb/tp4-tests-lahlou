package ma.emsi.lahlou.tp4tests;

import dev.langchain4j.rag.DefaultRetrievalAugmentor;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.WebSearchContentRetriever;
import dev.langchain4j.rag.query.router.DefaultQueryRouter;
import dev.langchain4j.rag.query.router.LanguageModelQueryRouter;
import dev.langchain4j.rag.query.router.QueryRouter;
import dev.langchain4j.web.search.tavily.TavilyWebSearchEngine;

import java.util.Arrays;
import java.util.LinkedHashMap;

public class TestAvecWeb {
    public static void main(String[] args) {
        String cle = System.getenv("TAVILY_API_KEY");
        if (cle == null || cle.isBlank()) {
            throw new IllegalStateException("La variable TAVILY_API_KEY est absente.");
        }
        var modele = Gemini.modele();
        var pdf = new RagDocuments().indexer("rag.pdf");
        var web = WebSearchContentRetriever.builder()
                .webSearchEngine(TavilyWebSearchEngine.builder().apiKey(cle).build())
                .maxResults(2)
                .build();

        boolean deuxSources = args.length > 0 && args[0].equals("--deux-sources");
        QueryRouter routeur;
        if (deuxSources) {
            // Version initiale : interroger le PDF et le Web pour chaque question.
            routeur = new DefaultQueryRouter(pdf, web);
            args = Arrays.copyOfRange(args, 1, args.length);
        } else {
            var choix = new LinkedHashMap<ContentRetriever, String>();
            choix.put(pdf, "Support du cours sur les techniques de RAG, le fine-tuning et les embeddings.");
            choix.put(web, "Informations publiques hors du support de cours et événements récents.");
            routeur = new LanguageModelQueryRouter(modele, choix);
        }

        var augmentation = DefaultRetrievalAugmentor.builder().queryRouter(routeur).build();
        Essai.interroger(Essai.assistant(modele).retrievalAugmentor(augmentation).build(), args,
                "Quel est le dernier prix Goncourt annoncé, et pour quel roman ?");
    }
}
