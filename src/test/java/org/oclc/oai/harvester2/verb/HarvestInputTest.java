package org.oclc.oai.harvester2.verb;

import java.io.StringReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.junit.jupiter.api.Test;
import org.lareferencia.core.util.InvalidXMLCharFilterReader;
import static org.junit.jupiter.api.Assertions.assertEquals;

class HarvestInputTest {
    @Test
    void splitPairsSurviveFilteringAndLoneSurrogatesAreDiscarded() throws Exception {
        String input = "A" + (char) 0xd800 + "🧬" + (char) 1 + "𠮷" + (char) 0xdc00 + "B" + (char) 0xd800;
        try (var reader = new InvalidXMLCharFilterReader(new StringReader(input))) {
            var output = new StringBuilder();
            char[] one = new char[1];
            assertEquals(0, reader.read(one, 0, 0));
            while (reader.read(one, 0, 1) != -1) output.append(one);
            assertEquals("A🧬𠮷B", output.toString());
        }
    }

    @Test
    void retryAfterSecondsAndDatesUseTheSameUnits() throws Exception {
        long now = 1767225600000L;
        assertEquals(60000, HarvesterVerb.retryDelayMillis(response("60"), now));
        assertEquals(3000000000000L, HarvesterVerb.retryDelayMillis(response("3000000000"), now));
        assertEquals(0, HarvesterVerb.retryDelayMillis(response("0"), now));
        assertEquals(0, HarvesterVerb.retryDelayMillis(response("Wed, 31 Dec 2025 23:59:59 GMT"), now));
        assertEquals(60000, HarvesterVerb.retryDelayMillis(response("Thu, 01 Jan 2026 00:01:00 GMT"), now));
        assertEquals(-1, HarvesterVerb.retryDelayMillis(response("invalid"), now));
    }

    private HttpURLConnection response(String value) throws Exception {
        return new HttpURLConnection(new URL("http://localhost/")) {
            public String getHeaderField(String name) { return value; }
            public void disconnect() {}
            public boolean usingProxy() { return false; }
            public void connect() {}
        };
    }
}
