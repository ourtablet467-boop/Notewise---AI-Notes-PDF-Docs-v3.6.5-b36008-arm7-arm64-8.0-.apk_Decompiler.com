package uc;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s3 extends t3 implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s3 f41312c = new s3(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s3 f41313d = new s3(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final s3 f41314e = new s3(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f41315b;

    public /* synthetic */ s3(int i11) {
        this.f41315b = i11;
    }

    @Override // uc.t3
    public t3 a() {
        switch (this.f41315b) {
            case 0:
                return f41314e;
            case 2:
                return f41312c;
        }
        return super.a();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f41315b) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                comparable.getClass();
                comparable2.getClass();
                return comparable.compareTo(comparable2);
            case 1:
                u3 u3Var = (u3) obj;
                u3 u3Var2 = (u3) obj2;
                return n0.f41261a.c(u3Var.f41332b, u3Var2.f41332b).c(u3Var.f41333c, u3Var2.f41333c).f();
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                comparable3.getClass();
                if (comparable3 == comparable4) {
                    return 0;
                }
                return comparable4.compareTo(comparable3);
        }
    }

    public String toString() {
        switch (this.f41315b) {
            case 0:
                return "Ordering.natural()";
            case 2:
                return "Ordering.natural().reverse()";
        }
        return super.toString();
    }
}
