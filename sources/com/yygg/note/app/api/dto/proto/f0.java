package com.yygg.note.app.api.dto.proto;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.e2;
import cy.b2;
import cy.c2;
import cy.v1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 extends com.google.protobuf.l0 implements g0 {
    private static final f0 DEFAULT_INSTANCE;
    private static volatile e2 PARSER = null;
    public static final int SKETCH_OPERATION_FIELD_NUMBER = 1;
    public static final int STANDARD_OPERATIONS_FIELD_NUMBER = 2;
    private int bitField0_;
    private z0 sketchOperation_;
    private com.google.protobuf.e1 standardOperations_ = com.google.protobuf.l0.emptyProtobufList();

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a extends com.google.protobuf.g0 implements g0 {
        public /* synthetic */ a(int i11) {
            this();
        }

        public a addAllStandardOperations(Iterable<? extends b2> iterable) {
            copyOnWrite();
            ((f0) this.instance).addAllStandardOperations(iterable);
            return this;
        }

        public a addStandardOperations(b2 b2Var) {
            copyOnWrite();
            ((f0) this.instance).addStandardOperations(b2Var);
            return this;
        }

        public a clearSketchOperation() {
            copyOnWrite();
            ((f0) this.instance).clearSketchOperation();
            return this;
        }

        public a clearStandardOperations() {
            copyOnWrite();
            ((f0) this.instance).clearStandardOperations();
            return this;
        }

        @Override // com.yygg.note.app.api.dto.proto.g0
        public z0 getSketchOperation() {
            return ((f0) this.instance).getSketchOperation();
        }

        @Override // com.yygg.note.app.api.dto.proto.g0
        public b2 getStandardOperations(int i11) {
            return ((f0) this.instance).getStandardOperations(i11);
        }

        @Override // com.yygg.note.app.api.dto.proto.g0
        public int getStandardOperationsCount() {
            return ((f0) this.instance).getStandardOperationsCount();
        }

        @Override // com.yygg.note.app.api.dto.proto.g0
        public List<b2> getStandardOperationsList() {
            return Collections.unmodifiableList(((f0) this.instance).getStandardOperationsList());
        }

        @Override // com.yygg.note.app.api.dto.proto.g0
        public boolean hasSketchOperation() {
            return ((f0) this.instance).hasSketchOperation();
        }

        public a mergeSketchOperation(z0 z0Var) {
            copyOnWrite();
            ((f0) this.instance).mergeSketchOperation(z0Var);
            return this;
        }

        public a removeStandardOperations(int i11) {
            copyOnWrite();
            ((f0) this.instance).removeStandardOperations(i11);
            return this;
        }

        public a setSketchOperation(z0 z0Var) {
            copyOnWrite();
            ((f0) this.instance).setSketchOperation(z0Var);
            return this;
        }

        public a setStandardOperations(int i11, b2 b2Var) {
            copyOnWrite();
            ((f0) this.instance).setStandardOperations(i11, b2Var);
            return this;
        }

        private a() {
            super(f0.DEFAULT_INSTANCE);
        }

        public a addStandardOperations(int i11, b2 b2Var) {
            copyOnWrite();
            ((f0) this.instance).addStandardOperations(i11, b2Var);
            return this;
        }

        public a setSketchOperation(z0.a aVar) {
            copyOnWrite();
            ((f0) this.instance).setSketchOperation((z0) aVar.m19build());
            return this;
        }

        public a setStandardOperations(int i11, v1 v1Var) {
            copyOnWrite();
            ((f0) this.instance).setStandardOperations(i11, (b2) v1Var.m19build());
            return this;
        }

        public a addStandardOperations(v1 v1Var) {
            copyOnWrite();
            ((f0) this.instance).addStandardOperations((b2) v1Var.m19build());
            return this;
        }

        public a addStandardOperations(int i11, v1 v1Var) {
            copyOnWrite();
            ((f0) this.instance).addStandardOperations(i11, (b2) v1Var.m19build());
            return this;
        }
    }

    static {
        f0 f0Var = new f0();
        DEFAULT_INSTANCE = f0Var;
        com.google.protobuf.l0.registerDefaultInstance(f0.class, f0Var);
    }

    private f0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllStandardOperations(Iterable<? extends b2> iterable) {
        ensureStandardOperationsIsMutable();
        com.google.protobuf.c.addAll(iterable, this.standardOperations_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addStandardOperations(b2 b2Var) {
        b2Var.getClass();
        ensureStandardOperationsIsMutable();
        this.standardOperations_.add(b2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSketchOperation() {
        this.sketchOperation_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStandardOperations() {
        this.standardOperations_ = com.google.protobuf.l0.emptyProtobufList();
    }

    private void ensureStandardOperationsIsMutable() {
        com.google.protobuf.e1 e1Var = this.standardOperations_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            this.standardOperations_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
    }

    public static f0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeSketchOperation(z0 z0Var) {
        z0Var.getClass();
        z0 z0Var2 = this.sketchOperation_;
        if (z0Var2 == null || z0Var2 == z0.getDefaultInstance()) {
            this.sketchOperation_ = z0Var;
        } else {
            this.sketchOperation_ = (z0) ((z0.a) z0.newBuilder(this.sketchOperation_).mergeFrom((com.google.protobuf.l0) z0Var)).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static f0 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (f0) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static f0 parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (f0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static e2 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeStandardOperations(int i11) {
        ensureStandardOperationsIsMutable();
        this.standardOperations_.remove(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSketchOperation(z0 z0Var) {
        z0Var.getClass();
        this.sketchOperation_ = z0Var;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStandardOperations(int i11, b2 b2Var) {
        b2Var.getClass();
        ensureStandardOperationsIsMutable();
        this.standardOperations_.set(i11, b2Var);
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b", new Object[]{"bitField0_", "sketchOperation_", "standardOperations_", b2.class});
            case 3:
                return new f0();
            case 4:
                return new a(0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (f0.class) {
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

    @Override // com.yygg.note.app.api.dto.proto.g0
    public z0 getSketchOperation() {
        z0 defaultInstance = this.sketchOperation_;
        if (defaultInstance == null) {
            defaultInstance = z0.getDefaultInstance();
        }
        return defaultInstance;
    }

    @Override // com.yygg.note.app.api.dto.proto.g0
    public b2 getStandardOperations(int i11) {
        return (b2) this.standardOperations_.get(i11);
    }

    @Override // com.yygg.note.app.api.dto.proto.g0
    public int getStandardOperationsCount() {
        return this.standardOperations_.size();
    }

    @Override // com.yygg.note.app.api.dto.proto.g0
    public List<b2> getStandardOperationsList() {
        return this.standardOperations_;
    }

    public c2 getStandardOperationsOrBuilder(int i11) {
        return (c2) this.standardOperations_.get(i11);
    }

    public List<? extends c2> getStandardOperationsOrBuilderList() {
        return this.standardOperations_;
    }

    @Override // com.yygg.note.app.api.dto.proto.g0
    public boolean hasSketchOperation() {
        return (this.bitField0_ & 1) != 0;
    }

    public static a newBuilder(f0 f0Var) {
        return (a) DEFAULT_INSTANCE.createBuilder(f0Var);
    }

    public static f0 parseDelimitedFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (f0) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static f0 parseFrom(ByteBuffer byteBuffer, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (f0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer, zVar);
    }

    public static f0 parseFrom(com.google.protobuf.m mVar) throws InvalidProtocolBufferException {
        return (f0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addStandardOperations(int i11, b2 b2Var) {
        b2Var.getClass();
        ensureStandardOperationsIsMutable();
        this.standardOperations_.add(i11, b2Var);
    }

    public static f0 parseFrom(com.google.protobuf.m mVar, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (f0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar, zVar);
    }

    public static f0 parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (f0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static f0 parseFrom(byte[] bArr, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (f0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr, zVar);
    }

    public static f0 parseFrom(InputStream inputStream) throws IOException {
        return (f0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static f0 parseFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (f0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static f0 parseFrom(com.google.protobuf.r rVar) throws IOException {
        return (f0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar);
    }

    public static f0 parseFrom(com.google.protobuf.r rVar, com.google.protobuf.z zVar) throws IOException {
        return (f0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar, zVar);
    }
}
