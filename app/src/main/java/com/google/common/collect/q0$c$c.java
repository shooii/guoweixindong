package com.google.common.collect;

import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final enum q0$c$c extends q0$c {
    public q0$c$c(String str, int i) {
        super(str, i, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.q0$c
    public <E> int resultIndex(Comparator<? super E> comparator, E e, List<? extends E> list, int i) {
        int i2 = 0;
        while (i2 < i) {
            int i3 = (i2 + i) >>> 1;
            if (comparator.compare(list.get(i3), e) < 0) {
                i2 = i3 + 1;
            } else {
                i = i3;
            }
        }
        return i2;
    }
}
