package ma;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h2 extends g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i1 f28752c = new i1(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g0 f28754b;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // ma.g0
    public final Object a(k2 k2Var) {
        switch (this.f28753a) {
            case 0:
                Date date = (Date) this.f28754b.a(k2Var);
                if (date != null) {
                    return new Timestamp(date.getTime());
                }
                return null;
            case 1:
                return new AtomicLong(((Number) this.f28754b.a(k2Var)).longValue());
            case 2:
                ArrayList arrayList = new ArrayList();
                k2Var.T0();
                while (k2Var.Z0()) {
                    arrayList.add(Long.valueOf(((Number) this.f28754b.a(k2Var)).longValue()));
                }
                k2Var.V0();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i11 = 0; i11 < size; i11++) {
                    atomicLongArray.set(i11, ((Long) arrayList.get(i11)).longValue());
                }
                return atomicLongArray;
            case 3:
                g0 g0Var = this.f28754b;
                if (g0Var != null) {
                    return g0Var.a(k2Var);
                }
                throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
            default:
                return this.f28754b.a(k2Var);
        }
    }

    public /* synthetic */ h2(g0 g0Var, int i11) {
        this.f28753a = i11;
        this.f28754b = g0Var;
    }
}
