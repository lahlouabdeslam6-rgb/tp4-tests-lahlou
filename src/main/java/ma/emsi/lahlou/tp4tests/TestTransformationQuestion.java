package ma.emsi.lahlou.tp4tests;

import dev.langchain4j.rag.DefaultRetrievalAugmentor;
import dev.langchain4j.rag.query.router.DefaultQueryRouter;
import dev.langchain4j.rag.query.transformer.CompressingQueryTransformer;

public class TestTransformationQuestion {
    public static void main(String[] args) {
        var modele = Gemini.modele();
        var recuperateur = new RagDocuments().indexer("rag.pdf");
        String[] questions = args.length > 0 ? args : new String[] {
                "Comment le chevauchement entre segments est-il appliqué lors du découpage d’un document pour le RAG ?",
                "Quel problème cherche-t-il à éviter ?"
        };

        System.out.println("=== Sans transformation ===");
        Essai.interroger(Essai.assistant(modele).contentRetriever(recuperateur).build(), questions);

        System.out.println("\n=== Avec transformation ===");
        var augmentation = DefaultRetrievalAugmentor.builder()
                .queryRouter(new DefaultQueryRouter(recuperateur))
                .queryTransformer(new CompressingQueryTransformer(modele))
                .build();
        Essai.interroger(Essai.assistant(modele).retrievalAugmentor(augmentation).build(), questions);
    }
}
