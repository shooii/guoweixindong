package io.netty.handler.codec;

import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HeadersUtils$StringEntry implements Map$Entry<String, String> {
    private final Map$Entry<CharSequence, CharSequence> entry;
    private String name;
    private String value;

    public HeadersUtils$StringEntry(Map$Entry<CharSequence, CharSequence> map$Entry) {
        this.entry = map$Entry;
    }

    @Override // java.util.Map$Entry
    /* JADX INFO: renamed from: getKey, reason: avoid collision after fix types in other method */
    public String getKey2() {
        String str = this.name;
        if (str != null) {
            return str;
        }
        String string = this.entry.getKey().toString();
        this.name = string;
        return string;
    }

    @Override // java.util.Map$Entry
    /* JADX INFO: renamed from: getValue, reason: avoid collision after fix types in other method */
    public String getValue2() {
        if (this.value == null && this.entry.getValue() != null) {
            this.value = this.entry.getValue().toString();
        }
        return this.value;
    }

    /* JADX INFO: renamed from: setValue, reason: avoid collision after fix types in other method */
    public String setValue2(String str) {
        String value2 = getValue2();
        this.entry.setValue(str);
        return value2;
    }

    public String toString() {
        return this.entry.toString();
    }

    @Override // java.util.Map$Entry
    public /* bridge */ /* synthetic */ String setValue(String str) {
        return setValue2(str);
    }

    @Override // java.util.Map$Entry
    public /* bridge */ /* synthetic */ String getKey() {
        return getKey2();
    }

    @Override // java.util.Map$Entry
    public /* bridge */ /* synthetic */ String getValue() {
        return getValue2();
    }
}
