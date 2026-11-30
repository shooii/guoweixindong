package io.netty.util;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultAttributeMap$DefaultAttribute<T> extends AtomicReference<T> implements Attribute<T> {
    private static final AtomicReferenceFieldUpdater<DefaultAttributeMap$DefaultAttribute, DefaultAttributeMap> MAP_UPDATER = AtomicReferenceFieldUpdater.newUpdater(DefaultAttributeMap$DefaultAttribute.class, DefaultAttributeMap.class, "attributeMap");
    private static final long serialVersionUID = -2661411462200283011L;
    private volatile DefaultAttributeMap attributeMap;
    private final AttributeKey<T> key;

    public DefaultAttributeMap$DefaultAttribute(DefaultAttributeMap defaultAttributeMap, AttributeKey<T> attributeKey) {
        this.attributeMap = defaultAttributeMap;
        this.key = attributeKey;
    }

    public static /* synthetic */ AttributeKey access$000(DefaultAttributeMap$DefaultAttribute defaultAttributeMap$DefaultAttribute) {
        return defaultAttributeMap$DefaultAttribute.key;
    }

    public static /* synthetic */ boolean access$100(DefaultAttributeMap$DefaultAttribute defaultAttributeMap$DefaultAttribute) {
        return defaultAttributeMap$DefaultAttribute.isRemoved();
    }

    private boolean isRemoved() {
        return this.attributeMap == null;
    }

    @Override // io.netty.util.Attribute
    public T getAndRemove() {
        DefaultAttributeMap defaultAttributeMap = this.attributeMap;
        boolean z = defaultAttributeMap != null && j1.a(MAP_UPDATER, this, defaultAttributeMap, (Object) null);
        T andSet = getAndSet(null);
        if (z) {
            DefaultAttributeMap.access$200(defaultAttributeMap, this.key, this);
        }
        return andSet;
    }

    @Override // io.netty.util.Attribute
    public AttributeKey<T> key() {
        return this.key;
    }

    @Override // io.netty.util.Attribute
    public void remove() {
        DefaultAttributeMap defaultAttributeMap = this.attributeMap;
        boolean z = defaultAttributeMap != null && j1.a(MAP_UPDATER, this, defaultAttributeMap, (Object) null);
        set(null);
        if (z) {
            DefaultAttributeMap.access$200(defaultAttributeMap, this.key, this);
        }
    }

    @Override // io.netty.util.Attribute
    public T setIfAbsent(T t) {
        T t2;
        do {
            t2 = null;
            if (compareAndSet(null, t)) {
                break;
            }
            t2 = get();
        } while (t2 == null);
        return t2;
    }
}
