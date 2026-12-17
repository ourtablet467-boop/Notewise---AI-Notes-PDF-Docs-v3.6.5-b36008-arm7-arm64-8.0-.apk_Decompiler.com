package com.yygg.note.app.glide;

import android.content.Context;
import bf.b;
import bp.d;
import com.bumptech.glide.c;
import com.bumptech.glide.i;
import com.bumptech.glide.m;
import com.google.android.gms.internal.mlkit_vision_digital_ink.tu;
import com.google.common.util.concurrent.j0;
import cp.e;
import cp.g;
import cq.f;
import la.v;
import oa.ob;
import pf.q;
import vm.h;
import yn.t2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class GlideModule extends v {

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public interface a {
    }

    @Override // la.v
    public final void a(Context context, i iVar) {
        iVar.f4499i = new b(context, 2000000000L);
        iVar.f4501l = 6;
    }

    @Override // la.v
    public final void b(Context context, c cVar, m mVar) {
        tu tuVarA = ((h) ((a) ob.a(context, a.class))).a();
        h hVar = (h) ((a) ob.a(context, a.class));
        q qVar = new q((t2) hVar.f43331h.get(), (f) hVar.f43349t.get(), (j0) hVar.T.get());
        j0 j0Var = (j0) ((h) ((a) ob.a(context, a.class))).f43321c.get();
        mVar.h(e.class, new d(tuVarA, 1));
        mVar.h(g.class, new p30.c(10));
        mVar.h(cp.f.class, new dc.f());
        mVar.h(cp.b.class, new k9.i(qVar, 15));
        mVar.h(cp.a.class, new c7.c(qVar, 14));
        mVar.h(cp.d.class, new d(tuVarA, 0));
        mVar.h(cp.h.class, new ko.q(16, context, j0Var));
    }
}
