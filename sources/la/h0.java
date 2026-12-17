package la;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class h0 {
    /* JADX WARN: Code duplicated, block: B:13:0x0062 A[PHI: r0
      0x0062: PHI (r0v3 java.lang.Integer) = (r0v2 java.lang.Integer), (r0v13 java.lang.Integer), (r0v14 java.lang.Integer) binds: [B:3:0x001b, B:8:0x0040, B:12:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x00ad A[PHI: r4
      0x00ad: PHI (r4v1 java.lang.Integer) = (r4v0 java.lang.Integer), (r4v5 java.lang.Integer), (r4v6 java.lang.Integer) binds: [B:15:0x0066, B:20:0x008b, B:24:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    public static final void a(TextView textView, fm.a vectorTextViewParams) {
        Drawable drawableA;
        Drawable drawableA2;
        Drawable drawableA3;
        Drawable drawableA4;
        Drawable drawableA5;
        Drawable drawableA6;
        Drawable drawableA7;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(vectorTextViewParams, "vectorTextViewParams");
        Integer numValueOf = vectorTextViewParams.f19322i;
        Integer num = vectorTextViewParams.f19326n;
        Integer num2 = vectorTextViewParams.k;
        Drawable drawableA8 = null;
        if (numValueOf == null) {
            Integer num3 = vectorTextViewParams.f19325m;
            if (num3 != null) {
                numValueOf = Integer.valueOf(textView.getContext().getResources().getDimensionPixelSize(num3.intValue()));
            } else {
                numValueOf = null;
            }
            if (numValueOf == null) {
                if (num != null) {
                    numValueOf = Integer.valueOf(textView.getContext().getResources().getDimensionPixelSize(num.intValue()));
                } else {
                    numValueOf = null;
                }
            }
        }
        Integer numValueOf2 = vectorTextViewParams.f19321h;
        if (numValueOf2 == null) {
            Integer num4 = vectorTextViewParams.f19324l;
            if (num4 != null) {
                numValueOf2 = Integer.valueOf(textView.getContext().getResources().getDimensionPixelSize(num4.intValue()));
            } else {
                numValueOf2 = null;
            }
            if (numValueOf2 == null) {
                if (num != null) {
                    numValueOf2 = Integer.valueOf(textView.getContext().getResources().getDimensionPixelSize(num.intValue()));
                } else {
                    numValueOf2 = null;
                }
            }
        }
        Integer num5 = vectorTextViewParams.f19314a;
        if (num5 != null) {
            drawableA = na.n0.a(textView.getContext(), num5.intValue());
        } else {
            drawableA = null;
        }
        if (drawableA != null) {
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            drawableA2 = g0.a(drawableA, context, numValueOf2, numValueOf);
            g0.b(drawableA2, num2);
        } else {
            drawableA2 = null;
        }
        Integer num6 = vectorTextViewParams.f19315b;
        if (num6 != null) {
            drawableA3 = na.n0.a(textView.getContext(), num6.intValue());
        } else {
            drawableA3 = null;
        }
        if (drawableA3 != null) {
            Context context2 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            drawableA4 = g0.a(drawableA3, context2, numValueOf2, numValueOf);
            g0.b(drawableA4, num2);
        } else {
            drawableA4 = null;
        }
        Integer num7 = vectorTextViewParams.f19316c;
        if (num7 != null) {
            drawableA5 = na.n0.a(textView.getContext(), num7.intValue());
        } else {
            drawableA5 = null;
        }
        if (drawableA5 != null) {
            Context context3 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            drawableA6 = g0.a(drawableA5, context3, numValueOf2, numValueOf);
            g0.b(drawableA6, num2);
        } else {
            drawableA6 = null;
        }
        Integer num8 = vectorTextViewParams.f19317d;
        if (num8 != null) {
            drawableA7 = na.n0.a(textView.getContext(), num8.intValue());
        } else {
            drawableA7 = null;
        }
        if (drawableA7 != null) {
            Context context4 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            drawableA8 = g0.a(drawableA7, context4, numValueOf2, numValueOf);
            g0.b(drawableA8, num2);
        }
        if (vectorTextViewParams.f19318e) {
            textView.setCompoundDrawablesWithIntrinsicBounds(drawableA4, drawableA8, drawableA2, drawableA6);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds(drawableA2, drawableA8, drawableA4, drawableA6);
        }
        Integer num9 = vectorTextViewParams.f19320g;
        if (num9 != null) {
            textView.setCompoundDrawablePadding(num9.intValue());
        } else {
            Integer num10 = vectorTextViewParams.f19323j;
            if (num10 != null) {
                textView.setCompoundDrawablePadding(textView.getContext().getResources().getDimensionPixelSize(num10.intValue()));
            }
        }
        textView.setContentDescription(vectorTextViewParams.f19319f);
    }
}
