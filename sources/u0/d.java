package u0;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class d implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f40616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40617c;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public d(int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f40616b = new Object[i11];
    }

    public void a(z.a aVar) {
        int i11 = this.f40617c;
        Object[] objArr = this.f40616b;
        if (i11 < objArr.length) {
            objArr[i11] = aVar;
            this.f40617c = i11 + 1;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // u0.c
    public boolean d(Object instance) {
        Object[] objArr;
        boolean z5;
        Intrinsics.checkNotNullParameter(instance, "instance");
        int i11 = this.f40617c;
        int i12 = 0;
        while (true) {
            objArr = this.f40616b;
            if (i12 >= i11) {
                z5 = false;
                break;
            }
            if (objArr[i12] == instance) {
                z5 = true;
                break;
            }
            i12++;
        }
        if (z5) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i13 = this.f40617c;
        if (i13 >= objArr.length) {
            return false;
        }
        objArr[i13] = instance;
        this.f40617c = i13 + 1;
        return true;
    }

    @Override // u0.c
    public Object j() {
        int i11 = this.f40617c;
        if (i11 <= 0) {
            return null;
        }
        int i12 = i11 - 1;
        Object[] objArr = this.f40616b;
        Object obj = objArr[i12];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        objArr[i12] = null;
        this.f40617c--;
        return obj;
    }

    public d() {
        this.f40616b = new Object[256];
    }
}
