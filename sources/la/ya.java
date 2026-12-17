package la;

import com.onesignal.inAppMessages.internal.prompt.impl.zGo.sFYok;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class ya implements Map, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f27614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f27615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient AbstractCollection f27616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient AbstractCollection f27617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient AbstractCollection f27618f;

    public /* synthetic */ ya(Object[] objArr, int i11) {
        this.f27614b = i11;
        this.f27615c = objArr;
    }

    @Override // java.util.Map
    public final void clear() {
        switch (this.f27614b) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        switch (this.f27614b) {
            case 0:
                return get(obj) != null;
            case 1:
                return get(obj) != null;
            case 2:
                return get(obj) != null;
            default:
                return get(obj) != null;
        }
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        switch (this.f27614b) {
            case 0:
                xa xaVar = (xa) this.f27618f;
                if (xaVar == null) {
                    xaVar = new xa(this.f27615c, 1);
                    this.f27618f = xaVar;
                }
                return xaVar.contains(obj);
            case 1:
                na.f fVar = (na.f) this.f27618f;
                if (fVar == null) {
                    fVar = new na.f(this.f27615c, 1);
                    this.f27618f = fVar;
                }
                return fVar.contains(obj);
            case 2:
                oa.q qVar = (oa.q) this.f27618f;
                if (qVar == null) {
                    qVar = new oa.q(this.f27615c, 1);
                    this.f27618f = qVar;
                }
                return qVar.contains(obj);
            default:
                pa.a0 a0Var = (pa.a0) this.f27618f;
                if (a0Var == null) {
                    a0Var = new pa.a0(this.f27615c, 1);
                    this.f27618f = a0Var;
                }
                return a0Var.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.f27614b) {
            case 0:
                va vaVar = (va) this.f27616d;
                if (vaVar != null) {
                    return vaVar;
                }
                va vaVar2 = new va(this, this.f27615c);
                this.f27616d = vaVar2;
                return vaVar2;
            case 1:
                na.d dVar = (na.d) this.f27616d;
                if (dVar != null) {
                    return dVar;
                }
                na.d dVar2 = new na.d(this, this.f27615c);
                this.f27616d = dVar2;
                return dVar2;
            case 2:
                oa.o oVar = (oa.o) this.f27616d;
                if (oVar != null) {
                    return oVar;
                }
                oa.o oVar2 = new oa.o(this, this.f27615c);
                this.f27616d = oVar2;
                return oVar2;
            default:
                pa.y yVar = (pa.y) this.f27616d;
                if (yVar != null) {
                    return yVar;
                }
                pa.y yVar2 = new pa.y(this, this.f27615c);
                this.f27616d = yVar2;
                return yVar2;
        }
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        switch (this.f27614b) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Map) {
                    return entrySet().equals(((Map) obj).entrySet());
                }
                return false;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Map) {
                    return entrySet().equals(((Map) obj).entrySet());
                }
                return false;
            case 2:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Map) {
                    return entrySet().equals(((Map) obj).entrySet());
                }
                return false;
            default:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Map) {
                    return entrySet().equals(((Map) obj).entrySet());
                }
                return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0026  */
    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:6:0x0008  */
    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        switch (this.f27614b) {
            case 0:
                if (obj == null) {
                    obj2 = null;
                } else {
                    Object[] objArr = this.f27615c;
                    Object obj6 = objArr[0];
                    obj6.getClass();
                    if (obj6.equals(obj)) {
                        obj2 = objArr[1];
                        obj2.getClass();
                    } else {
                        obj2 = null;
                    }
                }
                if (obj2 == null) {
                    return null;
                }
                return obj2;
            case 1:
                if (obj == null) {
                    obj3 = null;
                } else {
                    Object[] objArr2 = this.f27615c;
                    Object obj7 = objArr2[0];
                    Objects.requireNonNull(obj7);
                    if (obj7.equals(obj)) {
                        obj3 = objArr2[1];
                        Objects.requireNonNull(obj3);
                    } else {
                        obj3 = null;
                    }
                }
                if (obj3 == null) {
                    return null;
                }
                return obj3;
            case 2:
                if (obj == null) {
                    obj4 = null;
                } else {
                    Object[] objArr3 = this.f27615c;
                    Object obj8 = objArr3[0];
                    obj8.getClass();
                    if (obj8.equals(obj)) {
                        obj4 = objArr3[1];
                        obj4.getClass();
                    } else {
                        obj4 = null;
                    }
                }
                if (obj4 == null) {
                    return null;
                }
                return obj4;
            default:
                if (obj == null) {
                    obj5 = null;
                } else {
                    Object[] objArr4 = this.f27615c;
                    Object obj9 = objArr4[0];
                    Objects.requireNonNull(obj9);
                    if (obj9.equals(obj)) {
                        obj5 = objArr4[1];
                        Objects.requireNonNull(obj5);
                    } else {
                        obj5 = null;
                    }
                }
                if (obj5 == null) {
                    return null;
                }
                return obj5;
        }
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        switch (this.f27614b) {
            case 0:
                Object obj3 = get(obj);
                return obj3 != null ? obj3 : obj2;
            case 1:
                Object obj4 = get(obj);
                return obj4 != null ? obj4 : obj2;
            case 2:
                Object obj5 = get(obj);
                return obj5 != null ? obj5 : obj2;
            default:
                Object obj6 = get(obj);
                return obj6 != null ? obj6 : obj2;
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        switch (this.f27614b) {
            case 0:
                va vaVar = (va) this.f27616d;
                if (vaVar == null) {
                    vaVar = new va(this, this.f27615c);
                    this.f27616d = vaVar;
                }
                Iterator it = vaVar.iterator();
                int iHashCode = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    iHashCode += next != null ? next.hashCode() : 0;
                }
                return iHashCode;
            case 1:
                na.d dVar = (na.d) this.f27616d;
                if (dVar == null) {
                    dVar = new na.d(this, this.f27615c);
                    this.f27616d = dVar;
                }
                Iterator it2 = dVar.iterator();
                int iHashCode2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    iHashCode2 += next2 != null ? next2.hashCode() : 0;
                }
                return iHashCode2;
            case 2:
                oa.o oVar = (oa.o) this.f27616d;
                if (oVar == null) {
                    oVar = new oa.o(this, this.f27615c);
                    this.f27616d = oVar;
                }
                Iterator it3 = oVar.iterator();
                int iHashCode3 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    iHashCode3 += next3 != null ? next3.hashCode() : 0;
                }
                return iHashCode3;
            default:
                pa.y yVar = (pa.y) this.f27616d;
                if (yVar == null) {
                    yVar = new pa.y(this, this.f27615c);
                    this.f27616d = yVar;
                }
                Iterator it4 = yVar.iterator();
                int iHashCode4 = 0;
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    iHashCode4 += next4 != null ? next4.hashCode() : 0;
                }
                return iHashCode4;
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        switch (this.f27614b) {
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.f27614b) {
            case 0:
                wa waVar = (wa) this.f27617e;
                if (waVar != null) {
                    return waVar;
                }
                wa waVar2 = new wa(this, new xa(this.f27615c, 0));
                this.f27617e = waVar2;
                return waVar2;
            case 1:
                na.e eVar = (na.e) this.f27617e;
                if (eVar != null) {
                    return eVar;
                }
                na.e eVar2 = new na.e(this, new na.f(this.f27615c, 0));
                this.f27617e = eVar2;
                return eVar2;
            case 2:
                oa.p pVar = (oa.p) this.f27617e;
                if (pVar != null) {
                    return pVar;
                }
                oa.p pVar2 = new oa.p(this, new oa.q(this.f27615c, 0));
                this.f27617e = pVar2;
                return pVar2;
            default:
                pa.z zVar = (pa.z) this.f27617e;
                if (zVar != null) {
                    return zVar;
                }
                pa.z zVar2 = new pa.z(this, new pa.a0(this.f27615c, 0));
                this.f27617e = zVar2;
                return zVar2;
        }
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        switch (this.f27614b) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        switch (this.f27614b) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        switch (this.f27614b) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final int size() {
        switch (this.f27614b) {
        }
        return 1;
    }

    @Override // java.util.Map
    public final Collection values() {
        switch (this.f27614b) {
            case 0:
                xa xaVar = (xa) this.f27618f;
                if (xaVar != null) {
                    return xaVar;
                }
                xa xaVar2 = new xa(this.f27615c, 1);
                this.f27618f = xaVar2;
                return xaVar2;
            case 1:
                na.f fVar = (na.f) this.f27618f;
                if (fVar != null) {
                    return fVar;
                }
                na.f fVar2 = new na.f(this.f27615c, 1);
                this.f27618f = fVar2;
                return fVar2;
            case 2:
                oa.q qVar = (oa.q) this.f27618f;
                if (qVar != null) {
                    return qVar;
                }
                oa.q qVar2 = new oa.q(this.f27615c, 1);
                this.f27618f = qVar2;
                return qVar2;
            default:
                pa.a0 a0Var = (pa.a0) this.f27618f;
                if (a0Var != null) {
                    return a0Var;
                }
                pa.a0 a0Var2 = new pa.a0(this.f27615c, 1);
                this.f27618f = a0Var2;
                return a0Var2;
        }
    }

    public final String toString() {
        switch (this.f27614b) {
            case 0:
                boolean z5 = true;
                StringBuilder sb2 = new StringBuilder((int) Math.min(((long) 1) * 8, 1073741824L));
                sb2.append('{');
                for (Map.Entry entry : (va) entrySet()) {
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
            case 1:
                boolean z11 = true;
                StringBuilder sb3 = new StringBuilder((int) Math.min(((long) 1) * 8, 1073741824L));
                sb3.append('{');
                for (Map.Entry entry2 : (na.d) entrySet()) {
                    if (!z11) {
                        sb3.append(sFYok.aosdPoieXNmTJ);
                    }
                    sb3.append(entry2.getKey());
                    sb3.append('=');
                    sb3.append(entry2.getValue());
                    z11 = false;
                }
                sb3.append('}');
                return sb3.toString();
            case 2:
                boolean z12 = true;
                StringBuilder sb4 = new StringBuilder((int) Math.min(((long) 1) * 8, 1073741824L));
                sb4.append('{');
                for (Map.Entry entry3 : (oa.o) entrySet()) {
                    if (!z12) {
                        sb4.append(", ");
                    }
                    sb4.append(entry3.getKey());
                    sb4.append('=');
                    sb4.append(entry3.getValue());
                    z12 = false;
                }
                sb4.append('}');
                return sb4.toString();
            default:
                boolean z13 = true;
                StringBuilder sb5 = new StringBuilder((int) Math.min(((long) 1) * 8, 1073741824L));
                sb5.append('{');
                for (Map.Entry entry4 : (pa.y) entrySet()) {
                    if (!z13) {
                        sb5.append(", ");
                    }
                    sb5.append(entry4.getKey());
                    sb5.append('=');
                    sb5.append(entry4.getValue());
                    z13 = false;
                }
                sb5.append('}');
                return sb5.toString();
        }
    }
}
