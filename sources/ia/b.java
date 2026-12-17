package ia;

import android.view.accessibility.AccessibilityNodeInfo;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements rc.m, x50.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Class f23227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f23228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Method f23229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Method f23230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Method f23231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Method f23232g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Method f23233h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Method f23234i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f23235a;

    public /* synthetic */ b(Object obj) {
        this.f23235a = obj;
    }

    public static b b(int i11, int i12, int i13) {
        return new b(AccessibilityNodeInfo.CollectionInfo.obtain(i11, i12, false, i13));
    }

    @Override // rc.p
    public Object a() {
        return this.f23235a;
    }
}
