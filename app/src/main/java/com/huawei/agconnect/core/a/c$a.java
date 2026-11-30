package com.huawei.agconnect.core.a;

import java.io.Serializable;
import java.util.Comparator;
import java.util.Map$Entry;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c$a implements Serializable, Comparator<Map$Entry<String, Integer>> {
    private c$a() {
    }

    public int a(Map$Entry<String, Integer> map$Entry, Map$Entry<String, Integer> map$Entry2) {
        return map$Entry.getValue().intValue() - map$Entry2.getValue().intValue();
    }

    @Override // java.util.Comparator
    public /* synthetic */ int compare(Map$Entry<String, Integer> map$Entry, Map$Entry<String, Integer> map$Entry2) {
        return a(map$Entry, map$Entry2);
    }

    public /* synthetic */ c$a(c$1 c_1) {
        this();
    }
}
