package yb;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.yygg.note.app.R;
import na.nc;
import oa.ld;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f46050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f46051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f46052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f46053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f46054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f46055g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f46056h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f46057i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f46058j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f46059l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f46060m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f46061n;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public e(Context context, AttributeSet attributeSet, int i11, int i12) {
        this.f46053e = new int[0];
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_track_thickness);
        ub.r.c(context, attributeSet, i11, i12);
        int[] iArr = ab.a.f271d;
        ub.r.d(context, attributeSet, iArr, i11, i12, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i11, i12);
        this.f46049a = ld.c(context, typedArrayObtainStyledAttributes, 10, dimensionPixelSize);
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(9);
        if (typedValuePeekValue != null) {
            int i13 = typedValuePeekValue.type;
            if (i13 == 5) {
                this.f46050b = Math.min(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArrayObtainStyledAttributes.getResources().getDisplayMetrics()), this.f46049a / 2);
                this.f46052d = false;
            } else if (i13 == 6) {
                this.f46051c = Math.min(typedValuePeekValue.getFraction(1.0f, 1.0f), 0.5f);
                this.f46052d = true;
            }
        }
        this.f46055g = typedArrayObtainStyledAttributes.getInt(6, 0);
        this.f46056h = typedArrayObtainStyledAttributes.getInt(1, 0);
        this.f46057i = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        int iAbs = Math.abs(typedArrayObtainStyledAttributes.getDimensionPixelSize(13, 0));
        this.f46058j = Math.abs(typedArrayObtainStyledAttributes.getDimensionPixelSize(14, iAbs));
        this.k = Math.abs(typedArrayObtainStyledAttributes.getDimensionPixelSize(15, iAbs));
        this.f46059l = Math.abs(typedArrayObtainStyledAttributes.getDimensionPixelSize(11, 0));
        this.f46060m = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        this.f46061n = typedArrayObtainStyledAttributes.getFloat(2, 1.0f);
        if (!typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f46053e = new int[]{nc.b(context, R.attr.colorPrimary, -1)};
        } else if (typedArrayObtainStyledAttributes.peekValue(3).type != 1) {
            this.f46053e = new int[]{typedArrayObtainStyledAttributes.getColor(3, -1)};
        } else {
            int[] intArray = context.getResources().getIntArray(typedArrayObtainStyledAttributes.getResourceId(3, -1));
            this.f46053e = intArray;
            if (intArray.length == 0) {
                throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(8)) {
            this.f46054f = typedArrayObtainStyledAttributes.getColor(8, -1);
        } else {
            this.f46054f = this.f46053e[0];
            TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(new int[]{android.R.attr.disabledAlpha});
            float f10 = typedArrayObtainStyledAttributes2.getFloat(0, 0.2f);
            typedArrayObtainStyledAttributes2.recycle();
            this.f46054f = nc.a(this.f46054f, (int) (f10 * 255.0f));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final int a() {
        return this.f46052d ? (int) (this.f46049a * this.f46051c) : this.f46050b;
    }

    public final boolean b(boolean z5) {
        if (this.f46059l > 0) {
            if (z5 || this.k <= 0) {
                if (z5 && this.f46058j > 0) {
                }
            }
            return true;
        }
        return false;
    }

    public boolean c() {
        return this.f46052d && this.f46051c == 0.5f;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void d() {
        if (this.f46057i < 0) {
            throw new IllegalArgumentException("indicatorTrackGapSize must be >= 0.");
        }
    }
}
