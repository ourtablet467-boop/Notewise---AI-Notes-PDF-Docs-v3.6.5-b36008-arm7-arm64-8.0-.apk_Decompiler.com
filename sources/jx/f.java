package jx;

import android.content.Context;
import androidx.lifecycle.g1;
import androidx.lifecycle.i0;
import bf.t;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.c0;
import com.google.common.util.concurrent.j0;
import com.google.common.util.concurrent.q;
import com.google.common.util.concurrent.r;
import com.google.common.util.concurrent.y;
import com.yygg.note.app.R;
import cy.d0;
import cy.e0;
import dx.a0;
import dx.b0;
import dx.u;
import dx.v;
import dx.x;
import java.util.concurrent.Callable;
import na.hd;
import uc.f1;
import zw.w;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends g1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f25334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j0 f25335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f25336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i0 f25337e = new i0(I());

    public f(Context context, j0 j0Var, w wVar, mz.g gVar) {
        this.f25334b = context;
        this.f25335c = j0Var;
        this.f25336d = wVar;
        y yVarK = wVar.k();
        ListenableFuture listenableFutureI = wVar.f48153d.i((Callable) new t(wVar, 24));
        y yVarJ = gVar.j();
        y yVarH = wVar.h();
        f1 f1VarO = f1.o(new ListenableFuture[]{yVarK, listenableFutureI, yVarJ, yVarH});
        at.e eVar = new at.e(7, this, yVarH, yVarK, listenableFutureI);
        r rVar = new r(f1VarO, false, false);
        rVar.f9476l = new q(rVar, eVar, j0Var, 1);
        rVar.M();
        hd.b(c0.b(y.C(rVar), Throwable.class, new e(this, 2), j0Var), "Failed to load price info", new Object[0]);
    }

    public static kx.b I() {
        kx.a aVarT = kx.b.t();
        u uVarO = b0.o();
        v vVarT = a0.t();
        vVarT.l(x.l());
        uVarO.j(vVarT);
        aVarT.o(uVarO);
        aVarT.n(false);
        return (kx.b) aVarT.m19build();
    }

    public final kx.b H() {
        kx.b bVarI = (kx.b) this.f25337e.d();
        if (bVarI == null) {
            bVarI = I();
        }
        return bVarI;
    }

    public final void J(String str) {
        kx.e eVarQ = H().q();
        String strReplaceAll = str.replaceAll("[^a-zA-Z0-9]", "");
        int length = strReplaceAll.length();
        int iCharCount = 0;
        while (true) {
            i0 i0Var = this.f25337e;
            if (iCharCount >= length) {
                kx.a aVar = (kx.a) H().m27toBuilder();
                kx.c cVar = (kx.c) eVarQ.m27toBuilder();
                cVar.j();
                aVar.l(cVar);
                i0Var.l((kx.b) aVar.m19build());
                return;
            }
            int iCodePointAt = strReplaceAll.codePointAt(iCharCount);
            if (!Character.isWhitespace(iCodePointAt)) {
                kx.a aVar2 = (kx.a) H().m27toBuilder();
                kx.c cVar2 = (kx.c) eVarQ.m27toBuilder();
                cVar2.o(strReplaceAll);
                aVar2.l(cVar2);
                i0Var.l((kx.b) aVar2.m19build());
                return;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
    }

    public final void K(String str) {
        kx.e eVarQ = H().q();
        int length = str.length();
        int iCharCount = 0;
        while (true) {
            i0 i0Var = this.f25337e;
            if (iCharCount >= length) {
                kx.a aVar = (kx.a) H().m27toBuilder();
                kx.c cVar = (kx.c) eVarQ.m27toBuilder();
                cVar.l();
                aVar.l(cVar);
                i0Var.l((kx.b) aVar.m19build());
                return;
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            if (!Character.isWhitespace(iCodePointAt)) {
                boolean zL = oz.u.l(str);
                d0 d0VarR = e0.r();
                d0VarR.j(str.trim());
                if (!zL) {
                    d0VarR.l(this.f25334b.getString(R.string.invalid_email_address_error_message));
                }
                kx.a aVar2 = (kx.a) H().m27toBuilder();
                kx.c cVar2 = (kx.c) eVarQ.m27toBuilder();
                cVar2.p(d0VarR);
                aVar2.l(cVar2);
                i0Var.l((kx.b) aVar2.m19build());
                return;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
    }
}
