package com.yygg.note.app.api.dto.proto;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.e2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class l0 extends com.google.protobuf.l0 implements m0 {
    private static final l0 DEFAULT_INSTANCE;
    public static final int HEIGHT_FIELD_NUMBER = 4;
    private static volatile e2 PARSER = null;
    public static final int WIDTH_FIELD_NUMBER = 3;
    public static final int X_FIELD_NUMBER = 1;
    public static final int Y_FIELD_NUMBER = 2;
    private double height_;
    private double width_;
    private double x_;
    private double y_;

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a extends com.google.protobuf.g0 implements m0 {
        public /* synthetic */ a(int i11) {
            this();
        }

        public a clearHeight() {
            copyOnWrite();
            ((l0) this.instance).clearHeight();
            return this;
        }

        public a clearWidth() {
            copyOnWrite();
            ((l0) this.instance).clearWidth();
            return this;
        }

        public a clearX() {
            copyOnWrite();
            ((l0) this.instance).clearX();
            return this;
        }

        public a clearY() {
            copyOnWrite();
            ((l0) this.instance).clearY();
            return this;
        }

        @Override // com.yygg.note.app.api.dto.proto.m0
        public double getHeight() {
            return ((l0) this.instance).getHeight();
        }

        @Override // com.yygg.note.app.api.dto.proto.m0
        public double getWidth() {
            return ((l0) this.instance).getWidth();
        }

        @Override // com.yygg.note.app.api.dto.proto.m0
        public double getX() {
            return ((l0) this.instance).getX();
        }

        @Override // com.yygg.note.app.api.dto.proto.m0
        public double getY() {
            return ((l0) this.instance).getY();
        }

        public a setHeight(double d11) {
            copyOnWrite();
            ((l0) this.instance).setHeight(d11);
            return this;
        }

        public a setWidth(double d11) {
            copyOnWrite();
            ((l0) this.instance).setWidth(d11);
            return this;
        }

        public a setX(double d11) {
            copyOnWrite();
            ((l0) this.instance).setX(d11);
            return this;
        }

        public a setY(double d11) {
            copyOnWrite();
            ((l0) this.instance).setY(d11);
            return this;
        }

        private a() {
            super(l0.DEFAULT_INSTANCE);
        }
    }

    static {
        l0 l0Var = new l0();
        DEFAULT_INSTANCE = l0Var;
        com.google.protobuf.l0.registerDefaultInstance(l0.class, l0Var);
    }

    private l0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHeight() {
        this.height_ = 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWidth() {
        this.width_ = 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearX() {
        this.x_ = 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearY() {
        this.y_ = 0.0d;
    }

    public static l0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static l0 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (l0) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static l0 parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (l0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static e2 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeight(double d11) {
        this.height_ = d11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWidth(double d11) {
        this.width_ = d11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setX(double d11) {
        this.x_ = d11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setY(double d11) {
        this.y_ = d11;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(com.google.protobuf.k0 k0Var, Object obj, Object obj2) {
        e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0000\u0002\u0000\u0003\u0000\u0004\u0000", new Object[]{"x_", "y_", "width_", "height_"});
            case 3:
                return new l0();
            case 4:
                return new a(0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (l0.class) {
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

    @Override // com.yygg.note.app.api.dto.proto.m0
    public double getHeight() {
        return this.height_;
    }

    @Override // com.yygg.note.app.api.dto.proto.m0
    public double getWidth() {
        return this.width_;
    }

    @Override // com.yygg.note.app.api.dto.proto.m0
    public double getX() {
        return this.x_;
    }

    @Override // com.yygg.note.app.api.dto.proto.m0
    public double getY() {
        return this.y_;
    }

    public static a newBuilder(l0 l0Var) {
        return (a) DEFAULT_INSTANCE.createBuilder(l0Var);
    }

    public static l0 parseDelimitedFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (l0) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static l0 parseFrom(ByteBuffer byteBuffer, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (l0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer, zVar);
    }

    public static l0 parseFrom(com.google.protobuf.m mVar) throws InvalidProtocolBufferException {
        return (l0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar);
    }

    public static l0 parseFrom(com.google.protobuf.m mVar, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (l0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar, zVar);
    }

    public static l0 parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (l0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static l0 parseFrom(byte[] bArr, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (l0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr, zVar);
    }

    public static l0 parseFrom(InputStream inputStream) throws IOException {
        return (l0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static l0 parseFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (l0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static l0 parseFrom(com.google.protobuf.r rVar) throws IOException {
        return (l0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar);
    }

    public static l0 parseFrom(com.google.protobuf.r rVar, com.google.protobuf.z zVar) throws IOException {
        return (l0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar, zVar);
    }
}
