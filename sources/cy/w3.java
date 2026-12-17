package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class w3 extends com.google.protobuf.l0 implements com.google.protobuf.x1 {
    private static final w3 DEFAULT_INSTANCE;
    public static final int DISPLAY_PAGE_SIZE_INFO_FIELD_NUMBER = 12;
    public static final int IS_BOOKMARKED_FIELD_NUMBER = 6;
    public static final int IS_DELETED_FIELD_NUMBER = 13;
    public static final int LAST_SYNC_TIMESTAMP_FIELD_NUMBER = 8;
    public static final int LAST_UPDATED_TIMESTAMP_FIELD_NUMBER = 5;
    public static final int NOTE_ID_FIELD_NUMBER = 2;
    public static final int ORDER_FIELD_NUMBER = 4;
    public static final int PAGE_ID_FIELD_NUMBER = 1;
    public static final int PAGE_NUMBER_FIELD_NUMBER = 3;
    public static final int PAGE_TEMPLATE_FIELD_NUMBER = 9;
    private static volatile com.google.protobuf.e2 PARSER = null;
    public static final int PDF_INFO_FIELD_NUMBER = 7;
    public static final int ROTATION_FIELD_NUMBER = 11;
    public static final int ROTATION_LEGACY_FIELD_NUMBER = 10;
    private int bitField0_;
    private s4 displayPageSizeInfo_;
    private boolean isBookmarked_;
    private boolean isDeleted_;
    private long lastSyncTimestamp_;
    private long lastUpdatedTimestamp_;
    private double order_;
    private int pageNumber_;
    private x4 pageTemplate_;
    private k5 pdfInfo_;
    private int rotationLegacy_;
    private int rotation_;
    private String pageId_ = "";
    private String noteId_ = "";

    static {
        w3 w3Var = new w3();
        DEFAULT_INSTANCE = w3Var;
        com.google.protobuf.l0.registerDefaultInstance(w3.class, w3Var);
    }

    public static v3 K() {
        return (v3) DEFAULT_INSTANCE.createBuilder();
    }

    public static void l(w3 w3Var) {
        w3Var.bitField0_ &= -3;
        w3Var.lastSyncTimestamp_ = 0L;
    }

    public static void m(w3 w3Var, s4 s4Var) {
        w3Var.getClass();
        s4Var.getClass();
        w3Var.displayPageSizeInfo_ = s4Var;
        w3Var.bitField0_ |= 8;
    }

    public static void n(w3 w3Var, boolean z5) {
        w3Var.isBookmarked_ = z5;
    }

    public static void o(w3 w3Var, boolean z5) {
        w3Var.isDeleted_ = z5;
    }

    public static void p(w3 w3Var, long j11) {
        w3Var.bitField0_ |= 2;
        w3Var.lastSyncTimestamp_ = j11;
    }

    public static void q(w3 w3Var, long j11) {
        w3Var.lastUpdatedTimestamp_ = j11;
    }

    public static void r(w3 w3Var, String str) {
        w3Var.getClass();
        str.getClass();
        w3Var.noteId_ = str;
    }

    public static void s(w3 w3Var, double d11) {
        w3Var.order_ = d11;
    }

    public static void t(w3 w3Var, String str) {
        w3Var.getClass();
        str.getClass();
        w3Var.pageId_ = str;
    }

    public static void u(w3 w3Var, int i11) {
        w3Var.pageNumber_ = i11;
    }

    public static void v(w3 w3Var, x4 x4Var) {
        w3Var.getClass();
        x4Var.getClass();
        w3Var.pageTemplate_ = x4Var;
        w3Var.bitField0_ |= 4;
    }

    public static void w(w3 w3Var, k5 k5Var) {
        w3Var.getClass();
        k5Var.getClass();
        w3Var.pdfInfo_ = k5Var;
        w3Var.bitField0_ |= 1;
    }

    public static void x(w3 w3Var, u5 u5Var) {
        w3Var.getClass();
        w3Var.rotation_ = u5Var.getNumber();
    }

    public static void y(w3 w3Var, u5 u5Var) {
        w3Var.getClass();
        w3Var.rotationLegacy_ = u5Var.getNumber();
    }

    public static w3 z() {
        return DEFAULT_INSTANCE;
    }

    public final s4 A() {
        s4 s4VarQ = this.displayPageSizeInfo_;
        if (s4VarQ == null) {
            s4VarQ = s4.q();
        }
        return s4VarQ;
    }

    public final boolean B() {
        return this.isBookmarked_;
    }

    public final long C() {
        return this.lastSyncTimestamp_;
    }

    public final double D() {
        return this.order_;
    }

    public final x4 E() {
        x4 x4VarI = this.pageTemplate_;
        if (x4VarI == null) {
            x4VarI = x4.I();
        }
        return x4VarI;
    }

    public final k5 F() {
        k5 k5VarN = this.pdfInfo_;
        if (k5VarN == null) {
            k5VarN = k5.n();
        }
        return k5VarN;
    }

    public final u5 G() {
        u5 u5VarA = u5.a(this.rotation_);
        if (u5VarA == null) {
            u5VarA = u5.UNRECOGNIZED;
        }
        return u5VarA;
    }

    public final u5 H() {
        u5 u5VarA = u5.a(this.rotationLegacy_);
        if (u5VarA == null) {
            u5VarA = u5.UNRECOGNIZED;
        }
        return u5VarA;
    }

    public final boolean I() {
        return (this.bitField0_ & 2) != 0;
    }

    public final boolean J() {
        return (this.bitField0_ & 1) != 0;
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\r\u0000\u0001\u0001\r\r\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u0004\u0004\u0000\u0005\u0002\u0006\u0007\u0007ဉ\u0000\bဂ\u0001\tဉ\u0002\n\f\u000b\f\fဉ\u0003\r\u0007", new Object[]{"bitField0_", "pageId_", "noteId_", "pageNumber_", "order_", "lastUpdatedTimestamp_", "isBookmarked_", "pdfInfo_", "lastSyncTimestamp_", "pageTemplate_", "rotationLegacy_", "rotation_", "displayPageSizeInfo_", "isDeleted_"});
            case 3:
                return new w3();
            case 4:
                return new v3(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (w3.class) {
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

    public final long getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp_;
    }

    public final String getNoteId() {
        return this.noteId_;
    }

    public final String getPageId() {
        return this.pageId_;
    }

    public final int getPageNumber() {
        return this.pageNumber_;
    }
}
