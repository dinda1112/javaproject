/**
 * Contract for anything that holds a sequence of content pages that can be
 * browsed one at a time (e.g. the Learning module's lesson pages).
 * This is a plain Java interface - it has nothing to do with the GUI.
 */
public interface Browsable {

    // how many pages are available
    int getPageCount();

    // short heading for the page at this index
    String getPageTitle(int index);

    // the explanation/body text for the page at this index
    String getPageContent(int index);

    // an optional short code example shown under the content (empty string if none)
    String getPageExample(int index);

    // whether this page has an associated image to display
    boolean hasImage(int index);

    // file path/name of the image for this page (empty string if hasImage is false)
    String getImagePath(int index);
}