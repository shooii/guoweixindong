package cn.jpush.android.ab;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$a {
    public int a;
    public int b;
    public long c;
    public ArrayList<String> d;
    public Map<String, Object> e;
    public String f;
    public int g = -1;
    public int h = -1;
    public int i = 0;
    public int j;
    final /* synthetic */ c k;

    public c$a(c cVar, int i, int i2, long j, ArrayList<String> arrayList, Map<String, Object> map, String str) {
        this.k = cVar;
        this.j = 0;
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = arrayList;
        if (i == 1 && arrayList == null) {
            this.d = new ArrayList<>();
        }
        this.e = map;
        if (i == 3 && map == null) {
            this.e = new HashMap();
        }
        this.f = str;
        this.j = 1;
    }

    public String toString() {
        return "TagAliasCacheBean{protoType=" + this.a + ", actionType=" + this.b + ", seqID=" + this.c + ", tags=" + this.d + ", pros=" + this.e + ", alias='" + this.f + "', totalPage=" + this.g + ", currPage=" + this.h + ", retryCount=" + this.i + '}';
    }
}
