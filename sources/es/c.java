package es;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.Size;
import androidx.datastore.preferences.protobuf.k;
import bt.p;
import cy.s4;
import cy.w3;
import java.util.ArrayList;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.Stream;
import ko.b0;
import na.kd;
import na.td;
import oz.m;
import uc.a4;
import uc.c1;
import uc.e2;
import uc.e5;
import uc.f1;
import uc.h2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f18243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f18244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f18245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f18246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w3 f18247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f18248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f18249g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f18250h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile transient RectF f18251i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile transient Matrix f18252j;
    public volatile transient Matrix k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile transient Matrix f18253l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile transient Matrix f18254m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile transient Matrix f18255n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile transient Matrix f18256o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile transient b0 f18257p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile transient f1 f18258q;

    /* JADX WARN: Unreachable blocks removed: 5, instructions: 5 */
    public c(RectF rectF, RectF rectF2, RectF rectF3, RectF rectF4, w3 w3Var, int i11, int i12, float f10) {
        if (rectF == null) {
            throw new NullPointerException("Null displayPageRect");
        }
        this.f18243a = rectF;
        if (rectF2 == null) {
            throw new NullPointerException("Null originalPageRect");
        }
        this.f18244b = rectF2;
        if (rectF3 == null) {
            throw new NullPointerException("Null displayPageRectInPlayground");
        }
        this.f18245c = rectF3;
        if (rectF4 == null) {
            throw new NullPointerException("Null playgroundRect");
        }
        this.f18246d = rectF4;
        if (w3Var == null) {
            throw new NullPointerException("Null pageInfo");
        }
        this.f18247e = w3Var;
        this.f18248f = i11;
        this.f18249g = i12;
        this.f18250h = f10;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final Matrix a() {
        if (this.f18252j == null) {
            synchronized (this) {
                try {
                    if (this.f18252j == null) {
                        Matrix matrix = new Matrix();
                        matrix.setRectToRect(this.f18243a, this.f18246d, Matrix.ScaleToFit.FILL);
                        this.f18252j = matrix;
                        if (this.f18252j == null) {
                            throw new NullPointerException("displayPageRectToPlaygroundRectMatrix() cannot return null");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f18252j;
    }

    public final s4 b() {
        return this.f18247e.A();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final RectF c() {
        if (this.f18251i == null) {
            synchronized (this) {
                try {
                    if (this.f18251i == null) {
                        this.f18251i = new RectF(0.0f, 0.0f, b().getWidth(), b().getHeight());
                        if (this.f18251i == null) {
                            throw new NullPointerException("entireDisplayPageRect() cannot return null");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f18251i;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final b0 d() {
        if (this.f18257p == null) {
            synchronized (this) {
                try {
                    if (this.f18257p == null) {
                        this.f18257p = e();
                        if (this.f18257p == null) {
                            throw new NullPointerException("getAllRelevantTiles() cannot return null");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f18257p;
    }

    public final b0 e() {
        float f10;
        int i11;
        h2 h2VarC;
        double dHypot;
        float f11;
        float f12;
        float f13;
        RectF rectF;
        float f14;
        int i12;
        int i13;
        float[] fArr;
        float f15;
        boolean z5;
        float fM = 400.0f / m();
        RectF rectF2 = this.f18243a;
        RectF rectF3 = new RectF(rectF2);
        float f16 = -fM;
        rectF3.inset(f16, f16);
        rectF3.intersect(0.0f, 0.0f, b().getWidth(), b().getHeight());
        int i14 = dt.d.f17048b;
        String strK = k();
        int width = b().getWidth();
        int height = b().getHeight();
        float fM2 = m();
        float fN = n();
        int i15 = 2;
        if (fM2 <= 0.0f || fN <= 0.0f || rectF3.isEmpty()) {
            f10 = 0.0f;
            i11 = 2;
            int i16 = h2.f41204c;
            h2VarC = a4.f41120j;
        } else {
            float fA = dt.d.a(this);
            float f17 = 400.0f / fA;
            k kVar = e2.f41173d;
            char c8 = 0;
            int i17 = 1;
            float fFloor = ((int) Math.floor(Math.max(0.0f, rectF3.top) / f17)) * f17;
            float fFloor2 = ((int) Math.floor(Math.max(0.0f, rectF3.left) / f17)) * f17;
            float[] fArr2 = {fFloor2, fFloor};
            a().mapPoints(fArr2);
            float f18 = fArr2[1];
            f10 = 0.0f;
            boolean z11 = false;
            while (true) {
                float f19 = height;
                if (fFloor >= f19) {
                    i11 = i15;
                    break;
                }
                if (fFloor >= rectF3.bottom) {
                    i11 = 2;
                    break;
                }
                float f21 = fArr2[c8];
                float fMin = Math.min(f17, f19 - fFloor);
                float f22 = fMin * fN;
                boolean z12 = z11;
                k kVarA = kVar;
                float f23 = f21;
                float f24 = fFloor2;
                while (true) {
                    float f25 = width;
                    if (f24 >= f25 || f24 >= rectF3.right) {
                        break;
                    }
                    float fMin2 = Math.min(f17, f25 - f24);
                    float f26 = fMin2 * fM2;
                    if (fMin2 <= 0.0f || fMin <= 0.0f) {
                        f13 = f17;
                        rectF = rectF3;
                        f14 = fMin2;
                        i12 = width;
                        i13 = height;
                        fArr = fArr2;
                        f15 = f18;
                    } else {
                        f13 = f17;
                        rectF = rectF3;
                        f14 = fMin2;
                        RectF rectF4 = new RectF(f24, fFloor, f24 + fMin2, fFloor + fMin);
                        float[] fArr3 = fArr2;
                        RectF rectF5 = new RectF(f23, f18, f23 + f26, f18 + f22);
                        i12 = width;
                        i13 = height;
                        f15 = f18;
                        Size size = new Size((int) Math.ceil(rectF4.width() * fA), (int) Math.ceil(rectF4.height() * fA));
                        int i18 = i17;
                        if (size.getWidth() < i18 || size.getHeight() < i18) {
                            fArr = fArr3;
                        } else {
                            float f27 = fFloor;
                            RectF rectF6 = new RectF();
                            f().mapRect(rectF6, rectF4);
                            fFloor = f27;
                            f23 = f23;
                            f24 = f24;
                            dt.e eVar = new dt.e(strK, rectF4, rectF6, rectF5, size);
                            Objects.requireNonNull(kVarA);
                            if (z12) {
                                fArr = fArr3;
                                Objects.requireNonNull(kVarA);
                                kVarA = kVarA.e();
                                z5 = false;
                            } else {
                                fArr = fArr3;
                                z5 = z12;
                            }
                            kVarA = kVarA.a(eVar);
                            z12 = z5;
                        }
                        f24 += f14;
                        f23 += f26;
                        fArr2 = fArr;
                        fFloor = fFloor;
                        f18 = f15;
                        f17 = f13;
                        rectF3 = rectF;
                        width = i12;
                        height = i13;
                        i17 = 1;
                    }
                    f24 += f14;
                    f23 += f26;
                    fArr2 = fArr;
                    fFloor = fFloor;
                    f18 = f15;
                    f17 = f13;
                    rectF3 = rectF;
                    width = i12;
                    height = i13;
                    i17 = 1;
                }
                fFloor += fMin;
                f18 += f22;
                i15 = 2;
                fArr2 = fArr2;
                kVar = kVarA;
                z11 = z12;
                f17 = f17;
                rectF3 = rectF3;
                width = width;
                height = height;
                c8 = 0;
                i17 = 1;
            }
            Objects.requireNonNull(kVar);
            h2VarC = kVar.B().c();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        e5 it = h2VarC.iterator();
        while (it.hasNext()) {
            dt.e eVar2 = (dt.e) it.next();
            if (RectF.intersects(rectF2, eVar2.f17050b.f17044c)) {
                arrayList.add(eVar2);
            } else {
                RectF rectF7 = eVar2.f17050b.f17044c;
                if (RectF.intersects(rectF2, rectF7)) {
                    dHypot = 0.0d;
                } else {
                    float f28 = rectF2.right;
                    float f29 = rectF7.left;
                    if (f28 <= f29) {
                        float f31 = f29 - f28;
                        float f32 = rectF2.bottom;
                        float f33 = rectF7.top;
                        if (f32 < f33) {
                            f12 = f33 - f32;
                        } else {
                            float f34 = rectF7.bottom;
                            float f35 = rectF2.top;
                            f12 = f34 < f35 ? f35 - f34 : f10;
                        }
                        dHypot = Math.hypot(f31, f12);
                    } else {
                        float f36 = rectF7.right;
                        float f37 = rectF2.left;
                        if (f36 <= f37) {
                            float f38 = f37 - f36;
                            float f39 = rectF2.top;
                            float f40 = rectF7.bottom;
                            if (f39 > f40) {
                                f11 = f39 - f40;
                            } else {
                                float f41 = rectF7.top;
                                float f42 = rectF2.bottom;
                                f11 = f41 > f42 ? f41 - f42 : f10;
                            }
                            dHypot = Math.hypot(f38, f11);
                        } else {
                            float f43 = rectF2.bottom;
                            float f44 = rectF7.top;
                            dHypot = f43 <= f44 ? f44 - f43 : rectF2.top - rectF7.bottom;
                        }
                    }
                }
                if (dHypot <= fM) {
                    arrayList2.add(eVar2);
                }
            }
        }
        Stream streamSorted = arrayList.stream().sorted(new p(14));
        int i19 = f1.f41183c;
        f1 f1Var = (f1) streamSorted.collect(uc.b0.f41128a);
        f1 f1VarN = f1.n(arrayList2);
        final b0 b0Var = new b0();
        Stream map = Stream.concat(f1Var.stream(), f1VarN.stream()).map(new g(i11));
        int i21 = h2.f41204c;
        b0Var.f26540b = (h2) map.collect(uc.b0.f41129b);
        b0Var.f26541c = f1Var;
        b0Var.f26542d = f1VarN;
        b0Var.f26543e = new RectF();
        final int i22 = 0;
        f1Var.forEach(new Consumer() { // from class: es.i
            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                dt.e eVar3 = (dt.e) obj;
                switch (i22) {
                    case 0:
                        ((RectF) b0Var.f26543e).union(eVar3.f17050b.f17045d);
                        break;
                    default:
                        ((RectF) b0Var.f26543e).union(eVar3.f17050b.f17045d);
                        break;
                }
            }
        });
        final int i23 = 1;
        f1VarN.forEach(new Consumer() { // from class: es.i
            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                dt.e eVar3 = (dt.e) obj;
                switch (i23) {
                    case 0:
                        ((RectF) b0Var.f26543e).union(eVar3.f17050b.f17045d);
                        break;
                    default:
                        ((RectF) b0Var.f26543e).union(eVar3.f17050b.f17045d);
                        break;
                }
            }
        });
        return b0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f18243a.equals(cVar.f18243a) && this.f18244b.equals(cVar.f18244b) && this.f18245c.equals(cVar.f18245c) && this.f18246d.equals(cVar.f18246d) && this.f18247e.equals(cVar.f18247e) && this.f18248f == cVar.f18248f && this.f18249g == cVar.f18249g && Float.floatToIntBits(this.f18250h) == Float.floatToIntBits(cVar.f18250h)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final Matrix f() {
        if (this.f18256o == null) {
            synchronized (this) {
                try {
                    if (this.f18256o == null) {
                        Matrix matrix = new Matrix();
                        h().invert(matrix);
                        this.f18256o = matrix;
                        if (this.f18256o == null) {
                            throw new NullPointerException("getInvertedPageRotationMatrix() cannot return null");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f18256o;
    }

    public final f1 g() {
        float fM = m();
        float fN = n();
        if (fM <= 0.0f || fN <= 0.0f || !Float.isFinite(fM) || !Float.isFinite(fN)) {
            int i11 = f1.f41183c;
            return uc.w3.f41348e;
        }
        c1 c1VarK = f1.k();
        w3 w3Var = this.f18247e;
        float width = w3Var.E().T().getWidth();
        float height = w3Var.E().T().getHeight();
        float f10 = width / 2.0f;
        float f11 = height / 2.0f;
        RectF rectF = this.f18244b;
        float fWidth = rectF.width() / w3Var.E().T().getWidth();
        float fHeight = rectF.height() / w3Var.E().T().getHeight();
        float f12 = rectF.left;
        float f13 = rectF.top;
        float f14 = rectF.right;
        float f15 = rectF.bottom;
        float f16 = 1.5f / fM;
        float f17 = 1.5f / fN;
        if (f12 <= f10 && f10 <= f14 && fWidth >= 0.6f) {
            c1VarK.d(m.m0(f10, f13, f10, f15));
        }
        if (rectF.top <= f11 && f11 <= rectF.bottom && fHeight >= 0.6f) {
            c1VarK.d(m.m0(f12, f11, f14, f11));
        }
        if (kd.t(f12, 0.0f, f16)) {
            c1VarK.d(m.m0(0.0f, f13, 0.0f, f15));
        }
        if (kd.t(f13, 0.0f, f17)) {
            c1VarK.d(m.m0(f12, 0.0f, f14, 0.0f));
        }
        if (kd.t(f14, width, f16)) {
            c1VarK.d(m.m0(width, f13, width, f15));
        }
        if (kd.t(f15, height, f17)) {
            c1VarK.d(m.m0(f12, height, f14, height));
        }
        return (f1) c1VarK.g().stream().map(new g(1)).collect(uc.b0.f41128a);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final Matrix h() {
        if (this.f18255n == null) {
            synchronized (this) {
                try {
                    if (this.f18255n == null) {
                        w3 w3Var = this.f18247e;
                        this.f18255n = td.d(w3Var.A(), w3Var.G());
                        if (this.f18255n == null) {
                            throw new NullPointerException("getPageRotationMatrix() cannot return null");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f18255n;
    }

    public final int hashCode() {
        return ((((((((((((((this.f18243a.hashCode() ^ 1000003) * 1000003) ^ this.f18244b.hashCode()) * 1000003) ^ this.f18245c.hashCode()) * 1000003) ^ this.f18246d.hashCode()) * 1000003) ^ this.f18247e.hashCode()) * 1000003) ^ this.f18248f) * 1000003) ^ this.f18249g) * 1000003) ^ Float.floatToIntBits(this.f18250h);
    }

    public final boolean i() {
        return this.f18245c.width() > 0.0f && this.f18246d.width() > 0.0f && this.f18243a.width() > 0.0f && this.f18248f > 0 && this.f18249g > 0 && m() > 0.0f && n() > 0.0f && this.f18250h > 0.0f;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final Matrix j() {
        if (this.f18253l == null) {
            synchronized (this) {
                try {
                    if (this.f18253l == null) {
                        Matrix matrix = new Matrix();
                        matrix.set(h());
                        matrix.postConcat(a());
                        this.f18253l = matrix;
                        if (this.f18253l == null) {
                            throw new NullPointerException("originalPageRectToPlaygroundRectMatrix() cannot return null");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f18253l;
    }

    public final String k() {
        return this.f18247e.getPageId();
    }

    public final int l() {
        return this.f18247e.getPageNumber();
    }

    public final float m() {
        return this.f18245c.width() / b().getWidth();
    }

    public final float n() {
        return this.f18245c.height() / b().getHeight();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final Matrix o() {
        if (this.k == null) {
            synchronized (this) {
                try {
                    if (this.k == null) {
                        Matrix matrix = new Matrix();
                        matrix.setRectToRect(this.f18246d, this.f18243a, Matrix.ScaleToFit.FILL);
                        this.k = matrix;
                        if (this.k == null) {
                            throw new NullPointerException("playgroundRectToDisplayPageRectMatrix() cannot return null");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.k;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final Matrix p() {
        if (this.f18254m == null) {
            synchronized (this) {
                try {
                    if (this.f18254m == null) {
                        Matrix matrix = new Matrix();
                        matrix.set(a());
                        matrix.invert(matrix);
                        w3 w3Var = this.f18247e;
                        matrix.postConcat(td.f(w3Var.A(), w3Var.G()));
                        this.f18254m = matrix;
                        if (this.f18254m == null) {
                            throw new NullPointerException("playgroundRectToOriginalPageRectMatrix() cannot return null");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f18254m;
    }

    public final String toString() {
        return "PlaygroundSection{displayPageRect=" + this.f18243a + ", originalPageRect=" + this.f18244b + ", displayPageRectInPlayground=" + this.f18245c + ", playgroundRect=" + this.f18246d + ", pageInfo=" + this.f18247e + ", playgroundViewWidth=" + this.f18248f + ", playgroundViewHeight=" + this.f18249g + ", zoomLevel=" + this.f18250h + "}";
    }
}
