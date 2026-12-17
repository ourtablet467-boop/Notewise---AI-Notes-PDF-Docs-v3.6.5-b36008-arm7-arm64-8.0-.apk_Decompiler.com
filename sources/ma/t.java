package ma;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class t implements Map, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final t f29057h = new t(null, new Object[0], 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient q f29058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient r f29059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient s f29060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object f29061e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient Object[] f29062f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f29063g;

    public t(Object obj, Object[] objArr, int i11) {
        this.f29061e = obj;
        this.f29062f = objArr;
        this.f29063g = i11;
    }

    public static t a(Collection collection) {
        int size;
        Object[] objArr;
        int length;
        int size2;
        boolean z5 = collection instanceof Collection;
        b3.i1 i1Var = new b3.i1(z5 ? collection.size() : 4, 12);
        if (z5 && (size2 = (size = collection.size()) + size) > (length = (objArr = (Object[]) i1Var.f2197d).length)) {
            i1Var.f2197d = Arrays.copyOf(objArr, k.b(length, size2));
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            i1Var.p(entry.getKey(), entry.getValue());
        }
        return i1Var.s();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        s sVar = this.f29060d;
        if (sVar == null) {
            sVar = new s(1, this.f29063g, this.f29062f);
            this.f29060d = sVar;
        }
        return sVar.contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        q qVar = this.f29058b;
        if (qVar == null) {
            qVar = new q(this, this.f29062f, this.f29063g);
            this.f29058b = qVar;
        }
        return qVar;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ec  */
    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        if (obj != null) {
            int i11 = this.f29063g;
            Object[] objArr = this.f29062f;
            if (i11 == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                }
            } else {
                Object obj4 = this.f29061e;
                if (obj4 != null) {
                    if (obj4 instanceof byte[]) {
                        byte[] bArr = (byte[]) obj4;
                        int length = bArr.length - 1;
                        int iA = t0.a(obj.hashCode());
                        while (true) {
                            int i12 = iA & length;
                            int i13 = bArr[i12] & MessagePack.Code.EXT_TIMESTAMP;
                            if (i13 == 255) {
                                break;
                            }
                            if (obj.equals(objArr[i13])) {
                                obj2 = objArr[i13 ^ 1];
                            } else {
                                iA = i12 + 1;
                            }
                        }
                    } else if (obj4 instanceof short[]) {
                        short[] sArr = (short[]) obj4;
                        int length2 = sArr.length - 1;
                        int iA2 = t0.a(obj.hashCode());
                        while (true) {
                            int i14 = iA2 & length2;
                            char c8 = (char) sArr[i14];
                            if (c8 != 65535) {
                                if (obj.equals(objArr[c8])) {
                                    obj2 = objArr[c8 ^ 1];
                                    break;
                                }
                                iA2 = i14 + 1;
                            }
                        }
                    } else {
                        int[] iArr = (int[]) obj4;
                        int length3 = iArr.length - 1;
                        int iA3 = t0.a(obj.hashCode());
                        while (true) {
                            int i15 = iA3 & length3;
                            int i16 = iArr[i15];
                            if (i16 == -1) {
                                break;
                            }
                            if (obj.equals(objArr[i16])) {
                                obj2 = objArr[i16 ^ 1];
                            } else {
                                iA3 = i15 + 1;
                            }
                        }
                    }
                }
                obj2 = null;
            }
            if (obj2 == null) {
                return null;
            }
            return obj2;
        }
        obj2 = null;
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        q qVar = this.f29058b;
        if (qVar == null) {
            qVar = new q(this, this.f29062f, this.f29063g);
            this.f29058b = qVar;
        }
        Iterator it = qVar.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        r rVar = this.f29059c;
        if (rVar != null) {
            return rVar;
        }
        r rVar2 = new r(this, new s(0, this.f29063g, this.f29062f));
        this.f29059c = rVar2;
        return rVar2;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.f29063g;
    }

    public final String toString() {
        int i11 = this.f29063g;
        t0.i(i11, "size");
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) i11) * 8, 1073741824L));
        sb2.append('{');
        boolean z5 = true;
        for (Map.Entry entry : (q) entrySet()) {
            if (!z5) {
                sb2.append(", ");
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            z5 = false;
        }
        sb2.append('}');
        return sb2.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        s sVar = this.f29060d;
        if (sVar == null) {
            sVar = new s(1, this.f29063g, this.f29062f);
            this.f29060d = sVar;
        }
        return sVar;
    }
}
