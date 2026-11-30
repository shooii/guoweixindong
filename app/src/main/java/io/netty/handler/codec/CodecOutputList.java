package io.netty.handler.codec;

import defpackage.he;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.ObjectUtil;
import java.util.AbstractList;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
final class CodecOutputList extends AbstractList<Object> implements RandomAccess {
    private Object[] array;
    private boolean insertSinceRecycled;
    private final CodecOutputList$CodecOutputListRecycler recycler;
    private int size;
    private static final CodecOutputList$CodecOutputListRecycler NOOP_RECYCLER = new CodecOutputList$1();
    private static final FastThreadLocal<CodecOutputList$CodecOutputLists> CODEC_OUTPUT_LISTS_POOL = new CodecOutputList$2();

    private CodecOutputList(CodecOutputList$CodecOutputListRecycler codecOutputList$CodecOutputListRecycler, int i) {
        this.recycler = codecOutputList$CodecOutputListRecycler;
        this.array = new Object[i];
    }

    public static /* synthetic */ CodecOutputList$CodecOutputListRecycler access$100() {
        return NOOP_RECYCLER;
    }

    private void checkIndex(int i) {
        if (i < this.size) {
            return;
        }
        he.a("expected: index < (", this.size, "),but actual is (", this.size, ")");
    }

    private void expandArray() {
        Object[] objArr = this.array;
        int length = objArr.length << 1;
        if (length < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr2 = new Object[length];
        System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        this.array = objArr2;
    }

    private void insert(int i, Object obj) {
        this.array[i] = obj;
        this.insertSinceRecycled = true;
    }

    public static CodecOutputList newInstance() {
        return CODEC_OUTPUT_LISTS_POOL.get().getOrCreate();
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        ObjectUtil.checkNotNull(obj, "element");
        checkIndex(i);
        if (this.size == this.array.length) {
            expandArray();
        }
        int i2 = this.size;
        if (i != i2) {
            Object[] objArr = this.array;
            System.arraycopy(objArr, i, objArr, i + 1, i2 - i);
        }
        insert(i, obj);
        this.size++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.size = 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        checkIndex(i);
        return this.array[i];
    }

    public Object getUnsafe(int i) {
        return this.array[i];
    }

    public boolean insertSinceRecycled() {
        return this.insertSinceRecycled;
    }

    public void recycle() {
        for (int i = 0; i < this.size; i++) {
            this.array[i] = null;
        }
        this.size = 0;
        this.insertSinceRecycled = false;
        this.recycler.recycle(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int i) {
        checkIndex(i);
        Object[] objArr = this.array;
        Object obj = objArr[i];
        int i2 = (this.size - i) - 1;
        if (i2 > 0) {
            System.arraycopy(objArr, i + 1, objArr, i, i2);
        }
        Object[] objArr2 = this.array;
        int i3 = this.size - 1;
        this.size = i3;
        objArr2[i3] = null;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        ObjectUtil.checkNotNull(obj, "element");
        checkIndex(i);
        Object obj2 = this.array[i];
        insert(i, obj);
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    public /* synthetic */ CodecOutputList(CodecOutputList$CodecOutputListRecycler codecOutputList$CodecOutputListRecycler, int i, CodecOutputList$1 codecOutputList$1) {
        this(codecOutputList$CodecOutputListRecycler, i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        ObjectUtil.checkNotNull(obj, "element");
        try {
            insert(this.size, obj);
        } catch (IndexOutOfBoundsException unused) {
            expandArray();
            insert(this.size, obj);
        }
        this.size++;
        return true;
    }
}
