package nh;

import ae.s;
import android.content.Context;
import h00.h1;
import pa.og;
import pa.qg;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g extends h1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final yg.g f30777d;

    public g(yg.g gVar) {
        super(8);
        this.f30777d = gVar;
    }

    @Override // h00.h1
    public final Object j(Object obj) {
        lh.g gVar = (lh.g) obj;
        og ogVarA = qg.a(gVar.b());
        Context contextB = this.f30777d.b();
        n9.f.f29950b.getClass();
        return new a(ogVarA, (n9.f.a(contextB) >= 204700000 || gVar.g()) ? new b(contextB, gVar, ogVarA) : new s(contextB, 9), gVar);
    }
}
