package kc;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import n.c;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f26241a = {R.attr.theme, com.yygg.note.app.R.attr.theme};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f26242b = {com.yygg.note.app.R.attr.materialThemeOverlay};

    public static Context a(Context context, AttributeSet attributeSet, int i11, int i12) {
        return b(context, attributeSet, i11, i12, new int[0]);
    }

    public static Context b(Context context, AttributeSet attributeSet, int i11, int i12, int[] iArr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f26242b, i11, i12);
        int[] iArr2 = {typedArrayObtainStyledAttributes.getResourceId(0, 0)};
        typedArrayObtainStyledAttributes.recycle();
        int i13 = iArr2[0];
        boolean z5 = (context instanceof c) && ((c) context).f29523a == i13;
        if (i13 == 0 || z5) {
            return context;
        }
        c cVar = new c(context, i13);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        if (iArr.length > 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i11, i12);
            for (int i14 = 0; i14 < iArr.length; i14++) {
                iArr3[i14] = typedArrayObtainStyledAttributes2.getResourceId(i14, 0);
            }
            typedArrayObtainStyledAttributes2.recycle();
        }
        for (int i15 = 0; i15 < length; i15++) {
            int i16 = iArr3[i15];
            if (i16 != 0) {
                cVar.getTheme().applyStyle(i16, true);
            }
        }
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, f26241a);
        int resourceId = typedArrayObtainStyledAttributes3.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(1, 0);
        typedArrayObtainStyledAttributes3.recycle();
        if (resourceId == 0) {
            resourceId = resourceId2;
        }
        if (resourceId != 0) {
            cVar.getTheme().applyStyle(resourceId, true);
        }
        return cVar;
    }
}
