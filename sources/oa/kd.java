package oa;

import android.content.Context;
import android.util.TypedValue;
import com.yygg.note.app.R;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class kd {
    public static TypedValue a(Context context, int i11) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i11, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean b(Context context, int i11, boolean z5) {
        TypedValue typedValueA = a(context, i11);
        if (typedValueA == null || typedValueA.type != 18) {
            return z5;
        }
        return typedValueA.data != 0;
    }

    public static int c(Context context) {
        TypedValue typedValueA = a(context, R.attr.minTouchTargetSize);
        return (int) ((typedValueA == null || typedValueA.type != 5) ? context.getResources().getDimension(R.dimen.mtrl_min_touch_target_size) : typedValueA.getDimension(context.getResources().getDisplayMetrics()));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static TypedValue d(Context context, int i11, String str) {
        TypedValue typedValueA = a(context, i11);
        if (typedValueA != null) {
            return typedValueA;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i11)));
    }
}
