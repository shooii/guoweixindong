package com.google.gson.internal.bind;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ReflectiveTypeAdapterFactory$FieldsData {
    static final ReflectiveTypeAdapterFactory$FieldsData EMPTY = new ReflectiveTypeAdapterFactory$FieldsData(Collections.EMPTY_MAP, Collections.EMPTY_LIST);
    final Map<String, ReflectiveTypeAdapterFactory$BoundField> deserializedFields;
    final List<ReflectiveTypeAdapterFactory$BoundField> serializedFields;

    public ReflectiveTypeAdapterFactory$FieldsData(Map<String, ReflectiveTypeAdapterFactory$BoundField> map, List<ReflectiveTypeAdapterFactory$BoundField> list) {
        this.deserializedFields = map;
        this.serializedFields = list;
    }
}
