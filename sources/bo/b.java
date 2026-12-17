package bo;

import com.google.protobuf.e2;
import com.google.protobuf.x1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends com.google.protobuf.l0 implements x1 {
    private static final b DEFAULT_INSTANCE;
    public static final int HEIGHT_FIELD_NUMBER = 3;
    private static volatile e2 PARSER = null;
    public static final int PDF_ID_FIELD_NUMBER = 1;
    public static final int WIDTH_FIELD_NUMBER = 2;
    private int height_;
    private String pdfId_ = "";
    private int width_;

    static {
        b bVar = new b();
        DEFAULT_INSTANCE = bVar;
        com.google.protobuf.l0.registerDefaultInstance(b.class, bVar);
    }

    public static void l(b bVar, int i11) {
        bVar.height_ = i11;
    }

    public static void m(b bVar, String str) {
        bVar.getClass();
        str.getClass();
        bVar.pdfId_ = str;
    }

    public static void n(b bVar, int i11) {
        bVar.width_ = i11;
    }

    public static b o() {
        return DEFAULT_INSTANCE;
    }

    public static a q() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static b r(byte[] bArr) {
        return (b) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003\u0004", new Object[]{"pdfId_", "width_", "height_"});
            case 3:
                return new b();
            case 4:
                return new a(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (b.class) {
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

    public final int getHeight() {
        return this.height_;
    }

    public final int getWidth() {
        return this.width_;
    }

    public final String p() {
        return this.pdfId_;
    }
}
