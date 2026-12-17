package e60;

import com.huawei.hms.network.embedded.c4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import la.r9;
import na.rc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class s0 implements c60.f, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a0 f17885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f17888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List[] f17889f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean[] f17890g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f17891h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f17892i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f17893j;
    public final Object k;

    public s0(String serialName, a0 a0Var, int i11) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        this.f17884a = serialName;
        this.f17885b = a0Var;
        this.f17886c = i11;
        this.f17887d = -1;
        String[] strArr = new String[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            strArr[i12] = "[UNINITIALIZED]";
        }
        this.f17888e = strArr;
        int i13 = this.f17886c;
        this.f17889f = new List[i13];
        this.f17890g = new boolean[i13];
        p40.a0.a();
        this.f17891h = p40.t.f34278b;
        o40.f fVar = o40.f.f31488b;
        final int i14 = 0;
        this.f17892i = rc.a(fVar, new Function0(this) { // from class: e60.r0

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ s0 f17879c;

            {
                this.f17879c = this;
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, o40.e] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                a60.a[] aVarArrChildSerializers;
                ArrayList arrayList;
                a60.a[] aVarArrTypeParametersSerializers;
                switch (i14) {
                    case 0:
                        a0 a0Var2 = this.f17879c.f17885b;
                        return (a0Var2 == null || (aVarArrChildSerializers = a0Var2.childSerializers()) == null) ? q0.f17873b : aVarArrChildSerializers;
                    case 1:
                        a0 a0Var3 = this.f17879c.f17885b;
                        if (a0Var3 == null || (aVarArrTypeParametersSerializers = a0Var3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(aVarArrTypeParametersSerializers.length);
                            for (a60.a aVar : aVarArrTypeParametersSerializers) {
                                arrayList.add(aVar.getDescriptor());
                            }
                        }
                        return q0.c(arrayList);
                    default:
                        s0 s0Var = this.f17879c;
                        return Integer.valueOf(q0.f(s0Var, (c60.f[]) s0Var.f17893j.getValue()));
                }
            }
        });
        final int i15 = 1;
        this.f17893j = rc.a(fVar, new Function0(this) { // from class: e60.r0

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ s0 f17879c;

            {
                this.f17879c = this;
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, o40.e] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                a60.a[] aVarArrChildSerializers;
                ArrayList arrayList;
                a60.a[] aVarArrTypeParametersSerializers;
                switch (i15) {
                    case 0:
                        a0 a0Var2 = this.f17879c.f17885b;
                        return (a0Var2 == null || (aVarArrChildSerializers = a0Var2.childSerializers()) == null) ? q0.f17873b : aVarArrChildSerializers;
                    case 1:
                        a0 a0Var3 = this.f17879c.f17885b;
                        if (a0Var3 == null || (aVarArrTypeParametersSerializers = a0Var3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(aVarArrTypeParametersSerializers.length);
                            for (a60.a aVar : aVarArrTypeParametersSerializers) {
                                arrayList.add(aVar.getDescriptor());
                            }
                        }
                        return q0.c(arrayList);
                    default:
                        s0 s0Var = this.f17879c;
                        return Integer.valueOf(q0.f(s0Var, (c60.f[]) s0Var.f17893j.getValue()));
                }
            }
        });
        final int i16 = 2;
        this.k = rc.a(fVar, new Function0(this) { // from class: e60.r0

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ s0 f17879c;

            {
                this.f17879c = this;
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, o40.e] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                a60.a[] aVarArrChildSerializers;
                ArrayList arrayList;
                a60.a[] aVarArrTypeParametersSerializers;
                switch (i16) {
                    case 0:
                        a0 a0Var2 = this.f17879c.f17885b;
                        return (a0Var2 == null || (aVarArrChildSerializers = a0Var2.childSerializers()) == null) ? q0.f17873b : aVarArrChildSerializers;
                    case 1:
                        a0 a0Var3 = this.f17879c.f17885b;
                        if (a0Var3 == null || (aVarArrTypeParametersSerializers = a0Var3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(aVarArrTypeParametersSerializers.length);
                            for (a60.a aVar : aVarArrTypeParametersSerializers) {
                                arrayList.add(aVar.getDescriptor());
                            }
                        }
                        return q0.c(arrayList);
                    default:
                        s0 s0Var = this.f17879c;
                        return Integer.valueOf(q0.f(s0Var, (c60.f[]) s0Var.f17893j.getValue()));
                }
            }
        });
    }

    @Override // c60.f
    public final String a() {
        return this.f17884a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    @Override // e60.k
    public final Set b() {
        return this.f17891h.keySet();
    }

    @Override // c60.f
    public final boolean c() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // c60.f
    public final int d(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Integer num = (Integer) this.f17891h.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // c60.f
    public la.u e() {
        return c60.n.f4138b;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, o40.e] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, o40.e] */
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s0) {
            c60.f fVar = (c60.f) obj;
            if (Intrinsics.areEqual(this.f17884a, fVar.a()) && Arrays.equals((c60.f[]) this.f17893j.getValue(), (c60.f[]) ((s0) obj).f17893j.getValue())) {
                int iF = fVar.f();
                int i11 = this.f17886c;
                if (i11 == iF) {
                    for (int i12 = 0; i12 < i11; i12++) {
                        if (Intrinsics.areEqual(i(i12).a(), fVar.i(i12).a()) && Intrinsics.areEqual(i(i12).e(), fVar.i(i12).e())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // c60.f
    public final int f() {
        return this.f17886c;
    }

    @Override // c60.f
    public final String g(int i11) {
        return this.f17888e[i11];
    }

    @Override // c60.f
    public final List getAnnotations() {
        return p40.s.f34277b;
    }

    @Override // c60.f
    public final List h(int i11) {
        List list = this.f17889f[i11];
        return list == null ? p40.s.f34277b : list;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, o40.e] */
    public int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, o40.e] */
    @Override // c60.f
    public c60.f i(int i11) {
        return ((a60.a[]) this.f17892i.getValue())[i11].getDescriptor();
    }

    @Override // c60.f
    public boolean isInline() {
        return false;
    }

    @Override // c60.f
    public final boolean j(int i11) {
        return this.f17890g[i11];
    }

    public final void k(String name, boolean z5) {
        Intrinsics.checkNotNullParameter(name, "name");
        int i11 = this.f17887d + 1;
        this.f17887d = i11;
        String[] strArr = this.f17888e;
        strArr[i11] = name;
        this.f17890g[i11] = z5;
        this.f17889f[i11] = null;
        if (i11 == this.f17886c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i12 = 0; i12 < length; i12++) {
                map.put(strArr[i12], Integer.valueOf(i12));
            }
            this.f17891h = map;
        }
    }

    public String toString() {
        return p40.p.D(r9.f(0, this.f17886c), ", ", n2.q.k(new StringBuilder(), this.f17884a, c4.k), ")", new c60.g(this, 2), 24);
    }
}
