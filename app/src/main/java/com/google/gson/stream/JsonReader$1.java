package com.google.gson.stream;

import com.google.gson.internal.JsonReaderInternalAccess;
import com.google.gson.internal.bind.JsonTreeReader;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class JsonReader$1 extends JsonReaderInternalAccess {
    @Override // com.google.gson.internal.JsonReaderInternalAccess
    public void promoteNameToValue(JsonReader jsonReader) throws IOException {
        if (jsonReader instanceof JsonTreeReader) {
            ((JsonTreeReader) jsonReader).promoteNameToValue();
            return;
        }
        int iDoPeek = jsonReader.peeked;
        if (iDoPeek == 0) {
            iDoPeek = jsonReader.doPeek();
        }
        if (iDoPeek == 13) {
            jsonReader.peeked = 9;
        } else if (iDoPeek == 12) {
            jsonReader.peeked = 8;
        } else {
            if (iDoPeek != 14) {
                throw JsonReader.access$000(jsonReader, "a name");
            }
            jsonReader.peeked = 10;
        }
    }
}
