import org.w3c.dom.ls.LSOutput;

void main() {
    String text = "Java — высокоуровневый объектно-ориентированный язык программирования";
    System.out.println(text);

    text = text.toLowerCase();
    text = text.replaceAll("\\pP", " ");
    System.out.println(text);

    String[] words = text.split("\\s");

    Map<String, Integer> wordCount = new HashMap<>();
    Set<String> sortedWords = new TreeSet<>();

    for (String word : words) {
        if (wordCount.containsKey(word)) {
            wordCount.put(word, wordCount.get(word) + 1);
        } else {
            wordCount.put(word, 1);
        }
        sortedWords.add(word);
    }
    System.out.println(wordCount);
    System.out.println(sortedWords);
}









