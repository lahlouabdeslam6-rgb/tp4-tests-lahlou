package ma.emsi.lahlou.tp4tests;

import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.service.AiServices;

import java.util.Arrays;

final class Essai {
    private Essai() {
    }

    static AiServices<Assistant> assistant(ChatModel modele) {
        return AiServices.builder(Assistant.class)
                .chatModel(modele)
                .chatMemory(MessageWindowChatMemory.withMaxMessages(10));
    }

    static void interroger(Assistant assistant, String[] args, String... exemples) {
        if (args.length > 0 && args[0].equals("--interactif")) {
            var clavier = new java.util.Scanner(System.in);
            System.out.println("Saisissez une question par ligne. Une ligne vide termine l’essai.");
            while (clavier.hasNextLine()) {
                String question = clavier.nextLine().strip();
                if (question.isEmpty()) {
                    break;
                }
                poser(assistant, question);
            }
            return;
        }

        Arrays.stream(args.length == 0 ? exemples : args)
                .forEach(question -> poser(assistant, question));
    }

    private static void poser(Assistant assistant, String question) {
        System.out.println("\nQuestion : " + question);
        System.out.println("Réponse : " + assistant.chat(question));
    }
}
