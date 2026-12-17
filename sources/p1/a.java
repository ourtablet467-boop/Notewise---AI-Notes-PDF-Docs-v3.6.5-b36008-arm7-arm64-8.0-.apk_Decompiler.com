package p1;

import android.text.Editable;
import n1.t;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f34073a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile a f34074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Class f34075c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = f34075c;
        return cls != null ? new t(cls, charSequence) : super.newEditable(charSequence);
    }
}
