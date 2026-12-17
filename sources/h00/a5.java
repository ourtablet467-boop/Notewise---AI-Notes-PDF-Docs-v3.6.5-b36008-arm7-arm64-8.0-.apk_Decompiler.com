package h00;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f00.h[] f20932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f20933b = new AtomicBoolean(false);

    static {
        new a5(new f00.h[0]);
    }

    public a5(f00.h[] hVarArr) {
        this.f20932a = hVarArr;
    }

    public final void a(long j11) {
        for (f00.h hVar : this.f20932a) {
            hVar.g(j11);
        }
    }
}
