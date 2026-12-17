package f00;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class u extends e {
    @Override // f00.e
    public p0 f() {
        return t().f();
    }

    public abstract e t();

    public final String toString() {
        ae.s sVarX = tc.b.x(this);
        sVarX.d(t(), "delegate");
        return sVarX.toString();
    }
}
