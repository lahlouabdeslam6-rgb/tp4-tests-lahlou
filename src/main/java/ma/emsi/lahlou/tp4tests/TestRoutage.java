package ma.emsi.lahlou.tp4tests;

import dev.langchain4j.rag.DefaultRetrievalAugmentor;
import dev.langchain4j.rag.query.router.LanguageModelQueryRouter;

public class TestRoutage {
    public static void main(String[] args) {
        var modele = Gemini.modele();
        var sources = new RagDocuments().sources();
        var augmentation = DefaultRetrievalAugmentor.builder()
                .queryRouter(new LanguageModelQueryRouter(modele, sources))
                .build();

        Essai.interroger(Essai.assistant(modele).retrievalAugmentor(augmentation).build(), args,
                "Quels soirs les visites publiques de l’observatoire Safran sont-elles organisées ?",
                "À quel moment du RAG construit-on les embeddings des documents ?");
    }
}
