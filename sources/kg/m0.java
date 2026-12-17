package kg;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m0 implements mg.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f26407b;

    public /* synthetic */ m0(Object obj, int i11) {
        this.f26406a = i11;
        this.f26407b = obj;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static m0 a(Object obj) {
        if (obj != null) {
            return new m0(obj, 2);
        }
        throw new NullPointerException("instance cannot be null");
    }

    @Override // n40.a
    public final Object get() {
        switch (this.f26406a) {
            case 0:
                return new l0((x0) ((mg.c) this.f26407b).get());
            case 1:
                return new a1((g1) ((mg.c) this.f26407b).get());
            default:
                return this.f26407b;
        }
    }
}
