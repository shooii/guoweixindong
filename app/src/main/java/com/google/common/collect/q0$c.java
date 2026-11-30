package com.google.common.collect;

import java.util.Comparator;
import java.util.List;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class q0$c {
    public static final q0$c ANY_PRESENT = new q0$c$a("ANY_PRESENT", 0);
    public static final q0$c LAST_PRESENT = new q0$c$b("LAST_PRESENT", 1);
    public static final q0$c FIRST_PRESENT = new q0$c$c("FIRST_PRESENT", 2);
    public static final q0$c FIRST_AFTER = new q0$c$d("FIRST_AFTER", 3);
    public static final q0$c LAST_BEFORE = new q0$c$e("LAST_BEFORE", 4);
    private static final /* synthetic */ q0$c[] $VALUES = $values();

    private static /* synthetic */ q0$c[] $values() {
        return new q0$c[]{ANY_PRESENT, LAST_PRESENT, FIRST_PRESENT, FIRST_AFTER, LAST_BEFORE};
    }

    private q0$c(String str, int i) {
        super(str, i);
    }

    public static q0$c valueOf(String str) {
        return (q0$c) Enum.valueOf(q0$c.class, str);
    }

    public static q0$c[] values() {
        return (q0$c[]) $VALUES.clone();
    }

    public abstract <E> int resultIndex(Comparator<? super E> comparator, E e, List<? extends E> list, int i);

    public /* synthetic */ q0$c(String str, int i, q0$a q0_a) {
        this(str, i);
    }
}
