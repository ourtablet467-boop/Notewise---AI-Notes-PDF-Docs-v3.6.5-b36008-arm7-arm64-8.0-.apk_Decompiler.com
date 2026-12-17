package ma;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class z0 implements Map.Entry {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z0 f29120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z0 f29121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public z0 f29122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public z0 f29123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public z0 f29124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f29125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f29126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f29127i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f29128j;

    public z0(boolean z5) {
        this.f29125g = null;
        this.f29126h = z5;
        this.f29124f = this;
        this.f29123e = this;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    /* JADX WARN: Code duplicated, block: B:20:0x0047  */
    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Object obj2;
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj3 = this.f29125g;
            if (obj3 == null) {
                if (entry.getKey() == null) {
                    obj2 = this.f29127i;
                    if (obj2 == null) {
                        if (entry.getValue() == null) {
                        }
                    } else if (!obj2.equals(entry.getValue())) {
                    }
                    return true;
                }
            } else if (obj3.equals(entry.getKey())) {
                obj2 = this.f29127i;
                if (obj2 == null) {
                    if (entry.getValue() == null) {
                    }
                } else if (!obj2.equals(entry.getValue())) {
                }
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f29125g;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f29127i;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int iHashCode = 0;
        Object obj = this.f29125g;
        int iHashCode2 = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f29127i;
        if (obj2 != null) {
            iHashCode = obj2.hashCode();
        }
        return iHashCode ^ iHashCode2;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj == null && !this.f29126h) {
            throw new NullPointerException("value == null");
        }
        Object obj2 = this.f29127i;
        this.f29127i = obj;
        return obj2;
    }

    public final String toString() {
        return xt.c.d(String.valueOf(this.f29125g), "=", String.valueOf(this.f29127i));
    }

    public z0(boolean z5, z0 z0Var, Object obj, z0 z0Var2, z0 z0Var3) {
        this.f29120b = z0Var;
        this.f29125g = obj;
        this.f29126h = z5;
        this.f29128j = 1;
        this.f29123e = z0Var2;
        this.f29124f = z0Var3;
        z0Var3.f29123e = this;
        z0Var2.f29124f = this;
    }
}
