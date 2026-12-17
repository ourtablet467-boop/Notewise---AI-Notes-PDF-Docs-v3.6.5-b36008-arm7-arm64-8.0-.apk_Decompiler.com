package rn;

import c3.lLkm.QMGcFKCmWznq;
import com.google.protobuf.e2;
import com.google.protobuf.h0;
import com.google.protobuf.k0;
import com.google.protobuf.l0;
import com.google.protobuf.x1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends l0 implements x1 {
    public static final int COLOR_HEX_FIELD_NUMBER = 5;
    private static final h DEFAULT_INSTANCE;
    public static final int EMAIL_FIELD_NUMBER = 3;
    public static final int NAME_FIELD_NUMBER = 2;
    private static volatile e2 PARSER = null;
    public static final int PROFILE_LAST_UPDATED_TIMESTAMP_FIELD_NUMBER = 4;
    public static final int USER_ID_FIELD_NUMBER = 1;
    private long profileLastUpdatedTimestamp_;
    private String userId_ = "";
    private String name_ = "";
    private String email_ = "";
    private String colorHex_ = "";

    static {
        h hVar = new h();
        DEFAULT_INSTANCE = hVar;
        l0.registerDefaultInstance(h.class, hVar);
    }

    public static void l(h hVar, String str) {
        hVar.getClass();
        str.getClass();
        hVar.colorHex_ = str;
    }

    public static void m(h hVar, String str) {
        hVar.getClass();
        str.getClass();
        hVar.email_ = str;
    }

    public static void n(h hVar, String str) {
        hVar.getClass();
        str.getClass();
        hVar.name_ = str;
    }

    public static void o(h hVar, long j11) {
        hVar.profileLastUpdatedTimestamp_ = j11;
    }

    public static void p(h hVar, String str) {
        hVar.getClass();
        str.getClass();
        hVar.userId_ = str;
    }

    public static h r() {
        return DEFAULT_INSTANCE;
    }

    public static g t() {
        return (g) DEFAULT_INSTANCE.createBuilder();
    }

    public final String getEmail() {
        return this.email_;
    }

    public final String getName() {
        return this.name_;
    }

    public final String getUserId() {
        return this.userId_;
    }

    public final String q() {
        return this.colorHex_;
    }

    public final long s() {
        return this.profileLastUpdatedTimestamp_;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(k0 k0Var, Object obj, Object obj2) {
        e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\u0002\u0005Ȉ", new Object[]{QMGcFKCmWznq.CfrZZWqPSIxGK, "name_", "email_", "profileLastUpdatedTimestamp_", "colorHex_"});
            case 3:
                return new h();
            case 4:
                return new g(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (h.class) {
                    try {
                        h0Var = PARSER;
                        if (h0Var == null) {
                            h0Var = new h0(DEFAULT_INSTANCE);
                            PARSER = h0Var;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return h0Var;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
