package kh;

import com.google.android.gms.internal.mlkit_vision_digital_ink.uw;
import h00.h1;
import oa.xf;
import oa.zf;
import yg.g;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends h1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f26488d;

    public d(g gVar) {
        super(8);
        this.f26488d = gVar;
    }

    @Override // h00.h1
    public final Object j(Object obj) {
        xf xfVarA = zf.a();
        g gVar = this.f26488d;
        return new f(gVar, (jh.c) obj, xfVarA, new uw(gVar.b()));
    }
}
