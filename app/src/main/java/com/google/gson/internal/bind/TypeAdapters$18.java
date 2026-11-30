package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TypeAdapters$18 extends TypeAdapter<LazilyParsedNumber> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public LazilyParsedNumber read(JsonReader jsonReader) throws IOException {
        if (jsonReader.peek() != JsonToken.NULL) {
            return new LazilyParsedNumber(jsonReader.nextString());
        }
        jsonReader.nextNull();
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(JsonWriter jsonWriter, LazilyParsedNumber lazilyParsedNumber) throws IOException {
        write2(jsonWriter, lazilyParsedNumber);
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(JsonWriter jsonWriter, LazilyParsedNumber lazilyParsedNumber) throws IOException {
        jsonWriter.value(lazilyParsedNumber);
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ LazilyParsedNumber read(JsonReader jsonReader) throws IOException {
        return read(jsonReader);
    }
}
