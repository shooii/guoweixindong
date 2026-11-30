package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class k0$c implements Serializable {
    private static final long serialVersionUID = 0;
    final int[] counts;
    final Object[] elements;

    public k0$c(d0 d0Var) {
        int size = d0Var.entrySet().size();
        this.elements = new Object[size];
        this.counts = new int[size];
        int i = 0;
        for (d0$a d0_a : d0Var.entrySet()) {
            this.elements[i] = d0_a.getElement();
            this.counts[i] = d0_a.getCount();
            i++;
        }
    }

    public Object readResolve() {
        t$b t_b = new t$b(this.elements.length);
        int i = 0;
        while (true) {
            Object[] objArr = this.elements;
            if (i >= objArr.length) {
                return t_b.l();
            }
            t_b.k(objArr[i], this.counts[i]);
            i++;
        }
    }
}
