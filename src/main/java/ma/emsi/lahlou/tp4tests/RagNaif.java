package ma.emsi.lahlou.tp4tests;

public class RagNaif {
    public static void main(String[] args) {
        var recuperateur = new RagDocuments().indexer("rag.pdf");
        var assistant = Essai.assistant(Gemini.modele())
                .contentRetriever(recuperateur)
                .build();

        Essai.interroger(assistant, args,
                "Pourquoi le découpage des documents peut-il changer la qualité d’une réponse RAG ?");
    }
}
