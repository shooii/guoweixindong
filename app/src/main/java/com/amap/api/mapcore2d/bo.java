package com.amap.api.mapcore2d;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Semaphore;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class bo<T> {
    protected LinkedList<T> a = new LinkedList<>();
    protected final Semaphore b = new Semaphore(0, false);
    protected boolean c = true;

    public ArrayList<T> a(int i, boolean z) {
        LinkedList<T> linkedList = this.a;
        ArrayList<T> arrayListB = null;
        if (linkedList != null && linkedList.size() != 0) {
            try {
                this.b.acquire();
            } catch (InterruptedException unused) {
            }
            try {
                if (this.c) {
                    arrayListB = b(i, z);
                }
            } catch (Throwable unused2) {
            }
            this.b.release();
        }
        return arrayListB;
    }

    public synchronized ArrayList<T> b(int i, boolean z) {
        LinkedList<T> linkedList = this.a;
        if (linkedList == null) {
            return null;
        }
        int size = linkedList.size();
        if (i > size) {
            i = size;
        }
        ArrayList<T> arrayList = new ArrayList<>(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(this.a.get(0));
            this.a.removeFirst();
        }
        return arrayList;
    }

    public synchronized void a(List<T> list, boolean z) {
        LinkedList<T> linkedList = this.a;
        if (linkedList == null) {
            return;
        }
        if (z) {
            try {
                linkedList.clear();
            } catch (Throwable unused) {
            }
        }
        if (list != null) {
            this.a.addAll(list);
        }
        this.b.release();
    }

    public void a() {
        this.c = false;
        this.b.release(100);
    }

    public void b() {
        LinkedList<T> linkedList = this.a;
        if (linkedList == null) {
            return;
        }
        linkedList.clear();
    }
}
