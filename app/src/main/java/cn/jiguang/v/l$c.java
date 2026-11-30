package cn.jiguang.v;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l$c {
    Integer a;
    Integer b;

    public l$c(Integer num, Integer num2) {
        this.a = num;
        this.b = num2;
    }

    public boolean a(int i) {
        Integer num = this.a;
        if (num == null && this.b == null) {
            return true;
        }
        if (num != null && i < num.intValue()) {
            return false;
        }
        Integer num2 = this.b;
        return num2 == null || i <= num2.intValue();
    }

    public String toString() {
        return "VersionRange{min=" + this.a + ", max=" + this.b + '}';
    }
}
