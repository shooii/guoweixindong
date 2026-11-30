package defpackage;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class hk4 implements Appendable, CharSequence {
    public final StringBuilder a;
    public final Deque b;

    public hk4(CharSequence charSequence) {
        this.b = new ArrayDeque(8);
        this.a = new StringBuilder(charSequence);
        e(0, charSequence);
    }

    public static boolean g(int i, int i2, int i3) {
        return i3 > i2 && i2 >= 0 && i3 <= i;
    }

    public static void j(hk4 hk4Var, Object obj, int i, int i2) {
        if (obj == null || !g(hk4Var.length(), i, i2)) {
            return;
        }
        k(hk4Var, obj, i, i2);
    }

    public static void k(hk4 hk4Var, Object obj, int i, int i2) {
        if (obj != null) {
            if (!obj.getClass().isArray()) {
                hk4Var.i(obj, i, i2, 33);
                return;
            }
            for (Object obj2 : (Object[]) obj) {
                k(hk4Var, obj2, i, i2);
            }
        }
    }

    public hk4 a(char c) {
        this.a.append(c);
        return this;
    }

    @Override // java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(char c) {
        return a(c);
    }

    public hk4 b(CharSequence charSequence) {
        e(length(), charSequence);
        this.a.append(charSequence);
        return this;
    }

    public hk4 c(CharSequence charSequence, int i, int i2) {
        CharSequence charSequenceSubSequence = charSequence.subSequence(i, i2);
        e(length(), charSequenceSubSequence);
        this.a.append(charSequenceSubSequence);
        return this;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.a.charAt(i);
    }

    public hk4 d(String str) {
        this.a.append(str);
        return this;
    }

    public final void e(int i, CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            boolean z = spanned instanceof hk4$b;
            Object[] spans = spanned.getSpans(0, spanned.length(), Object.class);
            int length = spans != null ? spans.length : 0;
            if (length > 0) {
                if (!z) {
                    for (int i2 = 0; i2 < length; i2++) {
                        Object obj = spans[i2];
                        i(obj, spanned.getSpanStart(obj) + i, spanned.getSpanEnd(obj) + i, spanned.getSpanFlags(obj));
                    }
                    return;
                }
                for (int i3 = length - 1; i3 >= 0; i3--) {
                    Object obj2 = spans[i3];
                    i(obj2, spanned.getSpanStart(obj2) + i, spanned.getSpanEnd(obj2) + i, spanned.getSpanFlags(obj2));
                }
            }
        }
    }

    public List f(int i, int i2) {
        int i3;
        int length = length();
        if (!g(length, i, i2)) {
            return Collections.EMPTY_LIST;
        }
        if (i == 0 && length == i2) {
            ArrayList arrayList = new ArrayList(this.b);
            Collections.reverse(arrayList);
            return Collections.unmodifiableList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(0);
        Iterator itDescendingIterator = this.b.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            hk4$a hk4_a = (hk4$a) itDescendingIterator.next();
            int i4 = hk4_a.b;
            if ((i4 >= i && i4 < i2) || (((i3 = hk4_a.c) <= i2 && i3 > i) || (i4 < i && i3 > i2))) {
                arrayList2.add(hk4_a);
            }
        }
        return Collections.unmodifiableList(arrayList2);
    }

    public char h() {
        return this.a.charAt(length() - 1);
    }

    public hk4 i(Object obj, int i, int i2, int i3) {
        this.b.push(new hk4$a(obj, i, i2, i3));
        return this;
    }

    public SpannableStringBuilder l() {
        hk4$b hk4_b = new hk4$b(this.a);
        for (hk4$a hk4_a : this.b) {
            hk4_b.setSpan(hk4_a.a, hk4_a.b, hk4_a.c, hk4_a.d);
        }
        return hk4_b;
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.a.length();
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        List<hk4$a> listF = f(i, i2);
        if (listF.isEmpty()) {
            return this.a.subSequence(i, i2);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.a.subSequence(i, i2));
        int length = spannableStringBuilder.length();
        for (hk4$a hk4_a : listF) {
            int iMax = Math.max(0, hk4_a.b - i);
            spannableStringBuilder.setSpan(hk4_a.a, iMax, Math.min(length, (hk4_a.c - hk4_a.b) + iMax), hk4_a.d);
        }
        return spannableStringBuilder;
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.a.toString();
    }

    @Override // java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence) {
        return b(charSequence);
    }

    @Override // java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence, int i, int i2) {
        return c(charSequence, i, i2);
    }

    public hk4() {
        this("");
    }
}
