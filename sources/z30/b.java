package z30;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c[] f47354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f47355c;

    public b(int i11, ThreadFactory threadFactory) {
        this.f47353a = i11;
        this.f47354b = new c[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            this.f47354b[i12] = new c(threadFactory);
        }
    }
}
