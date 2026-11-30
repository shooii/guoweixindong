package com.google.common.collect;

import defpackage.ci3;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class e0$a implements d0$a {
    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof d0$a) {
            d0$a d0_a = (d0$a) obj;
            if (getCount() == d0_a.getCount() && ci3.a(getElement(), d0_a.getElement())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Object element = getElement();
        return getCount() ^ (element == null ? 0 : element.hashCode());
    }

    public String toString() {
        String strValueOf = String.valueOf(getElement());
        int count = getCount();
        if (count == 1) {
            return strValueOf;
        }
        return strValueOf + " x " + count;
    }
}
