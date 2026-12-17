package qu;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.animation.AccelerateDecelerateInterpolator;
import at.w0;
import ay.d0;
import ay.e;
import ay.y;
import bc.n;
import com.google.common.util.concurrent.j0;
import com.google.common.util.concurrent.w;
import cy.m6;
import cy.p6;
import es.h;
import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;
import k9.i;
import mz.g;
import na.cf;
import nz.u0;
import oz.u;
import uc.b0;
import uc.c1;
import uc.f1;
import uc.h2;
import xq.t;
import z.d;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f36931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f36932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j0 f36933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f36934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ht.c f36935e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public i f36939i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ValueAnimator f36941l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f36936f = new ConcurrentHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f36937g = h.f18266a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u0 f36938h = g.f29514g.y();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f36940j = null;
    public b k = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f36942m = 0.0f;

    public c(w wVar, j0 j0Var, j0 j0Var2, t tVar, ht.c cVar) {
        this.f36931a = wVar;
        this.f36932b = j0Var;
        this.f36933c = j0Var2;
        this.f36934d = tVar;
        this.f36935e = cVar;
    }

    public static boolean b(b bVar, float f10, float f11, Matrix matrix, float[] fArr) {
        Matrix matrix2 = bVar.f36930f;
        RectF rectF = bVar.f36929e;
        if (matrix2 == null) {
            return rectF.contains(f10, f11);
        }
        if (!matrix2.invert(matrix)) {
            return false;
        }
        fArr[0] = f10;
        fArr[1] = f11;
        matrix.mapPoints(fArr);
        return rectF.contains(fArr[0], fArr[1]);
    }

    public static boolean c(p6 p6Var) {
        if (p6Var != null) {
            int iE = d.e(p6Var.o());
            if (iE == 0) {
                String noteId = p6Var.p().getNoteId();
                int length = noteId.length();
                int iCharCount = 0;
                while (iCharCount < length) {
                    int iCodePointAt = noteId.codePointAt(iCharCount);
                    if (!Character.isWhitespace(iCodePointAt)) {
                        String pageId = p6Var.p().getPageId();
                        int length2 = pageId.length();
                        int iCharCount2 = 0;
                        while (iCharCount2 < length2) {
                            int iCodePointAt2 = pageId.codePointAt(iCharCount2);
                            if (!Character.isWhitespace(iCodePointAt2)) {
                                return true;
                            }
                            iCharCount2 += Character.charCount(iCodePointAt2);
                        }
                        break;
                    }
                    iCharCount += Character.charCount(iCodePointAt);
                }
            } else if (iE == 1 && !p6Var.q().n().toLowerCase().startsWith("file://")) {
                String strN = p6Var.q().n();
                h2 h2Var = u.f33742a;
                return !TextUtils.isEmpty(strN) && Patterns.WEB_URL.matcher(strN).matches() && 2000 >= strN.length();
            }
        }
        return false;
    }

    public final b a(String str, float f10, float f11) {
        f1 f1Var = (f1) this.f36936f.get(str);
        if (f1Var != null && !f1Var.isEmpty()) {
            Matrix matrix = new Matrix();
            float[] fArr = new float[2];
            for (int size = f1Var.size() - 1; size >= 0; size--) {
                b bVar = (b) f1Var.get(size);
                if (b(bVar, f10, f11, matrix, fArr)) {
                    return bVar;
                }
            }
        }
        return null;
    }

    public final void d() {
        i iVar = this.f36939i;
        if (iVar != null) {
            ((w0) iVar.f26186c).i();
        }
    }

    public final void e(String str) {
        boolean z5;
        m6 m6Var;
        Matrix matrix;
        RectF rectFA;
        Optional optionalI = this.f36937g.i(str);
        if (optionalI.isPresent()) {
            es.c cVar = (es.c) optionalI.get();
            c1 c1VarK = f1.k();
            t tVar = this.f36934d;
            TreeSet<du.a> treeSetV = tVar.v(str);
            y yVarQ = tVar.q(str);
            float fM = 20.0f / cVar.m();
            float fN = 20.0f / cVar.n();
            for (du.a aVar : treeSetV) {
                wt.b bVar = aVar.f17053c;
                if (bVar != null) {
                    m6Var = bVar.f44539g;
                } else {
                    e eVar = aVar.f17055e;
                    m6Var = eVar != null ? eVar.f1829e : null;
                }
                if (m6Var != null && (yVarQ == null || cf.d(yVarQ, aVar, new HashSet()))) {
                    if (bVar != null) {
                        rectFA = new RectF(bVar.e());
                        matrix = bVar.f().f48067b;
                    } else {
                        matrix = null;
                        rectFA = aVar.a(new HashSet());
                    }
                    rectFA.inset(-fM, -fN);
                    c1VarK.d(new b(m6Var, aVar.f17052b, str, rectFA, matrix));
                }
            }
            f1 f1VarG = c1VarK.g();
            this.f36936f.put(str, f1VarG);
            Stream map = f1VarG.stream().map(new qq.c(7));
            int i11 = h2.f41204c;
            h2 h2Var = (h2) map.collect(b0.f41129b);
            b bVar2 = this.f36940j;
            boolean z11 = true;
            if (bVar2 == null || !bVar2.f36928d.equals(str) || h2Var.contains(this.f36940j.f36927c)) {
                z5 = false;
            } else {
                this.f36940j = null;
                z5 = true;
            }
            b bVar3 = this.k;
            if (bVar3 == null || !bVar3.f36928d.equals(str) || h2Var.contains(this.k.f36927c)) {
                z11 = z5;
            }
            if (z11) {
                f();
            }
            d();
        }
    }

    public final void f() {
        d0 d0Var;
        b bVar;
        b bVar2;
        b bVar3 = this.f36940j;
        boolean z5 = false;
        boolean z11 = bVar3 != null;
        float f10 = z11 ? 1.0f : 0.0f;
        if (z11) {
            d0Var = bVar3.f36927c;
        } else {
            b bVar4 = this.k;
            d0Var = bVar4 != null ? bVar4.f36927c : null;
        }
        b bVar5 = this.k;
        boolean zEquals = Objects.equals(d0Var, bVar5 != null ? bVar5.f36927c : null);
        boolean z12 = this.f36942m != f10;
        if (!zEquals || z12) {
            ValueAnimator valueAnimator = this.f36941l;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
                this.f36941l.removeAllListeners();
                this.f36941l.cancel();
                this.f36941l = null;
            }
            if (z11) {
                bVar2 = this.f36940j;
            } else {
                float f11 = this.f36942m;
                if (f11 <= 0.0f || (bVar = this.k) == null) {
                    if (f11 != 0.0f || this.k != null) {
                        z5 = true;
                    }
                    this.k = null;
                    this.f36942m = 0.0f;
                    if (z5) {
                        d();
                    }
                } else {
                    bVar2 = bVar;
                }
            }
            this.k = bVar2;
            d0 d0Var2 = bVar2.f36927c;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f36942m, f10);
            this.f36941l = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(150L);
            this.f36941l.setInterpolator(new AccelerateDecelerateInterpolator());
            this.f36941l.addUpdateListener(new n(2, this, bVar2));
            this.f36941l.addListener(new a(this, f10, d0Var2));
            this.f36941l.start();
            d();
            return;
        }
        if (!z11 && this.k != null) {
            this.k = null;
        }
    }
}
