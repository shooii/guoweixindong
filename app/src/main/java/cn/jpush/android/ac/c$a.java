package cn.jpush.android.ac;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$a {
    public byte a;
    public String b;
    public long c;
    public byte[] d;
    public int e = 0;
    final /* synthetic */ c f;

    public c$a(c cVar, byte b, String str, long j, byte[] bArr) {
        this.f = cVar;
        this.a = b;
        this.b = str;
        this.c = j;
        this.d = bArr;
    }

    public String toString() {
        return "PluginPlatformRegIDBean{pluginPlatformType=" + ((int) this.a) + ", regid='" + this.b + "', rid=" + this.c + ", retryCount=" + this.e + '}';
    }
}
