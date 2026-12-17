package uc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class d2 extends h2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient f1 f41163d;

    @Override // uc.x0
    public final f1 a() {
        f1 f1VarX = this.f41163d;
        if (f1VarX == null) {
            f1VarX = x();
            this.f41163d = f1VarX;
        }
        return f1VarX;
    }

    public f1 x() {
        return new s1(this, toArray(x0.f41351b));
    }
}
