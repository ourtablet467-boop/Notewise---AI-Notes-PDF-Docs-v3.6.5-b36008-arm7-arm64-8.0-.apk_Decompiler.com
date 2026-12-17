package uc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b1 extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f41130d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(f1 f1Var, int i11, int i12) {
        super(i11, i12);
        this.f41130d = f1Var;
    }

    @Override // uc.a
    public final Object a(int i11) {
        return this.f41130d.get(i11);
    }
}
