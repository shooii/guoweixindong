package com.google.gson;

import com.google.gson.internal.NumberLimits;
import com.google.gson.stream.JsonReader;
import java.io.IOException;
import java.math.BigDecimal;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final enum ToNumberPolicy$4 extends ToNumberPolicy {
    public ToNumberPolicy$4(String str, int i) {
        super(str, i, null);
    }

    @Override // com.google.gson.ToNumberStrategy
    public BigDecimal readNumber(JsonReader jsonReader) throws IOException {
        String strNextString = jsonReader.nextString();
        try {
            return NumberLimits.parseBigDecimal(strNextString);
        } catch (NumberFormatException e) {
            throw new JsonParseException("Cannot parse " + strNextString + "; at path " + jsonReader.getPreviousPath(), e);
        }
    }

    @Override // com.google.gson.ToNumberStrategy
    public /* bridge */ /* synthetic */ Number readNumber(JsonReader jsonReader) throws IOException {
        return readNumber(jsonReader);
    }
}
