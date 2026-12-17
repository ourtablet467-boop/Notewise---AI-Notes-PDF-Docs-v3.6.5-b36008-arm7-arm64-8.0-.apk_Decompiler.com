package m2;

import android.os.Bundle;
import android.text.Spanned;
import n2.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f28314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f28315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f28316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f28317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f28318e;

    static {
        String str = d0.f29648a;
        f28314a = Integer.toString(0, 36);
        f28315b = Integer.toString(1, 36);
        f28316c = Integer.toString(2, 36);
        f28317d = Integer.toString(3, 36);
        f28318e = Integer.toString(4, 36);
    }

    public static Bundle a(Spanned spanned, Object obj, int i11, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f28314a, spanned.getSpanStart(obj));
        bundle2.putInt(f28315b, spanned.getSpanEnd(obj));
        bundle2.putInt(f28316c, spanned.getSpanFlags(obj));
        bundle2.putInt(f28317d, i11);
        if (bundle != null) {
            bundle2.putBundle(f28318e, bundle);
        }
        return bundle2;
    }
}
