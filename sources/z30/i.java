package z30;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends q30.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f47380b = new k("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.newthread-priority", 5).intValue())), false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadFactory f47381a = f47380b;

    @Override // q30.d
    public final q30.c a() {
        return new j(this.f47381a);
    }
}
