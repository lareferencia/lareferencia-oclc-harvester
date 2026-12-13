
/*
 *
 *  Copyright 2006 OCLC, Online Computer Library Center
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *  http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 *
 *  Thi file was modified to be part of LA Referencia software platform LRHarvester v4.x and
 *  is redistributed respecting the original licence.
 *
 *  For any further information please contact
 *  Lautaro Matas <lmatas@gmail.com>
 *
 */
package org.lareferencia.core.util;

import java.io.BufferedReader;
import java.io.FilterReader;
import java.io.IOException;
import java.io.Reader;
import java.util.Objects;

/** Removes forbidden XML 1.0 characters while preserving supplementary Unicode characters. */
public class InvalidXMLCharFilterReader extends FilterReader {
    private int lookahead = -1;
    private int markedLookahead, markedLowSurrogate;
    private int pendingLowSurrogate = -1;

    public InvalidXMLCharFilterReader(Reader input) {
        super(new BufferedReader(input));
    }

    @Override
    public int read() throws IOException {
        if (pendingLowSurrogate != -1) {
            int low = pendingLowSurrogate;
            pendingLowSurrogate = -1;
            return low;
        }
        while (true) {
            int c = lookahead == -1 ? in.read() : lookahead;
            lookahead = -1;
            if (c == -1) return -1;
            if (Character.isHighSurrogate((char) c)) {
                int next = in.read();
                if (next != -1 && Character.isLowSurrogate((char) next)) {
                    pendingLowSurrogate = next;
                    return c;
                }
                lookahead = next;
            } else if (c == '\t' || c == '\n' || c == '\r' || (c >= 0x20 && c <= 0xd7ff)
                    || (c >= 0xe000 && c <= 0xfffd)) {
                return c;
            }
        }
    }

    @Override
    public int read(char[] buffer, int offset, int length) throws IOException {
        Objects.checkFromIndexSize(offset, length, buffer.length);
        for (int i = 0; i < length; i++) {
            int c = read();
            if (c == -1) return i == 0 ? -1 : i;
            buffer[offset + i] = (char) c;
        }
        return length;
    }

    @Override
    public boolean ready() throws IOException {
        return pendingLowSurrogate != -1 || lookahead != -1 || super.ready();
    }

    @Override
    public void mark(int limit) throws IOException {
        super.mark(limit);
        markedLookahead = lookahead;
        markedLowSurrogate = pendingLowSurrogate;
    }

    @Override
    public void reset() throws IOException {
        super.reset();
        lookahead = markedLookahead;
        pendingLowSurrogate = markedLowSurrogate;
    }

    @Override
    public long skip(long count) throws IOException {
        if (count < 0) throw new IllegalArgumentException("Negative skip");
        long skipped = 0;
        while (skipped < count && read() != -1) skipped++;
        return skipped;
    }
}
