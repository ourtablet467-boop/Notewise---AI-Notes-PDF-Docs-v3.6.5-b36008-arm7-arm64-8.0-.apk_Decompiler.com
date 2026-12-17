package na;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class nc {
    public static int a(int i11, int i12) {
        return m0.a.h(i11, (Color.alpha(i11) * i12) / 255);
    }

    public static int b(Context context, int i11, int i12) {
        Integer numValueOf;
        TypedValue typedValueA = oa.kd.a(context, i11);
        if (typedValueA != null) {
            int i13 = typedValueA.resourceId;
            numValueOf = Integer.valueOf(i13 != 0 ? context.getColor(i13) : typedValueA.data);
        } else {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i12;
    }

    public static int c(Context context, int i11, String str) {
        TypedValue typedValueD = oa.kd.d(context, i11, str);
        int i12 = typedValueD.resourceId;
        return i12 != 0 ? context.getColor(i12) : typedValueD.data;
    }

    public static int d(View view, int i11) {
        Context context = view.getContext();
        TypedValue typedValueD = oa.kd.d(view.getContext(), i11, view.getClass().getCanonicalName());
        int i12 = typedValueD.resourceId;
        return i12 != 0 ? context.getColor(i12) : typedValueD.data;
    }

    public static boolean e(int i11) {
        return i11 != 0 && m0.a.d(i11) > 0.5d;
    }

    public static int f(int i11, float f10, int i12) {
        return m0.a.e(m0.a.h(i12, Math.round(Color.alpha(i12) * f10)), i11);
    }
}
