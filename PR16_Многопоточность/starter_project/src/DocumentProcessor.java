public class DocumentProcessor {
    public boolean process(Document doc) throws Exception {
        Thread.sleep(100); // имитация длительной работы
        if (doc.isCorrupted()) {
            throw new Exception("Документ повреждён: " + doc.getId());
        }
        return true;
    }
}