package r2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements n2.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f37476b;

    public /* synthetic */ p(y yVar) {
        this.f37476b = yVar;
    }

    public void a(Object obj, Object obj2) {
        ((Integer) obj).getClass();
        Integer num = (Integer) obj2;
        int iIntValue = num.intValue();
        y yVar = this.f37476b;
        yVar.w0();
        yVar.k0(1, 10, num);
        yVar.k0(2, 10, num);
        yVar.f37557o.e(21, new n(iIntValue, 1));
    }

    @Override // n2.i
    public void invoke(Object obj) {
        ((k2.m0) obj).v(this.f37476b.f37567t0);
    }
}
