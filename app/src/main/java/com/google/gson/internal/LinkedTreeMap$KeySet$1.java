package com.google.gson.internal;

/* JADX INFO: Add missing generic type declarations: [K] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class LinkedTreeMap$KeySet$1<K> extends LinkedTreeMap<K, V>.LinkedTreeMap$LinkedTreeMapIterator<K> {
    final /* synthetic */ LinkedTreeMap$KeySet this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkedTreeMap$KeySet$1(LinkedTreeMap$KeySet linkedTreeMap$KeySet) {
        super(linkedTreeMap$KeySet.this$0);
        this.this$1 = linkedTreeMap$KeySet;
    }

    @Override // java.util.Iterator
    public K next() {
        return nextNode().key;
    }
}
