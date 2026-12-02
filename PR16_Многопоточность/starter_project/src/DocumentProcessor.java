public class DocumentProcessor {
    public boolean process(Document doc) throws Exception {
        // Имитация длительной работы
        Thread.sleep(100); 
        if (doc.isCorrupted()) {
            throw new Exception("Документ поврежден");
        }
        return true;
    }
}