package sq;

import android.content.Context;
import b3.i1;
import com.google.android.gms.internal.measurement.oc;
import com.google.common.util.concurrent.j0;
import com.google.firebase.storage.h;
import java.util.concurrent.Executor;
import kh.d;
import kh.f;
import oa.ce;
import oa.de;
import oa.fb;
import oa.gb;
import oa.hb;
import oa.xf;
import oa.zf;
import yg.g;
import yg.m;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final jh.c f39398c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f39399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f39400b;

    static {
        oc ocVar = new oc();
        ocVar.f6464b = true;
        f39398c = new jh.c(ocVar);
    }

    public c(Context context, j0 j0Var) {
        this.f39399a = context;
        this.f39400b = j0Var;
    }

    public static kh.c a() {
        kh.b bVar = (kh.b) g.c().a(kh.b.class);
        d dVar = bVar.f26486a;
        jh.c cVar = f39398c;
        f fVar = (f) dVar.k(cVar);
        Executor executor = (Executor) bVar.f26487b.f46358a.get();
        xf xfVarA = zf.a();
        kh.c cVar2 = new kh.c(fVar, executor);
        ee.d dVar2 = new ee.d();
        dVar2.f18072d = fb.TYPE_THIN;
        ce ceVar = new ce(0, false);
        ceVar.f31847d = cVar.a();
        ceVar.f31846c = gb.NO_ERROR;
        dVar2.f18073e = new de(ceVar);
        m.f46384b.execute(new h(xfVarA, new i1(dVar2, 1), hb.ON_DEVICE_SUBJECT_SEGMENTATION_CREATE, xfVarA.c(), 7, false));
        return cVar2;
    }
}
