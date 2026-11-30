package cn.jiguang.p;

import java.util.Comparator;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$1 implements Comparator<Integer> {
    public int a(Integer num, Integer num2) {
        return num.intValue() - num2.intValue();
    }

    @Override // java.util.Comparator
    public /* synthetic */ int compare(Integer num, Integer num2) {
        return a(num, num2);
    }
}
