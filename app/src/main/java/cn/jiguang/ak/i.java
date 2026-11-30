package cn.jiguang.ak;

import java.util.Date;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i {
    private final Date a;
    private Date b;
    private final AtomicInteger c;
    private final UUID d;
    private Boolean e;
    private i$a f;
    private Long g;
    private Double h;
    private final String i;
    private String j;
    private final String k;
    private final Object l;

    public i(i$a i_a, Date date, Date date2, int i, UUID uuid, Boolean bool, Long l, Double d, String str, String str2, String str3) {
        this.l = new Object();
        this.f = i_a;
        this.a = date;
        this.b = date2;
        this.c = new AtomicInteger(i);
        this.d = uuid;
        this.e = bool;
        this.g = l;
        this.h = d;
        this.i = str;
        this.j = str2;
        this.k = str3;
    }

    private double b(Date date) {
        return Math.abs(date.getTime() - this.a.getTime()) / 1000.0d;
    }

    private long c(Date date) {
        long time = date.getTime();
        return time < 0 ? Math.abs(time) : time;
    }

    public void a(Date date) {
        synchronized (this.l) {
            try {
                this.e = null;
                if (this.f == i$a.Ok) {
                    this.f = i$a.Exited;
                }
                if (date == null) {
                    date = cn.jiguang.av.e.c();
                }
                this.b = date;
                if (date != null) {
                    this.h = Double.valueOf(b(date));
                    this.g = Long.valueOf(c(this.b));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public /* synthetic */ Object clone() {
        return j();
    }

    public int d() {
        return this.c.get();
    }

    public i$a e() {
        return this.f;
    }

    public Long f() {
        return this.g;
    }

    public Double g() {
        return this.h;
    }

    public Date h() {
        Date date = this.b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void i() {
        a(cn.jiguang.av.e.c());
    }

    public i j() {
        return new i(this.f, this.a, this.b, this.c.get(), this.d, this.e, this.g, this.h, this.i, this.j, this.k);
    }

    public Boolean c() {
        return this.e;
    }

    public UUID b() {
        return this.d;
    }

    public i() {
        this(i$a.Ok, cn.jiguang.av.e.c(), cn.jiguang.av.e.c(), 0, UUID.randomUUID(), Boolean.TRUE, null, null, null, null, "production");
    }

    public Date a() {
        Date date = this.a;
        if (date == null) {
            return null;
        }
        return (Date) date.clone();
    }

    public boolean a(i$a i_a, String str, boolean z) {
        boolean z2;
        boolean z3;
        synchronized (this.l) {
            z2 = true;
            if (i_a != null) {
                try {
                    this.f = i_a;
                    z3 = true;
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                z3 = false;
            }
            if (str != null) {
                this.j = str;
                z3 = true;
            }
            if (z) {
                this.c.addAndGet(1);
            } else {
                z2 = z3;
            }
            if (z2) {
                this.e = null;
                Date dateC = cn.jiguang.av.e.c();
                this.b = dateC;
                if (dateC != null) {
                    this.g = Long.valueOf(c(dateC));
                }
            }
        }
        return z2;
    }
}
