package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class o3 extends com.google.protobuf.l0 implements com.google.protobuf.x1 {
    public static final int CREATION_TIMESTAMP_FIELD_NUMBER = 4;
    private static final o3 DEFAULT_INSTANCE;
    public static final int EDITORS_FIELD_NUMBER = 6;
    public static final int IS_LOCKED_FIELD_NUMBER = 11;
    public static final int LAST_UPDATED_TIMESTAMP_FIELD_NUMBER = 3;
    public static final int NOTE_ID_FIELD_NUMBER = 1;
    public static final int NOTE_NAME_FIELD_NUMBER = 2;
    public static final int OUTLINE_ITEM_FIELD_NUMBER = 8;
    public static final int OWNER_ID_FIELD_NUMBER = 5;
    public static final int PARENT_FOLDER_ID_FIELD_NUMBER = 9;
    private static volatile com.google.protobuf.e2 PARSER = null;
    public static final int SCHEDULED_DELETION_TIMESTAMP_FIELD_NUMBER = 10;
    public static final int VIEWERS_FIELD_NUMBER = 7;
    private int bitField0_;
    private long creationTimestamp_;
    private boolean isLocked_;
    private long lastUpdatedTimestamp_;
    private long scheduledDeletionTimestamp_;
    private String noteId_ = "";
    private String noteName_ = "";
    private String ownerId_ = "";
    private com.google.protobuf.e1 editors_ = com.google.protobuf.l0.emptyProtobufList();
    private com.google.protobuf.e1 viewers_ = com.google.protobuf.l0.emptyProtobufList();
    private com.google.protobuf.e1 outlineItem_ = com.google.protobuf.l0.emptyProtobufList();
    private String parentFolderId_ = "";

    static {
        o3 o3Var = new o3();
        DEFAULT_INSTANCE = o3Var;
        com.google.protobuf.l0.registerDefaultInstance(o3.class, o3Var);
    }

    public static n3 F() {
        return (n3) DEFAULT_INSTANCE.createBuilder();
    }

    public static void l(o3 o3Var, Iterable iterable) {
        com.google.protobuf.e1 e1Var = o3Var.editors_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            o3Var.editors_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
        com.google.protobuf.c.addAll(iterable, o3Var.editors_);
    }

    public static void m(o3 o3Var, Iterable iterable) {
        com.google.protobuf.e1 e1Var = o3Var.outlineItem_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            o3Var.outlineItem_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
        com.google.protobuf.c.addAll(iterable, o3Var.outlineItem_);
    }

    public static void n(o3 o3Var, Iterable iterable) {
        com.google.protobuf.e1 e1Var = o3Var.viewers_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            o3Var.viewers_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
        com.google.protobuf.c.addAll(iterable, o3Var.viewers_);
    }

    public static void o(o3 o3Var, long j11) {
        o3Var.creationTimestamp_ = j11;
    }

    public static void p(o3 o3Var, boolean z5) {
        o3Var.isLocked_ = z5;
    }

    public static void q(o3 o3Var, long j11) {
        o3Var.lastUpdatedTimestamp_ = j11;
    }

    public static void r(o3 o3Var, String str) {
        o3Var.getClass();
        str.getClass();
        o3Var.noteId_ = str;
    }

    public static void s(o3 o3Var, String str) {
        o3Var.getClass();
        str.getClass();
        o3Var.noteName_ = str;
    }

    public static void t(o3 o3Var, String str) {
        o3Var.getClass();
        str.getClass();
        o3Var.bitField0_ |= 1;
        o3Var.ownerId_ = str;
    }

    public static void u(o3 o3Var, String str) {
        o3Var.getClass();
        str.getClass();
        o3Var.bitField0_ |= 2;
        o3Var.parentFolderId_ = str;
    }

    public static void v(o3 o3Var, long j11) {
        o3Var.scheduledDeletionTimestamp_ = j11;
    }

    public static o3 w() {
        return DEFAULT_INSTANCE;
    }

    public final com.google.protobuf.e1 A() {
        return this.outlineItem_;
    }

    public final String B() {
        return this.parentFolderId_;
    }

    public final long C() {
        return this.scheduledDeletionTimestamp_;
    }

    public final int D() {
        return this.viewers_.size();
    }

    public final boolean E() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(com.google.protobuf.k0 k0Var, Object obj, Object obj2) {
        com.google.protobuf.e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0003\u0000\u0001Ȉ\u0002Ȉ\u0003\u0002\u0004\u0002\u0005ለ\u0000\u0006Ț\u0007Ț\b\u001b\tለ\u0001\n\u0002\u000b\u0007", new Object[]{"bitField0_", "noteId_", "noteName_", "lastUpdatedTimestamp_", "creationTimestamp_", "ownerId_", "editors_", "viewers_", "outlineItem_", k0.class, "parentFolderId_", "scheduledDeletionTimestamp_", "isLocked_"});
            case 3:
                return new o3();
            case 4:
                return new n3(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (o3.class) {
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

    public final long getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp_;
    }

    public final String getNoteId() {
        return this.noteId_;
    }

    public final String getOwnerId() {
        return this.ownerId_;
    }

    public final int x() {
        return this.editors_.size();
    }

    public final boolean y() {
        return this.isLocked_;
    }

    public final String z() {
        return this.noteName_;
    }
}
