package sr;

import nr.c0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f39401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f39402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f39403d;

    public /* synthetic */ a(b bVar, c0 c0Var, int i11) {
        this.f39401b = i11;
        this.f39402c = bVar;
        this.f39403d = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f39401b) {
            case 0:
                b bVar = this.f39402c;
                bVar.f39407d.execute(new a(bVar, this.f39403d, 1));
                break;
            default:
                b bVar2 = this.f39402c;
                bVar2.getClass();
                bVar2.I(this.f39403d.getId());
                break;
        }
    }
}
