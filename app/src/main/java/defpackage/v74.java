package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class v74 implements Serializable {
    public static final v74$a Companion = new v74$a(null);
    private final Object value;

    private /* synthetic */ v74(Object obj) {
        this.value = obj;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ v74 m274boximpl(Object obj) {
        return new v74(obj);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m276equalsimpl(Object obj, Object obj2) {
        return (obj2 instanceof v74) && nc2.a(obj, ((v74) obj2).m284unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m277equalsimpl0(Object obj, Object obj2) {
        return nc2.a(obj, obj2);
    }

    /* JADX INFO: renamed from: exceptionOrNull-impl, reason: not valid java name */
    public static final Throwable m278exceptionOrNullimpl(Object obj) {
        if (obj instanceof v74$b) {
            return ((v74$b) obj).exception;
        }
        return null;
    }

    /* JADX INFO: renamed from: getOrNull-impl, reason: not valid java name */
    private static final Object m279getOrNullimpl(Object obj) {
        if (m281isFailureimpl(obj)) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m280hashCodeimpl(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: isFailure-impl, reason: not valid java name */
    public static final boolean m281isFailureimpl(Object obj) {
        return obj instanceof v74$b;
    }

    /* JADX INFO: renamed from: isSuccess-impl, reason: not valid java name */
    public static final boolean m282isSuccessimpl(Object obj) {
        return !(obj instanceof v74$b);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m283toStringimpl(Object obj) {
        if (obj instanceof v74$b) {
            return ((v74$b) obj).toString();
        }
        return "Success(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return m276equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m280hashCodeimpl(this.value);
    }

    public String toString() {
        return m283toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ Object m284unboximpl() {
        return this.value;
    }

    public static /* synthetic */ void getValue$annotations() {
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static <T> Object m275constructorimpl(Object obj) {
        return obj;
    }
}
