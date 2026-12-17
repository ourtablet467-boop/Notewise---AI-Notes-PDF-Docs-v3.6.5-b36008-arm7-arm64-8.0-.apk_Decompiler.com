package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f2 extends com.google.protobuf.l0 implements com.google.protobuf.x1 {
    public static final int CREATION_TIMESTAMP_FIELD_NUMBER = 5;
    private static final f2 DEFAULT_INSTANCE;
    public static final int DISPLAY_COLOR_FIELD_NUMBER = 7;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int IS_ROOT_FIELD_NUMBER = 3;
    public static final int LAST_UPDATED_TIMESTAMP_FIELD_NUMBER = 6;
    public static final int NAME_FIELD_NUMBER = 2;
    public static final int PARENT_FOLDER_ID_FIELD_NUMBER = 4;
    private static volatile com.google.protobuf.e2 PARSER = null;
    public static final int SCHEDULED_DELETION_TIMESTAMP_FIELD_NUMBER = 8;
    private int bitField0_;
    private long creationTimestamp_;
    private u displayColor_;
    private boolean isRoot_;
    private long lastUpdatedTimestamp_;
    private long scheduledDeletionTimestamp_;
    private String id_ = "";
    private String name_ = "";
    private String parentFolderId_ = "";

    static {
        f2 f2Var = new f2();
        DEFAULT_INSTANCE = f2Var;
        com.google.protobuf.l0.registerDefaultInstance(f2.class, f2Var);
    }

    public static void l(f2 f2Var, long j11) {
        f2Var.creationTimestamp_ = j11;
    }

    public static void m(f2 f2Var, u uVar) {
        f2Var.getClass();
        uVar.getClass();
        f2Var.displayColor_ = uVar;
        f2Var.bitField0_ |= 2;
    }

    public static void n(f2 f2Var, String str) {
        f2Var.getClass();
        str.getClass();
        f2Var.id_ = str;
    }

    public static void o(f2 f2Var, boolean z5) {
        f2Var.isRoot_ = z5;
    }

    public static void p(f2 f2Var, long j11) {
        f2Var.lastUpdatedTimestamp_ = j11;
    }

    public static void q(f2 f2Var, String str) {
        f2Var.getClass();
        str.getClass();
        f2Var.name_ = str;
    }

    public static void r(f2 f2Var, String str) {
        f2Var.getClass();
        str.getClass();
        f2Var.bitField0_ |= 1;
        f2Var.parentFolderId_ = str;
    }

    public static void s(f2 f2Var, long j11) {
        f2Var.scheduledDeletionTimestamp_ = j11;
    }

    public static f2 t() {
        return DEFAULT_INSTANCE;
    }

    public static e2 z() {
        return (e2) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(com.google.protobuf.k0 k0Var, Object obj, Object obj2) {
        com.google.protobuf.e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u0007\u0004ለ\u0000\u0005\u0002\u0006\u0002\u0007ဉ\u0001\b\u0002", new Object[]{"bitField0_", "id_", "name_", "isRoot_", "parentFolderId_", "creationTimestamp_", "lastUpdatedTimestamp_", "displayColor_", "scheduledDeletionTimestamp_"});
            case 3:
                return new f2();
            case 4:
                return new e2(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (f2.class) {
                    try {
                        h0Var = PARSER;
                        if (h0Var == null) {
                            h0Var = new com.google.protobuf.h0(DEFAULT_INSTANCE);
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

    public final long getCreationTimestamp() {
        return this.creationTimestamp_;
    }

    public final String getId() {
        return this.id_;
    }

    public final long getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp_;
    }

    public final String getName() {
        return this.name_;
    }

    public final u u() {
        u uVarN = this.displayColor_;
        if (uVarN == null) {
            uVarN = u.n();
        }
        return uVarN;
    }

    public final boolean v() {
        return this.isRoot_;
    }

    public final String w() {
        return this.parentFolderId_;
    }

    public final long x() {
        return this.scheduledDeletionTimestamp_;
    }

    public final boolean y() {
        return (this.bitField0_ & 1) != 0;
    }
}
