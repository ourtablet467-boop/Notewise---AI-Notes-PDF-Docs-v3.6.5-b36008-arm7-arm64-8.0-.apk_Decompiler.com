package l10;

import java.util.logging.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class m implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f26925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Logger f26926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f26927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ m[] f26928e;

    static {
        m mVar = new m("INSTANCE", 0);
        f26925b = mVar;
        f26928e = new m[]{mVar};
        f26926c = Logger.getLogger(m.class.getName());
        f26927d = new ThreadLocal();
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f26928e.clone();
    }

    @Override // l10.b
    public final f b(a aVar) {
        a aVarCurrent = current();
        if (aVar == aVarCurrent) {
            return k.f26919b;
        }
        f26927d.set(aVar);
        return new l(this, aVarCurrent, aVar);
    }

    @Override // l10.b
    public final a current() {
        return (a) f26927d.get();
    }
}
