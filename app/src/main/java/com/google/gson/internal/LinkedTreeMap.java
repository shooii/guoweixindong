package com.google.gson.internal;

import defpackage.lj5;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map$Entry;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class LinkedTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Comparator<Comparable> NATURAL_ORDER = new LinkedTreeMap$1();
    private final boolean allowNullValues;
    private final Comparator<? super K> comparator;

    /* JADX WARN: Incorrect inner types in field signature: Lcom/google/gson/internal/LinkedTreeMap<TK;TV;>.EntrySet; */
    private LinkedTreeMap$EntrySet entrySet;
    final LinkedTreeMap$Node<K, V> header;

    /* JADX WARN: Incorrect inner types in field signature: Lcom/google/gson/internal/LinkedTreeMap<TK;TV;>.KeySet; */
    private LinkedTreeMap$KeySet keySet;
    int modCount;
    LinkedTreeMap$Node<K, V> root;
    int size;

    public LinkedTreeMap(Comparator<? super K> comparator, boolean z) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator == null ? NATURAL_ORDER : comparator;
        this.allowNullValues = z;
        this.header = new LinkedTreeMap$Node<>(z);
    }

    private static boolean equal(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private void rebalance(LinkedTreeMap$Node<K, V> linkedTreeMap$Node, boolean z) {
        while (linkedTreeMap$Node != null) {
            LinkedTreeMap$Node<K, V> linkedTreeMap$Node2 = linkedTreeMap$Node.left;
            LinkedTreeMap$Node<K, V> linkedTreeMap$Node3 = linkedTreeMap$Node.right;
            int i = linkedTreeMap$Node2 != null ? linkedTreeMap$Node2.height : 0;
            int i2 = linkedTreeMap$Node3 != null ? linkedTreeMap$Node3.height : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                LinkedTreeMap$Node<K, V> linkedTreeMap$Node4 = linkedTreeMap$Node3.left;
                LinkedTreeMap$Node<K, V> linkedTreeMap$Node5 = linkedTreeMap$Node3.right;
                int i4 = (linkedTreeMap$Node4 != null ? linkedTreeMap$Node4.height : 0) - (linkedTreeMap$Node5 != null ? linkedTreeMap$Node5.height : 0);
                if (i4 == -1 || (i4 == 0 && !z)) {
                    rotateLeft(linkedTreeMap$Node);
                } else {
                    rotateRight(linkedTreeMap$Node3);
                    rotateLeft(linkedTreeMap$Node);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                LinkedTreeMap$Node<K, V> linkedTreeMap$Node6 = linkedTreeMap$Node2.left;
                LinkedTreeMap$Node<K, V> linkedTreeMap$Node7 = linkedTreeMap$Node2.right;
                int i5 = (linkedTreeMap$Node6 != null ? linkedTreeMap$Node6.height : 0) - (linkedTreeMap$Node7 != null ? linkedTreeMap$Node7.height : 0);
                if (i5 == 1 || (i5 == 0 && !z)) {
                    rotateRight(linkedTreeMap$Node);
                } else {
                    rotateLeft(linkedTreeMap$Node2);
                    rotateRight(linkedTreeMap$Node);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                linkedTreeMap$Node.height = i + 1;
                if (z) {
                    return;
                }
            } else {
                linkedTreeMap$Node.height = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            linkedTreeMap$Node = linkedTreeMap$Node.parent;
        }
    }

    private void replaceInParent(LinkedTreeMap$Node<K, V> linkedTreeMap$Node, LinkedTreeMap$Node<K, V> linkedTreeMap$Node2) {
        LinkedTreeMap$Node<K, V> linkedTreeMap$Node3 = linkedTreeMap$Node.parent;
        linkedTreeMap$Node.parent = null;
        if (linkedTreeMap$Node2 != null) {
            linkedTreeMap$Node2.parent = linkedTreeMap$Node3;
        }
        if (linkedTreeMap$Node3 == null) {
            this.root = linkedTreeMap$Node2;
        } else if (linkedTreeMap$Node3.left == linkedTreeMap$Node) {
            linkedTreeMap$Node3.left = linkedTreeMap$Node2;
        } else {
            linkedTreeMap$Node3.right = linkedTreeMap$Node2;
        }
    }

    private void rotateLeft(LinkedTreeMap$Node<K, V> linkedTreeMap$Node) {
        LinkedTreeMap$Node<K, V> linkedTreeMap$Node2 = linkedTreeMap$Node.left;
        LinkedTreeMap$Node<K, V> linkedTreeMap$Node3 = linkedTreeMap$Node.right;
        LinkedTreeMap$Node<K, V> linkedTreeMap$Node4 = linkedTreeMap$Node3.left;
        LinkedTreeMap$Node<K, V> linkedTreeMap$Node5 = linkedTreeMap$Node3.right;
        linkedTreeMap$Node.right = linkedTreeMap$Node4;
        if (linkedTreeMap$Node4 != null) {
            linkedTreeMap$Node4.parent = linkedTreeMap$Node;
        }
        replaceInParent(linkedTreeMap$Node, linkedTreeMap$Node3);
        linkedTreeMap$Node3.left = linkedTreeMap$Node;
        linkedTreeMap$Node.parent = linkedTreeMap$Node3;
        int iMax = Math.max(linkedTreeMap$Node2 != null ? linkedTreeMap$Node2.height : 0, linkedTreeMap$Node4 != null ? linkedTreeMap$Node4.height : 0) + 1;
        linkedTreeMap$Node.height = iMax;
        linkedTreeMap$Node3.height = Math.max(iMax, linkedTreeMap$Node5 != null ? linkedTreeMap$Node5.height : 0) + 1;
    }

    private void rotateRight(LinkedTreeMap$Node<K, V> linkedTreeMap$Node) {
        LinkedTreeMap$Node<K, V> linkedTreeMap$Node2 = linkedTreeMap$Node.left;
        LinkedTreeMap$Node<K, V> linkedTreeMap$Node3 = linkedTreeMap$Node.right;
        LinkedTreeMap$Node<K, V> linkedTreeMap$Node4 = linkedTreeMap$Node2.left;
        LinkedTreeMap$Node<K, V> linkedTreeMap$Node5 = linkedTreeMap$Node2.right;
        linkedTreeMap$Node.left = linkedTreeMap$Node5;
        if (linkedTreeMap$Node5 != null) {
            linkedTreeMap$Node5.parent = linkedTreeMap$Node;
        }
        replaceInParent(linkedTreeMap$Node, linkedTreeMap$Node2);
        linkedTreeMap$Node2.right = linkedTreeMap$Node;
        linkedTreeMap$Node.parent = linkedTreeMap$Node2;
        int iMax = Math.max(linkedTreeMap$Node3 != null ? linkedTreeMap$Node3.height : 0, linkedTreeMap$Node5 != null ? linkedTreeMap$Node5.height : 0) + 1;
        linkedTreeMap$Node.height = iMax;
        linkedTreeMap$Node2.height = Math.max(iMax, linkedTreeMap$Node4 != null ? linkedTreeMap$Node4.height : 0) + 1;
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.root = null;
        this.size = 0;
        this.modCount++;
        LinkedTreeMap$Node<K, V> linkedTreeMap$Node = this.header;
        linkedTreeMap$Node.prev = linkedTreeMap$Node;
        linkedTreeMap$Node.next = linkedTreeMap$Node;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return findByObject(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map$Entry<K, V>> entrySet() {
        LinkedTreeMap$EntrySet linkedTreeMap$EntrySet = this.entrySet;
        if (linkedTreeMap$EntrySet != null) {
            return linkedTreeMap$EntrySet;
        }
        LinkedTreeMap$EntrySet linkedTreeMap$EntrySet2 = new LinkedTreeMap$EntrySet(this);
        this.entrySet = linkedTreeMap$EntrySet2;
        return linkedTreeMap$EntrySet2;
    }

    public LinkedTreeMap$Node<K, V> find(K k, boolean z) {
        int iCompareTo;
        LinkedTreeMap$Node<K, V> linkedTreeMap$Node;
        Comparator<? super K> comparator = this.comparator;
        LinkedTreeMap$Node<K, V> linkedTreeMap$Node2 = this.root;
        if (linkedTreeMap$Node2 != null) {
            Comparable comparable = comparator == NATURAL_ORDER ? (Comparable) k : null;
            while (true) {
                K k2 = linkedTreeMap$Node2.key;
                iCompareTo = comparable != null ? comparable.compareTo(k2) : comparator.compare(k, k2);
                if (iCompareTo == 0) {
                    return linkedTreeMap$Node2;
                }
                LinkedTreeMap$Node<K, V> linkedTreeMap$Node3 = iCompareTo < 0 ? linkedTreeMap$Node2.left : linkedTreeMap$Node2.right;
                if (linkedTreeMap$Node3 == null) {
                    break;
                }
                linkedTreeMap$Node2 = linkedTreeMap$Node3;
            }
        } else {
            iCompareTo = 0;
        }
        LinkedTreeMap$Node<K, V> linkedTreeMap$Node4 = linkedTreeMap$Node2;
        if (!z) {
            return null;
        }
        LinkedTreeMap$Node<K, V> linkedTreeMap$Node5 = this.header;
        if (linkedTreeMap$Node4 != null) {
            linkedTreeMap$Node = new LinkedTreeMap$Node<>(this.allowNullValues, linkedTreeMap$Node4, k, linkedTreeMap$Node5, linkedTreeMap$Node5.prev);
            if (iCompareTo < 0) {
                linkedTreeMap$Node4.left = linkedTreeMap$Node;
            } else {
                linkedTreeMap$Node4.right = linkedTreeMap$Node;
            }
            rebalance(linkedTreeMap$Node4, true);
        } else {
            if (comparator == NATURAL_ORDER && !(k instanceof Comparable)) {
                throw new ClassCastException(k.getClass().getName().concat(" is not Comparable"));
            }
            linkedTreeMap$Node = new LinkedTreeMap$Node<>(this.allowNullValues, linkedTreeMap$Node4, k, linkedTreeMap$Node5, linkedTreeMap$Node5.prev);
            this.root = linkedTreeMap$Node;
        }
        this.size++;
        this.modCount++;
        return linkedTreeMap$Node;
    }

    public LinkedTreeMap$Node<K, V> findByEntry(Map$Entry<?, ?> map$Entry) {
        LinkedTreeMap$Node<K, V> linkedTreeMap$NodeFindByObject = findByObject(map$Entry.getKey());
        if (linkedTreeMap$NodeFindByObject == null || !equal(linkedTreeMap$NodeFindByObject.value, map$Entry.getValue())) {
            return null;
        }
        return linkedTreeMap$NodeFindByObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LinkedTreeMap$Node<K, V> findByObject(Object obj) {
        if (obj != 0) {
            try {
                return find(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        LinkedTreeMap$Node<K, V> linkedTreeMap$NodeFindByObject = findByObject(obj);
        if (linkedTreeMap$NodeFindByObject != null) {
            return linkedTreeMap$NodeFindByObject.value;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedTreeMap$KeySet linkedTreeMap$KeySet = this.keySet;
        if (linkedTreeMap$KeySet != null) {
            return linkedTreeMap$KeySet;
        }
        LinkedTreeMap$KeySet linkedTreeMap$KeySet2 = new LinkedTreeMap$KeySet(this);
        this.keySet = linkedTreeMap$KeySet2;
        return linkedTreeMap$KeySet2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (k == null) {
            lj5.a("key == null");
            return null;
        }
        if (v == null && !this.allowNullValues) {
            lj5.a("value == null");
            return null;
        }
        LinkedTreeMap$Node<K, V> linkedTreeMap$NodeFind = find(k, true);
        V v2 = linkedTreeMap$NodeFind.value;
        linkedTreeMap$NodeFind.value = v;
        return v2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        LinkedTreeMap$Node<K, V> linkedTreeMap$NodeRemoveInternalByKey = removeInternalByKey(obj);
        if (linkedTreeMap$NodeRemoveInternalByKey != null) {
            return linkedTreeMap$NodeRemoveInternalByKey.value;
        }
        return null;
    }

    public void removeInternal(LinkedTreeMap$Node<K, V> linkedTreeMap$Node, boolean z) {
        int i;
        if (z) {
            LinkedTreeMap$Node<K, V> linkedTreeMap$Node2 = linkedTreeMap$Node.prev;
            linkedTreeMap$Node2.next = linkedTreeMap$Node.next;
            linkedTreeMap$Node.next.prev = linkedTreeMap$Node2;
        }
        LinkedTreeMap$Node<K, V> linkedTreeMap$Node3 = linkedTreeMap$Node.left;
        LinkedTreeMap$Node<K, V> linkedTreeMap$Node4 = linkedTreeMap$Node.right;
        LinkedTreeMap$Node<K, V> linkedTreeMap$Node5 = linkedTreeMap$Node.parent;
        int i2 = 0;
        if (linkedTreeMap$Node3 == null || linkedTreeMap$Node4 == null) {
            if (linkedTreeMap$Node3 != null) {
                replaceInParent(linkedTreeMap$Node, linkedTreeMap$Node3);
                linkedTreeMap$Node.left = null;
            } else if (linkedTreeMap$Node4 != null) {
                replaceInParent(linkedTreeMap$Node, linkedTreeMap$Node4);
                linkedTreeMap$Node.right = null;
            } else {
                replaceInParent(linkedTreeMap$Node, null);
            }
            rebalance(linkedTreeMap$Node5, false);
            this.size--;
            this.modCount++;
            return;
        }
        LinkedTreeMap$Node<K, V> linkedTreeMap$NodeLast = linkedTreeMap$Node3.height > linkedTreeMap$Node4.height ? linkedTreeMap$Node3.last() : linkedTreeMap$Node4.first();
        removeInternal(linkedTreeMap$NodeLast, false);
        LinkedTreeMap$Node<K, V> linkedTreeMap$Node6 = linkedTreeMap$Node.left;
        if (linkedTreeMap$Node6 != null) {
            i = linkedTreeMap$Node6.height;
            linkedTreeMap$NodeLast.left = linkedTreeMap$Node6;
            linkedTreeMap$Node6.parent = linkedTreeMap$NodeLast;
            linkedTreeMap$Node.left = null;
        } else {
            i = 0;
        }
        LinkedTreeMap$Node<K, V> linkedTreeMap$Node7 = linkedTreeMap$Node.right;
        if (linkedTreeMap$Node7 != null) {
            i2 = linkedTreeMap$Node7.height;
            linkedTreeMap$NodeLast.right = linkedTreeMap$Node7;
            linkedTreeMap$Node7.parent = linkedTreeMap$NodeLast;
            linkedTreeMap$Node.right = null;
        }
        linkedTreeMap$NodeLast.height = Math.max(i, i2) + 1;
        replaceInParent(linkedTreeMap$Node, linkedTreeMap$NodeLast);
    }

    public LinkedTreeMap$Node<K, V> removeInternalByKey(Object obj) {
        LinkedTreeMap$Node<K, V> linkedTreeMap$NodeFindByObject = findByObject(obj);
        if (linkedTreeMap$NodeFindByObject != null) {
            removeInternal(linkedTreeMap$NodeFindByObject, true);
        }
        return linkedTreeMap$NodeFindByObject;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public LinkedTreeMap(boolean z) {
        this(NATURAL_ORDER, z);
    }

    public LinkedTreeMap() {
        this(NATURAL_ORDER, true);
    }
}
