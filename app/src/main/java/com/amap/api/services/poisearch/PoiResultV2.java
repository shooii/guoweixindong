package com.amap.api.services.poisearch;

import com.amap.api.services.core.PoiItemV2;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class PoiResultV2 {
    private int a;
    private ArrayList<PoiItemV2> b;
    private PoiSearchV2$Query c;
    private PoiSearchV2$SearchBound d;

    private PoiResultV2(PoiSearchV2$Query poiSearchV2$Query, PoiSearchV2$SearchBound poiSearchV2$SearchBound, int i, ArrayList<PoiItemV2> arrayList) {
        new ArrayList();
        this.c = poiSearchV2$Query;
        this.d = poiSearchV2$SearchBound;
        this.a = i;
        this.b = arrayList;
    }

    public static PoiResultV2 createPagedResult(PoiSearchV2$Query poiSearchV2$Query, PoiSearchV2$SearchBound poiSearchV2$SearchBound, int i, ArrayList<PoiItemV2> arrayList) {
        return new PoiResultV2(poiSearchV2$Query, poiSearchV2$SearchBound, i, arrayList);
    }

    public PoiSearchV2$SearchBound getBound() {
        return this.d;
    }

    public int getCount() {
        return this.a;
    }

    public ArrayList<PoiItemV2> getPois() {
        return this.b;
    }

    public PoiSearchV2$Query getQuery() {
        return this.c;
    }
}
