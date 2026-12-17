package nr;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 extends com.google.protobuf.l0 implements com.google.protobuf.x1 {
    private static final c0 DEFAULT_INSTANCE;
    public static final int DISPLAY_STYLE_FIELD_NUMBER = 3;
    public static final int ICON_DRAWABLE_RES_FIELD_NUMBER = 4;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int MESSAGE_FIELD_NUMBER = 2;
    private static volatile com.google.protobuf.e2 PARSER = null;
    public static final int SHOW_PROGRESS_BAR_FIELD_NUMBER = 5;
    public static final int SHOW_SCAN_ANIMATION_FIELD_NUMBER = 6;
    private int displayStyle_;
    private Object icon_;
    private int iconCase_ = 0;
    private String id_ = "";
    private String message_ = "";

    static {
        c0 c0Var = new c0();
        DEFAULT_INSTANCE = c0Var;
        com.google.protobuf.l0.registerDefaultInstance(c0.class, c0Var);
    }

    public static void l(c0 c0Var, d0 d0Var) {
        c0Var.getClass();
        c0Var.displayStyle_ = d0Var.getNumber();
    }

    public static void m(c0 c0Var, String str) {
        c0Var.getClass();
        str.getClass();
        c0Var.id_ = str;
    }

    public static void n(c0 c0Var, String str) {
        c0Var.getClass();
        str.getClass();
        c0Var.message_ = str;
    }

    public static void o(c0 c0Var) {
        c0Var.iconCase_ = 5;
        c0Var.icon_ = Boolean.TRUE;
    }

    public static void p(c0 c0Var) {
        c0Var.iconCase_ = 6;
        c0Var.icon_ = Boolean.TRUE;
    }

    public static c0 q() {
        return DEFAULT_INSTANCE;
    }

    public static b0 x() {
        return (b0) DEFAULT_INSTANCE.createBuilder();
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\f\u00047\u0000\u0005:\u0000\u0006:\u0000", new Object[]{"icon_", "iconCase_", "id_", "message_", "displayStyle_"});
            case 3:
                return new c0();
            case 4:
                return new b0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (c0.class) {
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

    public final d0 r() {
        d0 d0Var;
        int i11 = this.displayStyle_;
        if (i11 == 0) {
            d0Var = d0.NOTE_IN_PROGRESS_OPERATION_DISPLAY_STYLE_UNKNOWN;
        } else if (i11 != 1) {
            d0Var = i11 != 2 ? null : d0.NOTE_IN_PROGRESS_OPERATION_DISPLAY_STYLE_CONTINUOUS;
        } else {
            d0Var = d0.NOTE_IN_PROGRESS_OPERATION_DISPLAY_STYLE_ONE_OFF;
        }
        if (d0Var == null) {
            d0Var = d0.UNRECOGNIZED;
        }
        return d0Var;
    }

    public final int s() {
        if (this.iconCase_ == 4) {
            return ((Integer) this.icon_).intValue();
        }
        return 0;
    }

    public final String t() {
        return this.message_;
    }

    public final boolean u() {
        if (this.iconCase_ == 5) {
            return ((Boolean) this.icon_).booleanValue();
        }
        return false;
    }

    public final boolean v() {
        if (this.iconCase_ == 6) {
            return ((Boolean) this.icon_).booleanValue();
        }
        return false;
    }

    public final boolean w() {
        return this.iconCase_ == 4;
    }
}
