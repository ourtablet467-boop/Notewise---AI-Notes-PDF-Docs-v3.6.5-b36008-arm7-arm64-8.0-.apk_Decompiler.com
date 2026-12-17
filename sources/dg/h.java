package dg;

import com.google.protobuf.u0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h implements u0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f16953b = new h(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f16954c = new h(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f16955d = new h(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f16956e = new h(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h f16957f = new h(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16958a;

    public /* synthetic */ h(int i11) {
        this.f16958a = i11;
    }

    @Override // com.google.protobuf.u0
    public final boolean isInRange(int i11) {
        i iVar;
        s sVar;
        f0 f0Var;
        switch (this.f16958a) {
            case 0:
                if (i11 == 0) {
                    iVar = i.APPLICATION_PROCESS_STATE_UNKNOWN;
                } else if (i11 == 1) {
                    iVar = i.FOREGROUND;
                } else if (i11 != 2) {
                    iVar = i11 != 3 ? null : i.FOREGROUND_BACKGROUND;
                } else {
                    iVar = i.BACKGROUND;
                }
                return iVar != null;
            case 1:
                return r.a(i11) != null;
            case 2:
                if (i11 != 0) {
                    sVar = i11 != 1 ? null : s.GENERIC_CLIENT_ERROR;
                } else {
                    sVar = s.NETWORK_CLIENT_ERROR_REASON_UNKNOWN;
                }
                return sVar != null;
            case 3:
                return a0.a(i11) != null;
            default:
                if (i11 != 0) {
                    f0Var = i11 != 1 ? null : f0.FL_LEGACY_V1;
                } else {
                    f0Var = f0.SOURCE_UNKNOWN;
                }
                return f0Var != null;
        }
    }
}
