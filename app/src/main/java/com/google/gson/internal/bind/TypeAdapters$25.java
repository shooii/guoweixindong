package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import defpackage.v45;
import java.io.IOException;
import java.util.Currency;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TypeAdapters$25 extends TypeAdapter<Currency> {
    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public Currency read2(JsonReader jsonReader) throws IOException {
        String strNextString = jsonReader.nextString();
        try {
            return Currency.getInstance(strNextString);
        } catch (IllegalArgumentException e) {
            v45.a(strNextString, "' as Currency; at path ", jsonReader.getPreviousPath(), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(JsonWriter jsonWriter, Currency currency) throws IOException {
        jsonWriter.value(currency.getCurrencyCode());
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(JsonWriter jsonWriter, Currency currency) throws IOException {
        write2(jsonWriter, currency);
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ Currency read(JsonReader jsonReader) throws IOException {
        return read2(jsonReader);
    }
}
