package bo;

import com.google.protobuf.e2;
import com.google.protobuf.x1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends com.google.protobuf.l0 implements x1 {
    private static final l DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int PAGE_ID_FIELD_NUMBER = 3;
    public static final int PARENT_ID_FIELD_NUMBER = 2;
    private static volatile e2 PARSER = null;
    public static final int TITLE_FIELD_NUMBER = 4;
    private int bitField0_;
    private String id_ = "";
    private String parentId_ = "";
    private String pageId_ = "";
    private String title_ = "";

    static {
        l lVar = new l();
        DEFAULT_INSTANCE = lVar;
        com.google.protobuf.l0.registerDefaultInstance(l.class, lVar);
    }

    public static void l(l lVar) {
        lVar.bitField0_ &= -2;
        lVar.parentId_ = DEFAULT_INSTANCE.parentId_;
    }

    public static void m(l lVar, String str) {
        lVar.getClass();
        str.getClass();
        lVar.id_ = str;
    }

    public static void n(l lVar, String str) {
        lVar.getClass();
        str.getClass();
        lVar.pageId_ = str;
    }

    public static void o(l lVar, String str) {
        lVar.getClass();
        str.getClass();
        lVar.bitField0_ |= 1;
        lVar.parentId_ = str;
    }

    public static void p(l lVar, String str) {
        lVar.getClass();
        str.getClass();
        lVar.title_ = str;
    }

    public static k s() {
        return (k) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(com.google.protobuf.k0 k0Var, Object obj, Object obj2) {
        e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002ለ\u0000\u0003Ȉ\u0004Ȉ", new Object[]{"bitField0_", "id_", "parentId_", "pageId_", "title_"});
            case 3:
                return new l();
            case 4:
                return new k(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (l.class) {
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
}
