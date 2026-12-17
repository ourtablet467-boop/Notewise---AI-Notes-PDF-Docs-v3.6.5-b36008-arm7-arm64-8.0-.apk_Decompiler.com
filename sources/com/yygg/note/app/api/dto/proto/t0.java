package com.yygg.note.app.api.dto.proto;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.e2;
import cy.h2;
import cy.i2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class t0 extends com.google.protobuf.l0 implements u0 {
    private static final t0 DEFAULT_INSTANCE;
    public static final int IMAGE_DATA_FIELD_NUMBER = 3;
    public static final int NOTE_ID_FIELD_NUMBER = 1;
    public static final int PAGE_ID_FIELD_NUMBER = 2;
    private static volatile e2 PARSER;
    private int bitField0_;
    private i2 imageData_;
    private String noteId_ = "";
    private String pageId_ = "";

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a extends com.google.protobuf.g0 implements u0 {
        public /* synthetic */ a(int i11) {
            this();
        }

        public a clearImageData() {
            copyOnWrite();
            ((t0) this.instance).clearImageData();
            return this;
        }

        public a clearNoteId() {
            copyOnWrite();
            ((t0) this.instance).clearNoteId();
            return this;
        }

        public a clearPageId() {
            copyOnWrite();
            ((t0) this.instance).clearPageId();
            return this;
        }

        @Override // com.yygg.note.app.api.dto.proto.u0
        public i2 getImageData() {
            return ((t0) this.instance).getImageData();
        }

        @Override // com.yygg.note.app.api.dto.proto.u0
        public String getNoteId() {
            return ((t0) this.instance).getNoteId();
        }

        @Override // com.yygg.note.app.api.dto.proto.u0
        public com.google.protobuf.m getNoteIdBytes() {
            return ((t0) this.instance).getNoteIdBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.u0
        public String getPageId() {
            return ((t0) this.instance).getPageId();
        }

        @Override // com.yygg.note.app.api.dto.proto.u0
        public com.google.protobuf.m getPageIdBytes() {
            return ((t0) this.instance).getPageIdBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.u0
        public boolean hasImageData() {
            return ((t0) this.instance).hasImageData();
        }

        public a mergeImageData(i2 i2Var) {
            copyOnWrite();
            ((t0) this.instance).mergeImageData(i2Var);
            return this;
        }

        public a setImageData(i2 i2Var) {
            copyOnWrite();
            ((t0) this.instance).setImageData(i2Var);
            return this;
        }

        public a setNoteId(String str) {
            copyOnWrite();
            ((t0) this.instance).setNoteId(str);
            return this;
        }

        public a setNoteIdBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((t0) this.instance).setNoteIdBytes(mVar);
            return this;
        }

        public a setPageId(String str) {
            copyOnWrite();
            ((t0) this.instance).setPageId(str);
            return this;
        }

        public a setPageIdBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((t0) this.instance).setPageIdBytes(mVar);
            return this;
        }

        private a() {
            super(t0.DEFAULT_INSTANCE);
        }

        public a setImageData(h2 h2Var) {
            copyOnWrite();
            ((t0) this.instance).setImageData((i2) h2Var.m19build());
            return this;
        }
    }

    static {
        t0 t0Var = new t0();
        DEFAULT_INSTANCE = t0Var;
        com.google.protobuf.l0.registerDefaultInstance(t0.class, t0Var);
    }

    private t0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearImageData() {
        this.imageData_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNoteId() {
        this.noteId_ = getDefaultInstance().getNoteId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPageId() {
        this.pageId_ = getDefaultInstance().getPageId();
    }

    public static t0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeImageData(i2 i2Var) {
        i2Var.getClass();
        i2 i2Var2 = this.imageData_;
        if (i2Var2 == null || i2Var2 == i2.n()) {
            this.imageData_ = i2Var;
        } else {
            this.imageData_ = (i2) ((h2) i2.q(this.imageData_).mergeFrom((com.google.protobuf.l0) i2Var)).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static t0 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (t0) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static t0 parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (t0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static e2 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setImageData(i2 i2Var) {
        i2Var.getClass();
        this.imageData_ = i2Var;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNoteId(String str) {
        str.getClass();
        this.noteId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNoteIdBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        this.noteId_ = mVar.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPageId(String str) {
        str.getClass();
        this.pageId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPageIdBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        this.pageId_ = mVar.x();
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003ဉ\u0000", new Object[]{"bitField0_", "noteId_", "pageId_", "imageData_"});
            case 3:
                return new t0();
            case 4:
                return new a(0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (t0.class) {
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

    @Override // com.yygg.note.app.api.dto.proto.u0
    public i2 getImageData() {
        i2 i2VarN = this.imageData_;
        if (i2VarN == null) {
            i2VarN = i2.n();
        }
        return i2VarN;
    }

    @Override // com.yygg.note.app.api.dto.proto.u0
    public String getNoteId() {
        return this.noteId_;
    }

    @Override // com.yygg.note.app.api.dto.proto.u0
    public com.google.protobuf.m getNoteIdBytes() {
        return com.google.protobuf.m.g(this.noteId_);
    }

    @Override // com.yygg.note.app.api.dto.proto.u0
    public String getPageId() {
        return this.pageId_;
    }

    @Override // com.yygg.note.app.api.dto.proto.u0
    public com.google.protobuf.m getPageIdBytes() {
        return com.google.protobuf.m.g(this.pageId_);
    }

    @Override // com.yygg.note.app.api.dto.proto.u0
    public boolean hasImageData() {
        return (this.bitField0_ & 1) != 0;
    }

    public static a newBuilder(t0 t0Var) {
        return (a) DEFAULT_INSTANCE.createBuilder(t0Var);
    }

    public static t0 parseDelimitedFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (t0) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static t0 parseFrom(ByteBuffer byteBuffer, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (t0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer, zVar);
    }

    public static t0 parseFrom(com.google.protobuf.m mVar) throws InvalidProtocolBufferException {
        return (t0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar);
    }

    public static t0 parseFrom(com.google.protobuf.m mVar, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (t0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar, zVar);
    }

    public static t0 parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (t0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static t0 parseFrom(byte[] bArr, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (t0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr, zVar);
    }

    public static t0 parseFrom(InputStream inputStream) throws IOException {
        return (t0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static t0 parseFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (t0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static t0 parseFrom(com.google.protobuf.r rVar) throws IOException {
        return (t0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar);
    }

    public static t0 parseFrom(com.google.protobuf.r rVar, com.google.protobuf.z zVar) throws IOException {
        return (t0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar, zVar);
    }
}
