package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mz3 implements nd1 {
    public static final sd1 l = new lz3();
    public final pz4 a;
    public final SparseArray b;
    public final op3 c;
    public final kz3 d;
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public jz3 i;
    public pd1 j;
    public boolean k;

    public mz3(pz4 pz4Var) {
        this.a = pz4Var;
        this.c = new op3(4096);
        this.b = new SparseArray();
        this.d = new kz3();
    }

    public static /* synthetic */ nd1[] g() {
        return new nd1[]{new mz3()};
    }

    @Override // defpackage.nd1
    public void a(long j, long j2) {
        boolean z = this.a.f() == -9223372036854775807L;
        if (!z) {
            long jD = this.a.d();
            z = (jD == -9223372036854775807L || jD == 0 || jD == j2) ? false : true;
        }
        if (z) {
            this.a.i(j2);
        }
        jz3 jz3Var = this.i;
        if (jz3Var != null) {
            jz3Var.h(j2);
        }
        for (int i = 0; i < this.b.size(); i++) {
            ((mz3$a) this.b.valueAt(i)).d();
        }
    }

    @Override // defpackage.nd1
    public int b(od1 od1Var, xv3 xv3Var) {
        x61 fz1Var;
        fw3.n(this.j);
        long jC = od1Var.c();
        if (jC != -1 && !this.d.e()) {
            return this.d.g(od1Var, xv3Var);
        }
        h(jC);
        jz3 jz3Var = this.i;
        if (jz3Var != null && jz3Var.d()) {
            return this.i.c(od1Var, xv3Var);
        }
        od1Var.g();
        long j = jC != -1 ? jC - od1Var.j() : -1L;
        if ((j != -1 && j < 4) || !od1Var.e(this.c.f(), 0, 4, true)) {
            return -1;
        }
        this.c.f0(0);
        int iZ = this.c.z();
        if (iZ == 441) {
            return -1;
        }
        if (iZ == 442) {
            od1Var.o(this.c.f(), 0, 10);
            this.c.f0(9);
            od1Var.m((this.c.Q() & 7) + 14);
            return 0;
        }
        if (iZ == 443) {
            od1Var.o(this.c.f(), 0, 2);
            this.c.f0(0);
            od1Var.m(this.c.Y() + 6);
            return 0;
        }
        if (((iZ & (-256)) >> 8) != 1) {
            od1Var.m(1);
            return 0;
        }
        int i = iZ & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
        mz3$a mz3_a = (mz3$a) this.b.get(i);
        if (!this.e) {
            if (mz3_a == null) {
                if (i == 189) {
                    fz1Var = new q1("video/mp2p");
                    this.f = true;
                    this.h = od1Var.getPosition();
                } else if ((iZ & 224) == 192) {
                    fz1Var = new p23("video/mp2p");
                    this.f = true;
                    this.h = od1Var.getPosition();
                } else if ((iZ & 240) == 224) {
                    fz1Var = new fz1("video/mp2p");
                    this.g = true;
                    this.h = od1Var.getPosition();
                } else {
                    fz1Var = null;
                }
                if (fz1Var != null) {
                    fz1Var.e(this.j, new i45$d(i, 256));
                    mz3_a = new mz3$a(fz1Var, this.a);
                    this.b.put(i, mz3_a);
                }
            }
            if (od1Var.getPosition() > ((this.f && this.g) ? this.h + PlaybackStateCompat.ACTION_PLAY_FROM_URI : PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED)) {
                this.e = true;
                this.j.m();
            }
        }
        od1Var.o(this.c.f(), 0, 2);
        this.c.f0(0);
        int iY = this.c.Y() + 6;
        if (mz3_a == null) {
            od1Var.m(iY);
        } else {
            this.c.b0(iY);
            od1Var.readFully(this.c.f(), 0, iY);
            this.c.f0(6);
            mz3_a.a(this.c);
            op3 op3Var = this.c;
            op3Var.e0(op3Var.b());
        }
        return 0;
    }

    @Override // defpackage.nd1
    public boolean c(od1 od1Var) {
        byte[] bArr = new byte[14];
        od1Var.o(bArr, 0, 14);
        if (442 != (((bArr[0] & Command.INFO_MAX_PACKET_SIZE) << 24) | ((bArr[1] & Command.INFO_MAX_PACKET_SIZE) << 16) | ((bArr[2] & Command.INFO_MAX_PACKET_SIZE) << 8) | (bArr[3] & Command.INFO_MAX_PACKET_SIZE)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        od1Var.k(bArr[13] & 7);
        od1Var.o(bArr, 0, 3);
        return 1 == ((((bArr[0] & Command.INFO_MAX_PACKET_SIZE) << 16) | ((bArr[1] & Command.INFO_MAX_PACKET_SIZE) << 8)) | (bArr[2] & Command.INFO_MAX_PACKET_SIZE));
    }

    @Override // defpackage.nd1
    public void f(pd1 pd1Var) {
        this.j = pd1Var;
    }

    public final void h(long j) {
        if (this.k) {
            return;
        }
        this.k = true;
        if (this.d.c() == -9223372036854775807L) {
            this.j.j(new xd4$b(this.d.c()));
            return;
        }
        jz3 jz3Var = new jz3(this.d.d(), this.d.c(), j);
        this.i = jz3Var;
        this.j.j(jz3Var.b());
    }

    @Override // defpackage.nd1
    public void release() {
    }

    public mz3() {
        this(new pz4(0L));
    }
}
