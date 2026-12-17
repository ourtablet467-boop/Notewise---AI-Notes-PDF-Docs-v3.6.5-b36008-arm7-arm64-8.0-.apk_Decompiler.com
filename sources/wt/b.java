package wt;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.google.android.gms.internal.mlkit_vision_digital_ink.lw;
import cy.m6;
import java.util.Arrays;
import uc.b0;
import uc.f1;
import uc.w3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f44534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f44535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final cy.s f44536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f44537e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f44538f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public m6 f44539g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f44540h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f44541i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public zt.a f44542j;

    public b() {
        this(zt.b.m0());
    }

    public abstract b a();

    public final void b(Canvas canvas) {
        c(canvas, 1.0f, 1, 1);
    }

    public abstract void c(Canvas canvas, float f10, int i11, int i12);

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f44542j.compareTo(((b) obj).f44542j);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String d() {
        switch (this.f44536d.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
            case 9:
            case 11:
                String str = this.f44540h;
                if (str != null) {
                    int length = str.length();
                    int iCharCount = 0;
                    while (true) {
                        if (iCharCount >= length) {
                            break;
                        }
                        int iCodePointAt = str.codePointAt(iCharCount);
                        if (!Character.isWhitespace(iCodePointAt)) {
                            return this.f44540h;
                        }
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return null;
            case 6:
            case 8:
            case 10:
                return null;
            default:
                throw new IncompatibleClassChangeError();
        }
    }

    public RectF e() {
        return f().f48066a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return this.f44535c.equals(((b) obj).f44535c);
        }
        return false;
    }

    public abstract zt.c f();

    public f1 g(float f10) {
        zt.c cVarF = f();
        RectF rectF = cVarF.f48068c;
        float fWidth = rectF.width() * f10;
        float fHeight = rectF.height() * f10;
        if (fWidth >= 8.0f || fHeight >= 8.0f) {
            return (f1) cVarF.e().stream().map(new wo.f(14)).collect(b0.f41128a);
        }
        int i11 = f1.f41183c;
        return w3.f41348e;
    }

    public f1 h(float f10) {
        return f().e();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f44535c});
    }

    public abstract boolean i(lw lwVar);

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final boolean j() {
        switch (this.f44536d.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
            case 9:
            case 10:
            case 11:
                return false;
            case 6:
            case 8:
                return true;
            default:
                throw new IncompatibleClassChangeError();
        }
    }

    public abstract boolean k();

    public abstract boolean l(lw lwVar);

    public abstract ou.b m(ou.a aVar);

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public boolean n(xt.b bVar) {
        lw lwVar = bVar.f45569a;
        if (bVar.b(this.f44536d)) {
            int iE = z.d.e(bVar.f45570b);
            if (iE == 0) {
                return l(lwVar);
            }
            if (iE != 1) {
                if (iE == 2) {
                    return bVar.f45571c ? i(lwVar) : l(lwVar);
                }
                throw new IncompatibleClassChangeError();
            }
        }
        return false;
    }

    public abstract void o(Matrix matrix);

    public void p(mu.e eVar) {
        o(eVar.a());
    }

    public abstract void q(Matrix matrix);

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public b(zt.b bVar) {
        cy.s sVar;
        long j11 = bVar.f48059b;
        this.f44534b = j11;
        String str = bVar.f48060c;
        this.f44535c = str;
        this.f44537e = bVar.f48061d;
        if (getClass().equals(m.class)) {
            sVar = cy.s.SKETCH_BLOCK_TYPE_PEN_BLOCK;
        } else if (getClass().equals(i.class)) {
            sVar = cy.s.SKETCH_BLOCK_TYPE_HIGHLIGHTER_BLOCK;
        } else if (getClass().equals(o.class)) {
            sVar = cy.s.SKETCH_BLOCK_TYPE_SHAPE_BLOCK;
        } else if (getClass().equals(j.class)) {
            sVar = cy.s.SKETCH_BLOCK_TYPE_IMAGE_BLOCK;
        } else if (getClass().equals(v.class)) {
            sVar = cy.s.SKETCH_BLOCK_TYPE_TEXT_BLOCK;
        } else if (getClass().equals(q.class)) {
            sVar = cy.s.SKETCH_BLOCK_TYPE_STICKY_NOTE_BLOCK;
        } else if (getClass().equals(r.class)) {
            sVar = cy.s.SKETCH_BLOCK_TYPE_TABLE_BLOCK;
        } else if (getClass().equals(u.class)) {
            sVar = cy.s.SKETCH_BLOCK_TYPE_TAPE_BLOCK;
        } else if (getClass().equals(f.class)) {
            sVar = cy.s.SKETCH_BLOCK_TYPE_CREATIVE_BRUSH_BLOCK;
        } else {
            if (!(this instanceof w)) {
                throw new IllegalArgumentException("Unknown sketch block " + this);
            }
            sVar = cy.s.f16135m;
        }
        this.f44536d = sVar;
        this.f44538f = bVar.f48062e;
        int i11 = bVar.f48063f;
        this.f44541i = i11;
        this.f44539g = bVar.f48064g;
        this.f44542j = new zt.a(str, i11, j11);
        this.f44540h = bVar.f48065h;
    }
}
