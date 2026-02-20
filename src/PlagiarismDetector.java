import java.util.*;

class PlagiarismDetector {

    private Map<String, Set<String>> ngramIndex = new HashMap<>();

    public void indexDocument(String docId, String text) {

        String[] words = text.split(" ");

        for (int i = 0; i < words.length - 2; i++) {
            String ngram = words[i] + " " +
                    words[i + 1] + " " +
                    words[i + 2];

            ngramIndex
                    .computeIfAbsent(ngram, k -> new HashSet<>())
                    .add(docId);
        }
    }

    public int checkSimilarity(String docId, String text) {

        String[] words = text.split(" ");
        int matches = 0;

        for (int i = 0; i < words.length - 2; i++) {

            String ngram = words[i] + " " +
                    words[i + 1] + " " +
                    words[i + 2];

            if (ngramIndex.containsKey(ngram))
                matches++;
        }

        return matches;
    }

    public static void main(String[] args) {

        PlagiarismDetector detector = new PlagiarismDetector();

        String doc1 = "java is powerful and java is widely used";
        String doc2 = "java is powerful and python is popular";

        detector.indexDocument("DOC1", doc1);

        int similarity = detector.checkSimilarity("DOC2", doc2);

        System.out.println("Matching 3-word sequences: " + similarity);
    }
}