package v1;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j extends Lambda implements d50.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f41997b = new j(1);

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // d50.a
    public final Object invoke(Object obj) {
        w1.b bVar = (w1.b) obj;
        Intrinsics.checkNotNullParameter(bVar, "$this$null");
        w1.a configAttributes = w1.a.f43738b;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(configAttributes, "configAttributes");
        ((w1.c) bVar.f43742c).getClass();
        Intrinsics.checkNotNullParameter(configAttributes, "configAttributes");
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        EGLConfig eGLConfig = EGL14.eglChooseConfig(EGL14.eglGetDisplay(0), configAttributes.f43739a, 0, eGLConfigArr, 0, 1, new int[]{1}, 0) ? eGLConfigArr[0] : null;
        if (eGLConfig != null) {
            return eGLConfig;
        }
        throw new IllegalStateException("Unable to obtain config for 8 bit EGL configuration");
    }
}
