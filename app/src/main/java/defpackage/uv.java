package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.common.collect.v;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map$Entry;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class uv {
    public final HashMap a;
    public final SparseArray b;
    public final SparseBooleanArray c;
    public final SparseBooleanArray d;
    public uv$c e;
    public uv$c f;

    public uv(yn0 yn0Var, File file, byte[] bArr, boolean z, boolean z2) {
        fw3.s((yn0Var == null && file == null) ? false : true);
        this.a = new HashMap();
        this.b = new SparseArray();
        this.c = new SparseBooleanArray();
        this.d = new SparseBooleanArray();
        uv$a uv_a = yn0Var != null ? new uv$a(yn0Var) : null;
        uv$b uv_b = file != null ? new uv$b(new File(file, "cached_content_index.exi"), bArr, z) : null;
        if (uv_a == null || (uv_b != null && z2)) {
            this.e = (uv$c) f85.h(uv_b);
            this.f = uv_a;
        } else {
            this.e = uv_a;
            this.f = uv_b;
        }
    }

    public static /* synthetic */ us0 a(DataInputStream dataInputStream) {
        return o(dataInputStream);
    }

    public static /* synthetic */ void b(us0 us0Var, DataOutputStream dataOutputStream) throws IOException {
        r(us0Var, dataOutputStream);
    }

    public static int j(SparseArray sparseArray) {
        int size = sparseArray.size();
        int i = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt >= 0) {
            return iKeyAt;
        }
        while (i < size && i == sparseArray.keyAt(i)) {
            i++;
        }
        return i;
    }

    public static boolean m(String str) {
        return str.startsWith("cached_content_index.exi");
    }

    public static us0 o(DataInputStream dataInputStream) throws IOException {
        int i = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            String utf = dataInputStream.readUTF();
            int i3 = dataInputStream.readInt();
            if (i3 < 0) {
                hi5.a("Invalid value size: ", i3);
                return null;
            }
            int iMin = Math.min(i3, 10485760);
            byte[] bArrCopyOf = f85.f;
            int i4 = 0;
            while (i4 != i3) {
                int i5 = i4 + iMin;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i5);
                dataInputStream.readFully(bArrCopyOf, i4, iMin);
                iMin = Math.min(i3 - i5, 10485760);
                i4 = i5;
            }
            map.put(utf, bArrCopyOf);
        }
        return new us0(map);
    }

    public static void r(us0 us0Var, DataOutputStream dataOutputStream) throws IOException {
        Set<Map$Entry> setG = us0Var.g();
        dataOutputStream.writeInt(setG.size());
        for (Map$Entry map$Entry : setG) {
            dataOutputStream.writeUTF((String) map$Entry.getKey());
            byte[] bArr = (byte[]) map$Entry.getValue();
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
        }
    }

    public final tv c(String str) {
        int iJ = j(this.b);
        tv tvVar = new tv(iJ, str);
        this.a.put(str, tvVar);
        this.b.put(iJ, str);
        this.d.put(iJ, true);
        this.e.a(tvVar);
        return tvVar;
    }

    public void d(String str, jk0 jk0Var) {
        tv tvVarK = k(str);
        if (tvVarK.b(jk0Var)) {
            this.e.a(tvVarK);
        }
    }

    public int e(String str) {
        return k(str).a;
    }

    public tv f(String str) {
        return (tv) this.a.get(str);
    }

    public Collection g() {
        return Collections.unmodifiableCollection(this.a.values());
    }

    public ik0 h(String str) {
        tv tvVarF = f(str);
        return tvVarF != null ? tvVarF.c() : us0.c;
    }

    public String i(int i) {
        return (String) this.b.get(i);
    }

    public tv k(String str) {
        tv tvVar = (tv) this.a.get(str);
        return tvVar == null ? c(str) : tvVar;
    }

    public void l(long j) {
        uv$c uv_c;
        this.e.d(j);
        uv$c uv_c2 = this.f;
        if (uv_c2 != null) {
            uv_c2.d(j);
        }
        if (this.e.b() || (uv_c = this.f) == null || !uv_c.b()) {
            this.e.g(this.a, this.b);
        } else {
            this.f.g(this.a, this.b);
            this.e.e(this.a);
        }
        uv$c uv_c3 = this.f;
        if (uv_c3 != null) {
            uv_c3.delete();
            this.f = null;
        }
    }

    public void n(String str) {
        tv tvVar = (tv) this.a.get(str);
        if (tvVar != null && tvVar.f() && tvVar.h()) {
            this.a.remove(str);
            int i = tvVar.a;
            boolean z = this.d.get(i);
            this.e.f(tvVar, z);
            SparseArray sparseArray = this.b;
            if (z) {
                sparseArray.remove(i);
                this.d.delete(i);
            } else {
                sparseArray.put(i, null);
                this.c.put(i, true);
            }
        }
    }

    public void p() {
        e65 it = v.copyOf(this.a.keySet()).iterator();
        while (it.hasNext()) {
            n((String) it.next());
        }
    }

    public void q() {
        this.e.c(this.a);
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            this.b.remove(this.c.keyAt(i));
        }
        this.c.clear();
        this.d.clear();
    }
}
