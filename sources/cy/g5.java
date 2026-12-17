package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class g5 extends com.google.protobuf.l0 implements com.google.protobuf.x1 {
    private static final g5 DEFAULT_INSTANCE;
    public static final int ORIGINAL_FILE_NAME_FIELD_NUMBER = 3;
    public static final int PAGE_COUNT_FIELD_NUMBER = 2;
    private static volatile com.google.protobuf.e2 PARSER = null;
    public static final int PDF_ID_FIELD_NUMBER = 1;
    public static final int SIZE_IN_BYTES_FIELD_NUMBER = 4;
    public static final int SOURCE_FIELD_NUMBER = 6;
    public static final int TEMPLATE_FIELD_NUMBER = 5;
    private int pageCount_;
    private long sizeInBytes_;
    private int source_;
    private String pdfId_ = "";
    private String originalFileName_ = "";
    private com.google.protobuf.e1 template_ = com.google.protobuf.l0.emptyProtobufList();

    static {
        g5 g5Var = new g5();
        DEFAULT_INSTANCE = g5Var;
        com.google.protobuf.l0.registerDefaultInstance(g5.class, g5Var);
    }

    public static void l(g5 g5Var, e5 e5Var) {
        g5Var.getClass();
        e5Var.getClass();
        com.google.protobuf.e1 e1Var = g5Var.template_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            g5Var.template_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
        g5Var.template_.add(e5Var);
    }

    public static void m(g5 g5Var, String str) {
        g5Var.getClass();
        str.getClass();
        g5Var.originalFileName_ = str;
    }

    public static void n(g5 g5Var, int i11) {
        g5Var.pageCount_ = i11;
    }

    public static void o(g5 g5Var, String str) {
        g5Var.getClass();
        str.getClass();
        g5Var.pdfId_ = str;
    }

    public static void p(g5 g5Var, long j11) {
        g5Var.sizeInBytes_ = j11;
    }

    public static void q(g5 g5Var, l5 l5Var) {
        g5Var.getClass();
        g5Var.source_ = l5Var.getNumber();
    }

    public static f5 x() {
        return (f5) DEFAULT_INSTANCE.createBuilder();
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0001\u0000\u0001Ȉ\u0002\u0004\u0003Ȉ\u0004\u0002\u0005\u001b\u0006\f", new Object[]{"pdfId_", "pageCount_", "originalFileName_", "sizeInBytes_", "template_", e5.class, "source_"});
            case 3:
                return new g5();
            case 4:
                return new f5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (g5.class) {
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

    public final String r() {
        return this.originalFileName_;
    }

    public final int s() {
        return this.pageCount_;
    }

    public final String t() {
        return this.pdfId_;
    }

    public final l5 u() {
        l5 l5VarA = l5.a(this.source_);
        if (l5VarA == null) {
            l5VarA = l5.UNRECOGNIZED;
        }
        return l5VarA;
    }

    public final e5 v(int i11) {
        return (e5) this.template_.get(i11);
    }

    public final int w() {
        return this.template_.size();
    }
}
