package com.google.gson.internal;

import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class LinkedTreeMap$LinkedTreeMapIterator<T> implements Iterator<T> {
    int expectedModCount;
    LinkedTreeMap$Node<K, V> lastReturned = null;
    LinkedTreeMap$Node<K, V> next;
    final /* synthetic */ LinkedTreeMap this$0;

    public LinkedTreeMap$LinkedTreeMapIterator(LinkedTreeMap linkedTreeMap) {
        this.this$0 = linkedTreeMap;
        this.next = linkedTreeMap.header.next;
        this.expectedModCount = linkedTreeMap.modCount;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.next != this.this$0.header;
    }

    public final LinkedTreeMap$Node<K, V> nextNode() {
        LinkedTreeMap$Node<K, V> linkedTreeMap$Node = this.next;
        LinkedTreeMap linkedTreeMap = this.this$0;
        if (linkedTreeMap$Node == linkedTreeMap.header) {
            gv.a();
            return null;
        }
        if (linkedTreeMap.modCount != this.expectedModCount) {
            td.a();
            return null;
        }
        this.next = linkedTreeMap$Node.next;
        this.lastReturned = linkedTreeMap$Node;
        return linkedTreeMap$Node;
    }

    @Override // java.util.Iterator
    public final void remove() {
        Map$Entry map$Entry = this.lastReturned;
        if (map$Entry == null) {
            mq5.a();
            return;
        }
        this.this$0.removeInternal(map$Entry, true);
        this.lastReturned = null;
        this.expectedModCount = this.this$0.modCount;
    }
}
