package okhttp3;

import defpackage.ap4;
import defpackage.cp4;
import defpackage.py3;
import defpackage.ra0;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import okhttp3.internal.http.DatesKt;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Headers$Builder {
    private final List<String> namesAndValues = new ArrayList(20);

    public final Headers$Builder add(String str) {
        str.getClass();
        int iO = cp4.O(str, ':', 0, false, 6, null);
        if (iO != -1) {
            add(cp4.s0(str.substring(0, iO)).toString(), str.substring(iO + 1));
            return this;
        }
        ra0.a("Unexpected header: ", str);
        return null;
    }

    public final Headers$Builder addAll(Headers headers) {
        headers.getClass();
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            addLenient$okhttp(headers.name(i), headers.value(i));
        }
        return this;
    }

    public final Headers$Builder addLenient$okhttp(String str) {
        str.getClass();
        int iO = cp4.O(str, ':', 1, false, 4, null);
        if (iO != -1) {
            addLenient$okhttp(str.substring(0, iO), str.substring(iO + 1));
            return this;
        }
        if (str.charAt(0) == ':') {
            addLenient$okhttp("", str.substring(1));
            return this;
        }
        addLenient$okhttp("", str);
        return this;
    }

    public final Headers$Builder addUnsafeNonAscii(String str, String str2) {
        str.getClass();
        str2.getClass();
        Headers$Companion.access$checkName(Headers.Companion, str);
        addLenient$okhttp(str, str2);
        return this;
    }

    public final Headers build() {
        return new Headers((String[]) this.namesAndValues.toArray(new String[0]), null);
    }

    public final String get(String str) {
        str.getClass();
        int size = this.namesAndValues.size() - 2;
        int iC = py3.c(size, 0, -2);
        if (iC > size) {
            return null;
        }
        while (!ap4.p(str, this.namesAndValues.get(size), true)) {
            if (size == iC) {
                return null;
            }
            size -= 2;
        }
        return this.namesAndValues.get(size + 1);
    }

    public final List<String> getNamesAndValues$okhttp() {
        return this.namesAndValues;
    }

    public final Headers$Builder removeAll(String str) {
        str.getClass();
        int i = 0;
        while (i < this.namesAndValues.size()) {
            if (ap4.p(str, this.namesAndValues.get(i), true)) {
                this.namesAndValues.remove(i);
                this.namesAndValues.remove(i);
                i -= 2;
            }
            i += 2;
        }
        return this;
    }

    public final Headers$Builder set(String str, String str2) {
        str.getClass();
        str2.getClass();
        Headers$Companion headers$Companion = Headers.Companion;
        Headers$Companion.access$checkName(headers$Companion, str);
        Headers$Companion.access$checkValue(headers$Companion, str2, str);
        removeAll(str);
        addLenient$okhttp(str, str2);
        return this;
    }

    public final Headers$Builder set(String str, Instant instant) {
        str.getClass();
        instant.getClass();
        return set(str, new Date(instant.toEpochMilli()));
    }

    public final Headers$Builder set(String str, Date date) {
        str.getClass();
        date.getClass();
        set(str, DatesKt.toHttpDateString(date));
        return this;
    }

    public final Headers$Builder add(String str, String str2) {
        str.getClass();
        str2.getClass();
        Headers$Companion headers$Companion = Headers.Companion;
        Headers$Companion.access$checkName(headers$Companion, str);
        Headers$Companion.access$checkValue(headers$Companion, str2, str);
        addLenient$okhttp(str, str2);
        return this;
    }

    public final Headers$Builder add(String str, Date date) {
        str.getClass();
        date.getClass();
        add(str, DatesKt.toHttpDateString(date));
        return this;
    }

    public final Headers$Builder add(String str, Instant instant) {
        str.getClass();
        instant.getClass();
        add(str, new Date(instant.toEpochMilli()));
        return this;
    }

    public final Headers$Builder addLenient$okhttp(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.namesAndValues.add(str);
        this.namesAndValues.add(cp4.s0(str2).toString());
        return this;
    }
}
