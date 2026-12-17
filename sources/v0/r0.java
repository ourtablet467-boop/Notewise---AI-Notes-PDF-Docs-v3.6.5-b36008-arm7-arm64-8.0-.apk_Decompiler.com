package v0;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r0 extends Lambda implements d50.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r0 f41898b = new r0(1);

    @Override // d50.a
    public final Object invoke(Object obj) {
        View view = (View) obj;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            return new s0(viewGroup);
        }
        return null;
    }
}
