package cn.jiguang.internal;

import java.util.Map;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class Hr {
    public byte[] body;
    public Map<String, String> headers;
    public int statusCode;

    public Hr(int i, Map<String, String> map, byte[] bArr) {
        this.statusCode = i;
        this.headers = map;
        this.body = bArr;
    }
}
