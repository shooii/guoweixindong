package cn.jiguang.ac;

import android.util.Pair;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l$a implements Callable<LinkedHashSet<cn.jiguang.ab.g>> {
    private String a;
    private l b;

    public l$a(String str, l lVar) {
        this.a = str;
        this.b = lVar;
    }

    public LinkedHashSet<cn.jiguang.ab.g> a() {
        LinkedHashSet<cn.jiguang.ab.g> linkedHashSetA = l.a(this.a);
        if (linkedHashSetA != null && linkedHashSetA.size() > 0) {
            l.a(this.b, this.a, new Pair(linkedHashSetA, Long.valueOf(System.currentTimeMillis())));
        }
        return linkedHashSetA;
    }

    @Override // java.util.concurrent.Callable
    public /* synthetic */ LinkedHashSet<cn.jiguang.ab.g> call() {
        return a();
    }
}
