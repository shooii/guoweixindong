package com.amap.api.mapcore2d;

import android.graphics.Bitmap;
import android.graphics.Bitmap$Config;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class ba {
    protected final ba$a[] a;
    protected final int b;
    protected final int c;
    protected final ba$a[] d;
    private boolean e;
    private long f;
    private an g;
    private Paint h = null;
    private Path i = null;

    public ba(int i, int i2, boolean z, long j, an anVar) {
        this.b = i;
        this.c = i2;
        this.g = anVar;
        this.e = z;
        this.f = j * 1000000;
        if (i > 0) {
            this.a = new ba$a[i];
            this.d = new ba$a[i2];
        } else {
            this.a = null;
            this.d = null;
        }
    }

    private long d() {
        return System.nanoTime();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001b A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:18:0x001d A[Catch: all -> 0x0015, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0015, blocks: (B:11:0x0010, B:18:0x001d, B:22:0x0023, B:24:0x0028, B:26:0x002c, B:28:0x0032, B:29:0x0041, B:31:0x0049, B:38:0x0063, B:46:0x0081, B:47:0x009c, B:49:0x00a4, B:54:0x00ac, B:56:0x00ba, B:44:0x0078, B:35:0x0058, B:41:0x006d), top: B:71:0x0010, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0021 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:22:0x0023 A[Catch: all -> 0x0015, TRY_ENTER, TryCatch #2 {all -> 0x0015, blocks: (B:11:0x0010, B:18:0x001d, B:22:0x0023, B:24:0x0028, B:26:0x002c, B:28:0x0032, B:29:0x0041, B:31:0x0049, B:38:0x0063, B:46:0x0081, B:47:0x009c, B:49:0x00a4, B:54:0x00ac, B:56:0x00ba, B:44:0x0078, B:35:0x0058, B:41:0x006d), top: B:71:0x0010, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0049 A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #2 {all -> 0x0015, blocks: (B:11:0x0010, B:18:0x001d, B:22:0x0023, B:24:0x0028, B:26:0x002c, B:28:0x0032, B:29:0x0041, B:31:0x0049, B:38:0x0063, B:46:0x0081, B:47:0x009c, B:49:0x00a4, B:54:0x00ac, B:56:0x00ba, B:44:0x0078, B:35:0x0058, B:41:0x006d), top: B:71:0x0010, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0081 A[Catch: all -> 0x0015, TryCatch #2 {all -> 0x0015, blocks: (B:11:0x0010, B:18:0x001d, B:22:0x0023, B:24:0x0028, B:26:0x002c, B:28:0x0032, B:29:0x0041, B:31:0x0049, B:38:0x0063, B:46:0x0081, B:47:0x009c, B:49:0x00a4, B:54:0x00ac, B:56:0x00ba, B:44:0x0078, B:35:0x0058, B:41:0x006d), top: B:71:0x0010, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a4 A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #2 {all -> 0x0015, blocks: (B:11:0x0010, B:18:0x001d, B:22:0x0023, B:24:0x0028, B:26:0x002c, B:28:0x0032, B:29:0x0041, B:31:0x0049, B:38:0x0063, B:46:0x0081, B:47:0x009c, B:49:0x00a4, B:54:0x00ac, B:56:0x00ba, B:44:0x0078, B:35:0x0058, B:41:0x006d), top: B:71:0x0010, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ac A[Catch: all -> 0x0015, TRY_ENTER, TryCatch #2 {all -> 0x0015, blocks: (B:11:0x0010, B:18:0x001d, B:22:0x0023, B:24:0x0028, B:26:0x002c, B:28:0x0032, B:29:0x0041, B:31:0x0049, B:38:0x0063, B:46:0x0081, B:47:0x009c, B:49:0x00a4, B:54:0x00ac, B:56:0x00ba, B:44:0x0078, B:35:0x0058, B:41:0x006d), top: B:71:0x0010, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ba A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #2 {all -> 0x0015, blocks: (B:11:0x0010, B:18:0x001d, B:22:0x0023, B:24:0x0028, B:26:0x002c, B:28:0x0032, B:29:0x0041, B:31:0x0049, B:38:0x0063, B:46:0x0081, B:47:0x009c, B:49:0x00a4, B:54:0x00ac, B:56:0x00ba, B:44:0x0078, B:35:0x0058, B:41:0x006d), top: B:71:0x0010, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:16:0x001b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x0021, please report this as an issue */
    public synchronized int a(byte[] bArr, byte[] bArr2, boolean z, List<bx> list, String str) {
        int iB;
        ba$a[] ba_aArr;
        ba$a ba_a;
        ba$a[] ba_aArr2;
        List<bx> list2;
        ba$a ba_a2;
        Bitmap bitmap;
        int i = -1;
        if (bArr == null && bArr2 == null && list == null) {
            return -1;
        }
        try {
            iB = b();
            if (iB < 0) {
                try {
                    iB = a();
                    if (iB < 0) {
                        return -1;
                    }
                    ba_aArr = this.a;
                    if (ba_aArr == null) {
                        return -1;
                    }
                    ba_a = ba_aArr[iB];
                    if (ba_a != null && (bitmap = ba_a.a) != null && !bitmap.isRecycled()) {
                        this.a[iB].a.recycle();
                        this.a[iB].a = null;
                    }
                    ba_aArr2 = this.a;
                    list2 = ba_aArr2[iB].g;
                    if (list2 != null) {
                        list2.clear();
                        ba_aArr2 = this.a;
                        ba_aArr2[iB].g = null;
                    }
                    try {
                        if (!z && bArr != null) {
                            try {
                                ba_aArr2[iB].a = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                            } catch (Throwable th) {
                                cm.a(th, "BitmapManager", "setBitmapData");
                            }
                            if (list != null) {
                                ba$a ba_a3 = this.a[iB];
                                int i2 = this.g.a.a;
                                ba_a3.a = Bitmap.createBitmap(i2, i2, Bitmap$Config.ARGB_4444);
                                a(this.a[iB].a, list);
                            }
                            ba_a2 = this.a[iB];
                            if (ba_a2.a != null) {
                            }
                            if (ba_a2 != null) {
                                ba_a2.c = true;
                                ba_a2.b = str;
                                ba_a2.d = d();
                                if (this.e) {
                                    this.a[iB].f = d();
                                }
                            }
                        } else if (bArr2 != null) {
                            try {
                                ba_aArr2[iB].a = BitmapFactory.decodeByteArray(bArr2, 0, bArr2.length);
                            } catch (Throwable th2) {
                                cm.a(th2, "BitmapManager", "setBitmapData");
                            }
                            if (list != null) {
                                ba$a ba_a4 = this.a[iB];
                                int i3 = this.g.a.a;
                                ba_a4.a = Bitmap.createBitmap(i3, i3, Bitmap$Config.ARGB_4444);
                                a(this.a[iB].a, list);
                            }
                            ba_a2 = this.a[iB];
                            if (ba_a2.a != null && ba_a2.g == null) {
                                return -1;
                            }
                            if (ba_a2 != null) {
                                ba_a2.c = true;
                                ba_a2.b = str;
                                ba_a2.d = d();
                                if (this.e) {
                                    this.a[iB].f = d();
                                }
                            }
                        } else {
                            if (list != null) {
                                ba$a ba_a5 = this.a[iB];
                                int i4 = this.g.a.a;
                                ba_a5.a = Bitmap.createBitmap(i4, i4, Bitmap$Config.ARGB_4444);
                                a(this.a[iB].a, list);
                            }
                            ba_a2 = this.a[iB];
                            if (ba_a2.a != null) {
                            }
                            if (ba_a2 != null) {
                                ba_a2.c = true;
                                ba_a2.b = str;
                                ba_a2.d = d();
                                if (this.e) {
                                    this.a[iB].f = d();
                                }
                            }
                        }
                    } catch (OutOfMemoryError unused) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    i = iB;
                    cm.a(th, "BitmapManager", "setBitmapData");
                    iB = i;
                }
            } else {
                if (iB < 0) {
                    return -1;
                }
                ba_aArr = this.a;
                if (ba_aArr == null) {
                    return -1;
                }
                ba_a = ba_aArr[iB];
                if (ba_a != null) {
                    this.a[iB].a.recycle();
                    this.a[iB].a = null;
                }
                ba_aArr2 = this.a;
                list2 = ba_aArr2[iB].g;
                if (list2 != null) {
                    list2.clear();
                    ba_aArr2 = this.a;
                    ba_aArr2[iB].g = null;
                }
                if (!z) {
                    if (bArr2 != null) {
                        ba_aArr2[iB].a = BitmapFactory.decodeByteArray(bArr2, 0, bArr2.length);
                        if (list != null) {
                            ba$a ba_a6 = this.a[iB];
                            int i5 = this.g.a.a;
                            ba_a6.a = Bitmap.createBitmap(i5, i5, Bitmap$Config.ARGB_4444);
                            a(this.a[iB].a, list);
                        }
                        ba_a2 = this.a[iB];
                        if (ba_a2.a != null) {
                        }
                        if (ba_a2 != null) {
                            ba_a2.c = true;
                            ba_a2.b = str;
                            ba_a2.d = d();
                            if (this.e) {
                                this.a[iB].f = d();
                            }
                        }
                    } else {
                        if (list != null) {
                            ba$a ba_a7 = this.a[iB];
                            int i6 = this.g.a.a;
                            ba_a7.a = Bitmap.createBitmap(i6, i6, Bitmap$Config.ARGB_4444);
                            a(this.a[iB].a, list);
                        }
                        ba_a2 = this.a[iB];
                        if (ba_a2.a != null) {
                        }
                        if (ba_a2 != null) {
                            ba_a2.c = true;
                            ba_a2.b = str;
                            ba_a2.d = d();
                            if (this.e) {
                                this.a[iB].f = d();
                            }
                        }
                    }
                } else if (bArr2 != null) {
                    ba_aArr2[iB].a = BitmapFactory.decodeByteArray(bArr2, 0, bArr2.length);
                    if (list != null) {
                        ba$a ba_a8 = this.a[iB];
                        int i7 = this.g.a.a;
                        ba_a8.a = Bitmap.createBitmap(i7, i7, Bitmap$Config.ARGB_4444);
                        a(this.a[iB].a, list);
                    }
                    ba_a2 = this.a[iB];
                    if (ba_a2.a != null) {
                    }
                    if (ba_a2 != null) {
                        ba_a2.c = true;
                        ba_a2.b = str;
                        ba_a2.d = d();
                        if (this.e) {
                            this.a[iB].f = d();
                        }
                    }
                } else {
                    if (list != null) {
                        ba$a ba_a9 = this.a[iB];
                        int i8 = this.g.a.a;
                        ba_a9.a = Bitmap.createBitmap(i8, i8, Bitmap$Config.ARGB_4444);
                        a(this.a[iB].a, list);
                    }
                    ba_a2 = this.a[iB];
                    if (ba_a2.a != null) {
                    }
                    if (ba_a2 != null) {
                        ba_a2.c = true;
                        ba_a2.b = str;
                        ba_a2.d = d();
                        if (this.e) {
                            this.a[iB].f = d();
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
        return iB;
    }

    public int b() {
        int i = -1;
        for (int i2 = 0; i2 < this.b; i2++) {
            ba$a[] ba_aArr = this.a;
            ba$a ba_a = ba_aArr[i2];
            if (ba_a == null) {
                ba_aArr[i2] = new ba$a(this);
                this.a[i2].e = i2;
                return i2;
            }
            if (!ba_a.c && i < 0) {
                i = i2;
            }
        }
        return i;
    }

    public void c() {
        for (int i = 0; i < this.b; i++) {
            ba$a ba_a = this.a[i];
            if (ba_a != null) {
                Bitmap bitmap = ba_a.a;
                if (bitmap != null && !bitmap.isRecycled()) {
                    this.a[i].a.recycle();
                }
                this.a[i].a = null;
            }
        }
    }

    public static /* synthetic */ Path b(ba baVar) {
        return baVar.i;
    }

    public static /* synthetic */ Paint a(ba baVar, Paint paint) {
        baVar.h = paint;
        return paint;
    }

    public static /* synthetic */ Path a(ba baVar, Path path) {
        baVar.i = path;
        return path;
    }

    public int a(String str) {
        String str2;
        if (str != null && !str.equals("")) {
            for (int i = 0; i < this.b; i++) {
                ba$a ba_a = this.a[i];
                if (ba_a != null && (str2 = ba_a.b) != null && str2.equals(str)) {
                    ba$a[] ba_aArr = this.a;
                    if (!ba_aArr[i].c) {
                        return -1;
                    }
                    if (this.e) {
                        long jD = d();
                        ba_aArr = this.a;
                        ba$a ba_a2 = ba_aArr[i];
                        if (jD - ba_a2.f > this.f) {
                            ba_a2.c = false;
                            return -1;
                        }
                    }
                    ba$a ba_a3 = ba_aArr[i];
                    if (ba_a3.a == null) {
                        return -1;
                    }
                    ba_a3.d = d();
                    return i;
                }
            }
        }
        return -1;
    }

    public Bitmap a(int i) {
        ba$a ba_a;
        if (i < 0 || i >= this.b || (ba_a = this.a[i]) == null) {
            return null;
        }
        return ba_a.a;
    }

    public static /* synthetic */ Paint a(ba baVar) {
        return baVar.h;
    }

    public int a() {
        for (int i = 0; i < this.c; i++) {
            this.d[i] = null;
        }
        for (int i2 = 0; i2 < this.b; i2++) {
            ba$a ba_a = this.a[i2];
            for (int i3 = 0; i3 < this.c; i3++) {
                ba$a[] ba_aArr = this.d;
                ba$a ba_a2 = ba_aArr[i3];
                if (ba_a2 == null) {
                    ba_aArr[i3] = ba_a;
                    break;
                }
                if (ba_a2.d > ba_a.d) {
                    ba_aArr[i3] = ba_a;
                    ba_a = ba_a2;
                }
            }
        }
        int i4 = -1;
        for (int i5 = 0; i5 < this.c; i5++) {
            ba$a ba_a3 = this.d[i5];
            if (ba_a3 != null) {
                ba_a3.c = false;
                if (i4 < 0) {
                    i4 = ba_a3.e;
                }
            }
        }
        return i4;
    }

    private void a(Bitmap bitmap, List<bx> list) {
        ba$1 ba_1 = new ba$1(this, list);
        i iVar = new i(null);
        iVar.a(bitmap);
        iVar.a(ba_1);
    }
}
