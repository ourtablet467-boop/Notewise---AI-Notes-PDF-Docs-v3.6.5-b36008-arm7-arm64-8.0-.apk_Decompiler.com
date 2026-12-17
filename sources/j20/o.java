package j20;

import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class o implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f24518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f24519d;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int iB = this.f24519d.b();
        int iA = this.f24518c.a(obj, obj2, this.f24519d);
        this.f24519d.f24489c[iB] = iA;
        this.f24516a = c.b(iA) + this.f24517b + iA + this.f24516a;
    }
}
