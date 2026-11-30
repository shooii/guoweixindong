package cn.jpush.android.api;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class NotificationCustomButton {
    public String a;
    public int b;
    public String c;
    public int d;
    public String e;
    public String f;

    public NotificationCustomButton(String str, int i, String str2, int i2, String str3, String str4) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = i2;
        this.e = str3;
        this.f = str4;
    }

    public String toString() {
        return "NotificationCustomButton{msgId='" + this.a + "', platform=" + this.b + ", name='" + this.c + "', actionType=" + this.d + ", action='" + this.e + "', data=" + this.f + '}';
    }

    public NotificationCustomButton() {
    }
}
