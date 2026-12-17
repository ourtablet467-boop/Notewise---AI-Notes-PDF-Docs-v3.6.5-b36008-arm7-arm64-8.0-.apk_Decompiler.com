package o7;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends WeakReference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m7.e f31642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f31643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public y f31644c;

    public b(m7.e eVar, t tVar, ReferenceQueue referenceQueue) {
        super(tVar, referenceQueue);
        i8.f.c(eVar, "Argument must not be null");
        this.f31642a = eVar;
        boolean z5 = tVar.f31759b;
        this.f31644c = null;
        this.f31643b = z5;
    }
}
