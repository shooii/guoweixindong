package io.netty.util;

import io.netty.util.internal.ObjectUtil;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultAttributeMap implements AttributeMap {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final AtomicReferenceFieldUpdater<DefaultAttributeMap, DefaultAttributeMap$DefaultAttribute[]> ATTRIBUTES_UPDATER = AtomicReferenceFieldUpdater.newUpdater(DefaultAttributeMap.class, DefaultAttributeMap$DefaultAttribute[].class, "attributes");
    private static final DefaultAttributeMap$DefaultAttribute[] EMPTY_ATTRIBUTES = new DefaultAttributeMap$DefaultAttribute[0];
    private volatile DefaultAttributeMap$DefaultAttribute[] attributes = EMPTY_ATTRIBUTES;

    public static /* synthetic */ void access$200(DefaultAttributeMap defaultAttributeMap, AttributeKey attributeKey, DefaultAttributeMap$DefaultAttribute defaultAttributeMap$DefaultAttribute) {
        defaultAttributeMap.removeAttributeIfMatch(attributeKey, defaultAttributeMap$DefaultAttribute);
    }

    private static void orderedCopyOnInsert(DefaultAttributeMap$DefaultAttribute[] defaultAttributeMap$DefaultAttributeArr, int i, DefaultAttributeMap$DefaultAttribute[] defaultAttributeMap$DefaultAttributeArr2, DefaultAttributeMap$DefaultAttribute defaultAttributeMap$DefaultAttribute) {
        int iId = DefaultAttributeMap$DefaultAttribute.access$000(defaultAttributeMap$DefaultAttribute).id();
        int i2 = i - 1;
        while (i2 >= 0 && DefaultAttributeMap$DefaultAttribute.access$000(defaultAttributeMap$DefaultAttributeArr[i2]).id() >= iId) {
            defaultAttributeMap$DefaultAttributeArr2[i2 + 1] = defaultAttributeMap$DefaultAttributeArr[i2];
            i2--;
        }
        int i3 = i2 + 1;
        defaultAttributeMap$DefaultAttributeArr2[i3] = defaultAttributeMap$DefaultAttribute;
        if (i3 > 0) {
            System.arraycopy(defaultAttributeMap$DefaultAttributeArr, 0, defaultAttributeMap$DefaultAttributeArr2, 0, i3);
        }
    }

    private <T> void removeAttributeIfMatch(AttributeKey<T> attributeKey, DefaultAttributeMap$DefaultAttribute<T> defaultAttributeMap$DefaultAttribute) {
        DefaultAttributeMap$DefaultAttribute<T>[] defaultAttributeMap$DefaultAttributeArr;
        DefaultAttributeMap$DefaultAttribute[] defaultAttributeMap$DefaultAttributeArr2;
        do {
            defaultAttributeMap$DefaultAttributeArr = this.attributes;
            int iSearchAttributeByKey = searchAttributeByKey(defaultAttributeMap$DefaultAttributeArr, attributeKey);
            if (iSearchAttributeByKey < 0 || defaultAttributeMap$DefaultAttributeArr[iSearchAttributeByKey] != defaultAttributeMap$DefaultAttribute) {
                return;
            }
            int length = defaultAttributeMap$DefaultAttributeArr.length;
            int i = length - 1;
            defaultAttributeMap$DefaultAttributeArr2 = i == 0 ? EMPTY_ATTRIBUTES : new DefaultAttributeMap$DefaultAttribute[i];
            System.arraycopy(defaultAttributeMap$DefaultAttributeArr, 0, defaultAttributeMap$DefaultAttributeArr2, 0, iSearchAttributeByKey);
            int i2 = (length - iSearchAttributeByKey) - 1;
            if (i2 > 0) {
                System.arraycopy(defaultAttributeMap$DefaultAttributeArr, iSearchAttributeByKey + 1, defaultAttributeMap$DefaultAttributeArr2, iSearchAttributeByKey, i2);
            }
        } while (!j1.a(ATTRIBUTES_UPDATER, this, defaultAttributeMap$DefaultAttributeArr, defaultAttributeMap$DefaultAttributeArr2));
    }

    private static int searchAttributeByKey(DefaultAttributeMap$DefaultAttribute[] defaultAttributeMap$DefaultAttributeArr, AttributeKey<?> attributeKey) {
        int length = defaultAttributeMap$DefaultAttributeArr.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            AttributeKey<?> attributeKeyAccess$000 = DefaultAttributeMap$DefaultAttribute.access$000(defaultAttributeMap$DefaultAttributeArr[i2]);
            if (attributeKeyAccess$000 == attributeKey) {
                return i2;
            }
            if (attributeKeyAccess$000.id() < attributeKey.id()) {
                i = i2 + 1;
            } else {
                length = i2 - 1;
            }
        }
        return -(i + 1);
    }

    @Override // io.netty.util.AttributeMap
    public <T> Attribute<T> attr(AttributeKey<T> attributeKey) {
        DefaultAttributeMap$DefaultAttribute[] defaultAttributeMap$DefaultAttributeArr;
        DefaultAttributeMap$DefaultAttribute[] defaultAttributeMap$DefaultAttributeArr2;
        ObjectUtil.checkNotNull(attributeKey, "key");
        DefaultAttributeMap$DefaultAttribute defaultAttributeMap$DefaultAttribute = null;
        do {
            defaultAttributeMap$DefaultAttributeArr = this.attributes;
            int iSearchAttributeByKey = searchAttributeByKey(defaultAttributeMap$DefaultAttributeArr, attributeKey);
            if (iSearchAttributeByKey >= 0) {
                DefaultAttributeMap$DefaultAttribute defaultAttributeMap$DefaultAttribute2 = defaultAttributeMap$DefaultAttributeArr[iSearchAttributeByKey];
                if (!DefaultAttributeMap$DefaultAttribute.access$100(defaultAttributeMap$DefaultAttribute2)) {
                    return defaultAttributeMap$DefaultAttribute2;
                }
                if (defaultAttributeMap$DefaultAttribute == null) {
                    defaultAttributeMap$DefaultAttribute = new DefaultAttributeMap$DefaultAttribute(this, attributeKey);
                }
                defaultAttributeMap$DefaultAttributeArr2 = (DefaultAttributeMap$DefaultAttribute[]) Arrays.copyOf(defaultAttributeMap$DefaultAttributeArr, defaultAttributeMap$DefaultAttributeArr.length);
                defaultAttributeMap$DefaultAttributeArr2[iSearchAttributeByKey] = defaultAttributeMap$DefaultAttribute;
            } else {
                if (defaultAttributeMap$DefaultAttribute == null) {
                    defaultAttributeMap$DefaultAttribute = new DefaultAttributeMap$DefaultAttribute(this, attributeKey);
                }
                int length = defaultAttributeMap$DefaultAttributeArr.length;
                defaultAttributeMap$DefaultAttributeArr2 = new DefaultAttributeMap$DefaultAttribute[length + 1];
                orderedCopyOnInsert(defaultAttributeMap$DefaultAttributeArr, length, defaultAttributeMap$DefaultAttributeArr2, defaultAttributeMap$DefaultAttribute);
            }
        } while (!j1.a(ATTRIBUTES_UPDATER, this, defaultAttributeMap$DefaultAttributeArr, defaultAttributeMap$DefaultAttributeArr2));
        return defaultAttributeMap$DefaultAttribute;
    }

    @Override // io.netty.util.AttributeMap
    public <T> boolean hasAttr(AttributeKey<T> attributeKey) {
        ObjectUtil.checkNotNull(attributeKey, "key");
        return searchAttributeByKey(this.attributes, attributeKey) >= 0;
    }
}
