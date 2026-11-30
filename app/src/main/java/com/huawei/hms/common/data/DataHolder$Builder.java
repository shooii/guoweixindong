package com.huawei.hms.common.data;

import android.content.ContentValues;
import android.os.Bundle;
import com.huawei.hms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DataHolder$Builder {
    private String[] a;
    private final ArrayList<HashMap<String, Object>> b;
    private final String c;
    private final HashMap<Object, Integer> d;

    private DataHolder$Builder(String[] strArr, String str) {
        Preconditions.checkNotNull(strArr, "builderColumnsP cannot be null");
        this.a = strArr;
        this.b = new ArrayList<>();
        this.c = str;
        this.d = new HashMap<>();
    }

    public static /* synthetic */ String[] a(DataHolder$Builder dataHolder$Builder) {
        return dataHolder$Builder.a;
    }

    public static /* synthetic */ ArrayList b(DataHolder$Builder dataHolder$Builder) {
        return dataHolder$Builder.b;
    }

    public DataHolder build(int i, Bundle bundle) {
        return new DataHolder(this, i, bundle, -1, (DataHolder$1) null);
    }

    public DataHolder$Builder setDataForContentValuesHashMap(HashMap<String, Object> map) {
        int iIntValue;
        boolean z;
        Object obj;
        Preconditions.checkNotNull(map, "contentValuesHashMap cannot be null");
        String str = this.c;
        if (str == null || (obj = map.get(str)) == null) {
            iIntValue = 0;
            z = false;
        } else {
            Integer num = this.d.get(obj);
            if (num != null) {
                iIntValue = num.intValue();
                z = true;
            } else {
                this.d.put(obj, Integer.valueOf(this.b.size()));
                iIntValue = 0;
                z = false;
            }
        }
        ArrayList<HashMap<String, Object>> arrayList = this.b;
        if (!z) {
            arrayList.add(map);
            return this;
        }
        arrayList.remove(iIntValue);
        this.b.add(iIntValue, map);
        return this;
    }

    public DataHolder$Builder withRow(ContentValues contentValues) {
        Preconditions.checkNotNull(contentValues, "contentValues cannot be null");
        HashMap<String, Object> map = new HashMap<>(contentValues.size());
        for (Map$Entry<String, Object> map$Entry : contentValues.valueSet()) {
            map.put(map$Entry.getKey(), map$Entry.getValue());
        }
        return setDataForContentValuesHashMap(map);
    }

    public DataHolder build(int i) {
        return new DataHolder(this, i, (Bundle) null, (DataHolder$1) null);
    }

    public /* synthetic */ DataHolder$Builder(String[] strArr, String str, DataHolder$1 dataHolder$1) {
        this(strArr, str);
    }

    public DataHolder$Builder(String[] strArr, String str, DataHolderBuilderCreator dataHolderBuilderCreator) {
        this(strArr, null);
    }
}
