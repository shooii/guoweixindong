package cn.jiguang.av;

import java.util.function.BiFunction;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l$1 implements BiFunction<String, l$b, l$b> {
    final /* synthetic */ Runnable a;
    final /* synthetic */ String b;
    final /* synthetic */ l c;

    public l$1(l lVar, Runnable runnable, String str) {
        this.c = lVar;
        this.a = runnable;
        this.b = str;
    }

    public l$b a(String str, l$b l_b) {
        if (l_b != null) {
            l.b().removeCallbacks(l_b);
        }
        return new l$b(this.a, this.b);
    }

    @Override // java.util.function.BiFunction
    public /* synthetic */ l$b apply(String str, l$b l_b) {
        return a(str, l_b);
    }
}
