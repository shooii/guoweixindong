package com.amap.api.services.cloud;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class CloudResult {
    private int a;
    private ArrayList<CloudItem> b;
    private int c;
    private int d;
    private CloudSearch$Query e;
    private CloudSearch$SearchBound f;

    private CloudResult(CloudSearch$Query cloudSearch$Query, int i, CloudSearch$SearchBound cloudSearch$SearchBound, int i2, ArrayList<CloudItem> arrayList) {
        this.e = cloudSearch$Query;
        this.c = i;
        this.d = i2;
        this.a = a(i);
        this.b = arrayList;
        this.f = cloudSearch$SearchBound;
    }

    private int a(int i) {
        int i2 = this.d;
        return ((i + i2) - 1) / i2;
    }

    public static CloudResult createPagedResult(CloudSearch$Query cloudSearch$Query, int i, CloudSearch$SearchBound cloudSearch$SearchBound, int i2, ArrayList<CloudItem> arrayList) {
        return new CloudResult(cloudSearch$Query, i, cloudSearch$SearchBound, i2, arrayList);
    }

    public final CloudSearch$SearchBound getBound() {
        return this.f;
    }

    public final ArrayList<CloudItem> getClouds() {
        return this.b;
    }

    public final int getPageCount() {
        return this.a;
    }

    public final CloudSearch$Query getQuery() {
        return this.e;
    }

    public final int getTotalCount() {
        return this.c;
    }
}
