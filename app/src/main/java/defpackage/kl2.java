package defpackage;

import com.google.common.collect.c;
import com.google.common.collect.e0;
import com.google.common.collect.f0;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class kl2 extends c {
    public kl2(int i) {
        super(i);
    }

    public static <E> kl2 create(Iterable<? extends E> iterable) {
        kl2 kl2VarCreate = create(e0.g(iterable));
        hd2.a(kl2VarCreate, iterable);
        return kl2VarCreate;
    }

    @Override // com.google.common.collect.e, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.d0
    public /* bridge */ /* synthetic */ boolean contains(@CheckForNull Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.e, com.google.common.collect.d0
    public /* bridge */ /* synthetic */ Set elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.e, com.google.common.collect.d0
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.e, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.c
    public f0 newBackingMap(int i) {
        return new f63(i);
    }

    public static <E> kl2 create(int i) {
        return new kl2(i);
    }

    public static <E> kl2 create() {
        return create(3);
    }
}
