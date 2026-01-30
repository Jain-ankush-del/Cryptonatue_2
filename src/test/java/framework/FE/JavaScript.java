package framework.FE;

import org.apache.commons.io.IOUtils;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public enum JavaScript {
    IS_ELEMENT_IN_VIEWPORT("isInViewport.js");

    private final String filename;

    JavaScript(String filename) {
        this.filename = filename;
    }

    public String getScript() {
        URL scriptFile = getClass().getResource("/js/" + filename);
        try {
            InputStream stream = scriptFile.openStream();
            return IOUtils.toString(stream, StandardCharsets.UTF_8.name());
        } catch (IOException e) {
        }
        return "";
    }

}
