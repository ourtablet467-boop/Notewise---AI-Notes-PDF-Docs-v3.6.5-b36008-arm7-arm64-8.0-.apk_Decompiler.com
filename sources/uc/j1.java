package uc;

import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map.Entry[] f41223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41224b = 0;

    public j1(int i11) {
        this.f41223a = new Map.Entry[i11];
    }

    public final l1 a(boolean z5) {
        int i11 = this.f41224b;
        if (i11 == 0) {
            return z3.f41363i;
        }
        if (i11 != 1) {
            return z3.u(i11, this.f41223a, z5);
        }
        Map.Entry entry = this.f41223a[0];
        Objects.requireNonNull(entry);
        return new g4(entry.getKey(), entry.getValue());
    }

    public final void b(int i11) {
        Map.Entry[] entryArr = this.f41223a;
        if (i11 > entryArr.length) {
            this.f41223a = (Map.Entry[]) Arrays.copyOf(entryArr, w0.c(entryArr.length, i11));
        }
    }

    public final void c(Object obj, Object obj2) {
        b(this.f41224b + 1);
        n1 n1Var = new n1(obj, obj2);
        Map.Entry[] entryArr = this.f41223a;
        int i11 = this.f41224b;
        this.f41224b = i11 + 1;
        entryArr[i11] = n1Var;
    }

    public final void d(Map map) {
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet != null) {
            b(setEntrySet.size() + this.f41224b);
        }
        for (Map.Entry entry : setEntrySet) {
            c(entry.getKey(), entry.getValue());
        }
    }
}
