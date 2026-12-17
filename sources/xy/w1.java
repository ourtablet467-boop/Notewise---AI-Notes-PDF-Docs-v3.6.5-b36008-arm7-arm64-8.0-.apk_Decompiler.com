package xy;

import bt.QGKR.VoPyuxrK;
import com.huawei.hms.support.sms.common.IRf.AWAT;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class w1 extends com.google.protobuf.l0 implements com.google.protobuf.x1 {
    private static final w1 DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int PAGE_ID_FIELD_NUMBER = 3;
    public static final int PARENT_ID_FIELD_NUMBER = 2;
    private static volatile com.google.protobuf.e2 PARSER = null;
    public static final int TITLE_FIELD_NUMBER = 4;
    private int bitField0_;
    private String id_ = "";
    private String parentId_ = "";
    private String pageId_ = "";
    private String title_ = "";

    static {
        w1 w1Var = new w1();
        DEFAULT_INSTANCE = w1Var;
        com.google.protobuf.l0.registerDefaultInstance(w1.class, w1Var);
    }

    public static void l(w1 w1Var) {
        w1Var.bitField0_ &= -2;
        w1Var.parentId_ = DEFAULT_INSTANCE.parentId_;
    }

    public static void m(w1 w1Var, String str) {
        w1Var.getClass();
        str.getClass();
        w1Var.id_ = str;
    }

    public static void n(w1 w1Var, String str) {
        w1Var.getClass();
        str.getClass();
        w1Var.pageId_ = str;
    }

    public static void o(w1 w1Var, String str) {
        w1Var.getClass();
        str.getClass();
        w1Var.bitField0_ |= 1;
        w1Var.parentId_ = str;
    }

    public static void p(w1 w1Var, String str) {
        w1Var.getClass();
        str.getClass();
        w1Var.title_ = str;
    }

    public static v1 s() {
        return (v1) DEFAULT_INSTANCE.createBuilder();
    }

    public final String getId() {
        return this.id_;
    }

    public final String getPageId() {
        return this.pageId_;
    }

    public final String getTitle() {
        return this.title_;
    }

    public final String q() {
        return this.parentId_;
    }

    public final boolean r() {
        return (this.bitField0_ & 1) != 0;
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002ለ\u0000\u0003Ȉ\u0004Ȉ", new Object[]{"bitField0_", AWAT.iiNrXDqtOUVvTSl, VoPyuxrK.oBh, "pageId_", "title_"});
            case 3:
                return new w1();
            case 4:
                return new v1(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (w1.class) {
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
}
