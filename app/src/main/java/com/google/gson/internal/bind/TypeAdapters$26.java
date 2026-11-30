package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TypeAdapters$26 extends TypeAdapter<Calendar> {
    private static final String DAY_OF_MONTH = "dayOfMonth";
    private static final String HOUR_OF_DAY = "hourOfDay";
    private static final String MINUTE = "minute";
    private static final String MONTH = "month";
    private static final String SECOND = "second";
    private static final String YEAR = "year";

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public Calendar read2(JsonReader jsonReader) throws IOException {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        jsonReader.beginObject();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (jsonReader.peek() != JsonToken.END_OBJECT) {
            String strNextName = jsonReader.nextName();
            int iNextInt = jsonReader.nextInt();
            strNextName.getClass();
            switch (strNextName) {
                case "dayOfMonth":
                    i3 = iNextInt;
                    break;
                case "minute":
                    i5 = iNextInt;
                    break;
                case "second":
                    i6 = iNextInt;
                    break;
                case "year":
                    i = iNextInt;
                    break;
                case "month":
                    i2 = iNextInt;
                    break;
                case "hourOfDay":
                    i4 = iNextInt;
                    break;
            }
        }
        jsonReader.endObject();
        return new GregorianCalendar(i, i2, i3, i4, i5, i6);
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(JsonWriter jsonWriter, Calendar calendar) throws IOException {
        if (calendar == null) {
            jsonWriter.nullValue();
            return;
        }
        jsonWriter.beginObject();
        jsonWriter.name(YEAR);
        jsonWriter.value(calendar.get(1));
        jsonWriter.name(MONTH);
        jsonWriter.value(calendar.get(2));
        jsonWriter.name(DAY_OF_MONTH);
        jsonWriter.value(calendar.get(5));
        jsonWriter.name(HOUR_OF_DAY);
        jsonWriter.value(calendar.get(11));
        jsonWriter.name(MINUTE);
        jsonWriter.value(calendar.get(12));
        jsonWriter.name(SECOND);
        jsonWriter.value(calendar.get(13));
        jsonWriter.endObject();
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(JsonWriter jsonWriter, Calendar calendar) throws IOException {
        write2(jsonWriter, calendar);
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ Calendar read(JsonReader jsonReader) throws IOException {
        return read2(jsonReader);
    }
}
