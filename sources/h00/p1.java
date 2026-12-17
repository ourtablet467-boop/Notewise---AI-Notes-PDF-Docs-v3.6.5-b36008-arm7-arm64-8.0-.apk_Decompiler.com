package h00;

import java.text.MessageFormat;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class p1 extends f00.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f00.e0 f21248d;

    @Override // f00.e
    public final void l(int i11, String str) {
        f00.e0 e0Var = this.f21248d;
        Level levelU = k.u(i11);
        if (m.f21187c.isLoggable(levelU)) {
            m.a(e0Var, levelU, str);
        }
    }

    @Override // f00.e
    public final void m(int i11, String str, Object... objArr) {
        f00.e0 e0Var = this.f21248d;
        Level levelU = k.u(i11);
        if (m.f21187c.isLoggable(levelU)) {
            m.a(e0Var, levelU, MessageFormat.format(str, objArr));
        }
    }
}
