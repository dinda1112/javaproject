/**
 * Interface for the lesson pages. LearningModule implements this.
 *
 * Creator: Pauland Ipa Philip (97768)
 * Tester:  Dinda Shalfa (98731), Charleston Campbell (97313)
 */
public interface Browsable {

    int getPageCount();

    String getPageTitle(int index);

    String getPageContent(int index);

    // code example, "" if none
    String getPageExample(int index);

    boolean hasImage(int index);

    // image file, "" if none
    String getImagePath(int index);
}