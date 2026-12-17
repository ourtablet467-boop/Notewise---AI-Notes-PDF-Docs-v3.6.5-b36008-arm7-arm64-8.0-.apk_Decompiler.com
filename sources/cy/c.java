package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends com.google.protobuf.l0 implements com.google.protobuf.x1 {
    private static final c DEFAULT_INSTANCE;
    public static final int EDITORS_FIELD_NUMBER = 4;
    public static final int IS_PUBLIC_FIELD_NUMBER = 3;
    public static final int NOTE_ID_FIELD_NUMBER = 1;
    public static final int OWNER_ID_FIELD_NUMBER = 2;
    private static volatile com.google.protobuf.e2 PARSER = null;
    public static final int VIEWERS_FIELD_NUMBER = 5;
    private boolean isPublic_;
    private String noteId_ = "";
    private String ownerId_ = "";
    private com.google.protobuf.e1 editors_ = com.google.protobuf.l0.emptyProtobufList();
    private com.google.protobuf.e1 viewers_ = com.google.protobuf.l0.emptyProtobufList();

    static {
        c cVar = new c();
        DEFAULT_INSTANCE = cVar;
        com.google.protobuf.l0.registerDefaultInstance(c.class, cVar);
    }

    public static void l(c cVar, Iterable iterable) {
        com.google.protobuf.e1 e1Var = cVar.editors_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            cVar.editors_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
        com.google.protobuf.c.addAll(iterable, cVar.editors_);
    }

    public static void m(c cVar, Iterable iterable) {
        com.google.protobuf.e1 e1Var = cVar.viewers_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            cVar.viewers_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
        com.google.protobuf.c.addAll(iterable, cVar.viewers_);
    }

    public static void n(c cVar) {
        cVar.getClass();
        cVar.editors_ = com.google.protobuf.l0.emptyProtobufList();
    }

    public static void o(c cVar) {
        cVar.getClass();
        cVar.viewers_ = com.google.protobuf.l0.emptyProtobufList();
    }

    public static void p(c cVar, boolean z5) {
        cVar.isPublic_ = z5;
    }

    public static void q(c cVar, String str) {
        cVar.getClass();
        str.getClass();
        cVar.noteId_ = str;
    }

    public static void r(c cVar, String str) {
        cVar.getClass();
        str.getClass();
        cVar.ownerId_ = str;
    }

    public static c s() {
        return DEFAULT_INSTANCE;
    }

    public static b y() {
        return (b) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(com.google.protobuf.k0 k0Var, Object obj, Object obj2) {
        com.google.protobuf.e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0002\u0000\u0001Ȉ\u0002Ȉ\u0003\u0007\u0004Ț\u0005Ț", new Object[]{"noteId_", "ownerId_", "isPublic_", "editors_", "viewers_"});
            case 3:
                return new c();
            case 4:
                return new b(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (c.class) {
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

    public final String getNoteId() {
        return this.noteId_;
    }

    public final String getOwnerId() {
        return this.ownerId_;
    }

    public final int t() {
        return this.editors_.size();
    }

    public final com.google.protobuf.e1 u() {
        return this.editors_;
    }

    public final boolean v() {
        return this.isPublic_;
    }

    public final int w() {
        return this.viewers_.size();
    }

    public final com.google.protobuf.e1 x() {
        return this.viewers_;
    }
}
