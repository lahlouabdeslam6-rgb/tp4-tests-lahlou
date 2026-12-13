package ma.emsi.lahlou.tp4tests;

import dev.langchain4j.data.document.loader.ClassPathDocumentLoader;
import dev.langchain4j.data.document.parser.apache.tika.ApacheTikaDocumentParser;
import dev.langchain4j.data.document.splitter.DocumentSplitters;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.embedding.onnx.bgesmallenv15q.BgeSmallEnV15QuantizedEmbeddingModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;

import java.util.LinkedHashMap;
import java.util.Map;

final class RagDocuments {
    private final EmbeddingModel modele = new BgeSmallEnV15QuantizedEmbeddingModel();

    ContentRetriever indexer(String fichier) {
        var document = ClassPathDocumentLoader.loadDocument(fichier, new ApacheTikaDocumentParser(),
                RagDocuments.class.getClassLoader());
        var segments = DocumentSplitters.recursive(600, 60).split(document);
        var embeddings = modele.embedAll(segments).content();
        var magasin = new InMemoryEmbeddingStore<TextSegment>();
        magasin.addAll(embeddings, segments);

        return EmbeddingStoreContentRetriever.builder()
                .embeddingModel(modele)
                .embeddingStore(magasin)
                .maxResults(2)
                .minScore(0.5)
                .build();
    }

    Map<ContentRetriever, String> sources() {
        var sources = new LinkedHashMap<ContentRetriever, String>();
        sources.put(indexer("rag.pdf"),
                "Support de cours sur le fine-tuning, le RAG, les embeddings et la recherche de segments.");
        sources.put(indexer("observatoire-safran.pdf"),
                "Guide de l’observatoire Safran (Observatory Saffron) : horaires, accès, télescope et consignes.");
        return sources;
    }
}
