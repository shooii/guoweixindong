package cn.jiguang.commons.bean;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class AndroidAppProcess$a extends Exception {
    public AndroidAppProcess$a(int i) {
        super(String.format("The process %d does not belong to any application", Integer.valueOf(i)));
    }
}
