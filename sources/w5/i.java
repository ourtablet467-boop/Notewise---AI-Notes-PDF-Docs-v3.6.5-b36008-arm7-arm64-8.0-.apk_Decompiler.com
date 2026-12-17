package w5;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f43878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f43879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f43880c;

    public i(k kVar, Object obj, ArrayList arrayList) {
        this.f43880c = kVar;
        this.f43878a = obj;
        this.f43879b = arrayList;
    }

    @Override // w5.v, w5.s
    public final void c(u uVar) {
        this.f43880c.u(this.f43878a, this.f43879b, null);
    }

    @Override // w5.v, w5.s
    public final void d(u uVar) {
        uVar.E(this);
    }
}
