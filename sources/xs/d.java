package xs;

import com.google.protobuf.e2;
import com.google.protobuf.h0;
import com.google.protobuf.k0;
import com.google.protobuf.l0;
import com.google.protobuf.x1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends l0 implements x1 {
    private static final d DEFAULT_INSTANCE;
    public static final int EMAIL_FIELD_NUMBER = 3;
    public static final int LAST_PROFILE_IMAGE_UPDATED_TIMESTAMP_FIELD_NUMBER = 4;
    public static final int NAME_FIELD_NUMBER = 2;
    private static volatile e2 PARSER = null;
    public static final int USER_ID_FIELD_NUMBER = 1;
    private long lastProfileImageUpdatedTimestamp_;
    private String userId_ = "";
    private String name_ = "";
    private String email_ = "";

    static {
        d dVar = new d();
        DEFAULT_INSTANCE = dVar;
        l0.registerDefaultInstance(d.class, dVar);
    }

    public static void l(d dVar, String str) {
        dVar.getClass();
        str.getClass();
        dVar.email_ = str;
    }

    public static void m(d dVar, long j11) {
        dVar.lastProfileImageUpdatedTimestamp_ = j11;
    }

    public static void n(d dVar, String str) {
        dVar.getClass();
        str.getClass();
        dVar.name_ = str;
    }

    public static void o(d dVar, String str) {
        dVar.getClass();
        str.getClass();
        dVar.userId_ = str;
    }

    public static c p() {
        return (c) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(k0 k0Var, Object obj, Object obj2) {
        e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\u0002", new Object[]{"userId_", "name_", "email_", "lastProfileImageUpdatedTimestamp_"});
            case 3:
                return new d();
            case 4:
                return new c(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (d.class) {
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

    public final String getEmail() {
        return this.email_;
    }

    public final long getLastProfileImageUpdatedTimestamp() {
        return this.lastProfileImageUpdatedTimestamp_;
    }

    public final String getName() {
        return this.name_;
    }

    public final String getUserId() {
        return this.userId_;
    }
}
