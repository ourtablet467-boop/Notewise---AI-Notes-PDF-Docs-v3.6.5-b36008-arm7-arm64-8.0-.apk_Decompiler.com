package dc;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import com.google.android.gms.internal.mlkit_vision_digital_ink.bw;
import la.q6;
import la.r6;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final l f16796m = new l(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q6 f16797a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q6 f16798b = new m();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q6 f16799c = new m();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q6 f16800d = new m();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f16801e = new a(0.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f16802f = new a(0.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d f16803g = new a(0.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d f16804h = new a(0.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f16805i = new f();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f f16806j = new f();
    public f k = new f();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f f16807l = new f();

    public static bw a(Context context, int i11, int i12) {
        return b(context, i11, i12, new a(0));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static bw b(Context context, int i11, int i12, d dVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i11);
        if (i12 != 0) {
            contextThemeWrapper.getTheme().applyStyle(i12, true);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(ab.a.Q);
        try {
            int i13 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i14 = typedArrayObtainStyledAttributes.getInt(3, i13);
            int i15 = typedArrayObtainStyledAttributes.getInt(4, i13);
            int i16 = typedArrayObtainStyledAttributes.getInt(2, i13);
            int i17 = typedArrayObtainStyledAttributes.getInt(1, i13);
            d dVarE = e(typedArrayObtainStyledAttributes, 5, dVar);
            d dVarE2 = e(typedArrayObtainStyledAttributes, 8, dVarE);
            d dVarE3 = e(typedArrayObtainStyledAttributes, 9, dVarE);
            d dVarE4 = e(typedArrayObtainStyledAttributes, 7, dVarE);
            d dVarE5 = e(typedArrayObtainStyledAttributes, 6, dVarE);
            bw bwVar = new bw();
            bwVar.f6977a = r6.a(i14);
            bwVar.f6981e = dVarE2;
            bwVar.f6978b = r6.a(i15);
            bwVar.f6982f = dVarE3;
            bwVar.f6979c = r6.a(i16);
            bwVar.f6983g = dVarE4;
            bwVar.f6980d = r6.a(i17);
            bwVar.f6984h = dVarE5;
            typedArrayObtainStyledAttributes.recycle();
            return bwVar;
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public static bw c(Context context, AttributeSet attributeSet, int i11, int i12) {
        return d(context, attributeSet, i11, i12, new a(0));
    }

    public static bw d(Context context, AttributeSet attributeSet, int i11, int i12, d dVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ab.a.E, i11, i12);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return b(context, resourceId, resourceId2, dVar);
    }

    public static d e(TypedArray typedArray, int i11, d dVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i11);
        if (typedValuePeekValue != null) {
            int i12 = typedValuePeekValue.type;
            if (i12 == 5) {
                return new a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i12 == 6) {
                return new l(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return dVar;
    }

    public final boolean f() {
        return (this.f16798b instanceof m) && (this.f16797a instanceof m) && (this.f16799c instanceof m) && (this.f16800d instanceof m);
    }

    public final boolean g(RectF rectF) {
        boolean z5 = this.f16807l.getClass().equals(f.class) && this.f16806j.getClass().equals(f.class) && this.f16805i.getClass().equals(f.class) && this.k.getClass().equals(f.class);
        float fA = this.f16801e.a(rectF);
        return z5 && ((this.f16802f.a(rectF) > fA ? 1 : (this.f16802f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f16804h.a(rectF) > fA ? 1 : (this.f16804h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f16803g.a(rectF) > fA ? 1 : (this.f16803g.a(rectF) == fA ? 0 : -1)) == 0) && f();
    }

    public final bw h() {
        bw bwVar = new bw();
        bwVar.f6977a = this.f16797a;
        bwVar.f6978b = this.f16798b;
        bwVar.f6979c = this.f16799c;
        bwVar.f6980d = this.f16800d;
        bwVar.f6981e = this.f16801e;
        bwVar.f6982f = this.f16802f;
        bwVar.f6983g = this.f16803g;
        bwVar.f6984h = this.f16804h;
        bwVar.f6985i = this.f16805i;
        bwVar.f6986j = this.f16806j;
        bwVar.k = this.k;
        bwVar.f6987l = this.f16807l;
        return bwVar;
    }

    public final o i(n nVar) {
        bw bwVarH = h();
        bwVarH.f6981e = nVar.d(this.f16801e);
        bwVarH.f6982f = nVar.d(this.f16802f);
        bwVarH.f6984h = nVar.d(this.f16804h);
        bwVarH.f6983g = nVar.d(this.f16803g);
        return bwVarH.a();
    }

    public final String toString() {
        return "[" + this.f16801e + ", " + this.f16802f + ", " + this.f16803g + ", " + this.f16804h + "]";
    }
}
