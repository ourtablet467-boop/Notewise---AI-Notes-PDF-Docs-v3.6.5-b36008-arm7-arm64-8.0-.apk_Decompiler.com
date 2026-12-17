package uy;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements tc.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f41719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f41720c;

    public /* synthetic */ f(AtomicInteger atomicInteger, int i11) {
        this.f41719b = i11;
        this.f41720c = atomicInteger;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // tc.k, java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f41719b) {
            case 0:
                Integer num = (Integer) obj;
                if (num != null) {
                    this.f41720c.set(num.intValue());
                }
                return null;
            default:
                return Integer.valueOf(this.f41720c.get());
        }
    }
}
