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
public final class r0 extends com.google.protobuf.l0 implements s0 {
    private static final r0 DEFAULT_INSTANCE;
    public static final int IMAGE_DATA_FIELD_NUMBER = 4;
    public static final int IS_EMPTY_FIELD_NUMBER = 5;
    public static final int NOTE_ID_FIELD_NUMBER = 1;
    public static final int PAGE_ID_FIELD_NUMBER = 2;
    private static volatile e2 PARSER = null;
    public static final int USAGE_TYPE_FIELD_NUMBER = 3;
    private Object data_;
    private int usageType_;
    private int dataCase_ = 0;
    private String noteId_ = "";
    private String pageId_ = "";

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a extends com.google.protobuf.g0 implements s0 {
        public /* synthetic */ a(int i11) {
            this();
        }

        public a clearData() {
            copyOnWrite();
            ((r0) this.instance).clearData();
            return this;
        }

        public a clearImageData() {
            copyOnWrite();
            ((r0) this.instance).clearImageData();
            return this;
        }

        public a clearIsEmpty() {
            copyOnWrite();
            ((r0) this.instance).clearIsEmpty();
            return this;
        }

        public a clearNoteId() {
            copyOnWrite();
            ((r0) this.instance).clearNoteId();
            return this;
        }

        public a clearPageId() {
            copyOnWrite();
            ((r0) this.instance).clearPageId();
            return this;
        }

        public a clearUsageType() {
            copyOnWrite();
            ((r0) this.instance).clearUsageType();
            return this;
        }

        @Override // com.yygg.note.app.api.dto.proto.s0
        public b getDataCase() {
            return ((r0) this.instance).getDataCase();
        }

        @Override // com.yygg.note.app.api.dto.proto.s0
        public i2 getImageData() {
            return ((r0) this.instance).getImageData();
        }

        @Override // com.yygg.note.app.api.dto.proto.s0
        public boolean getIsEmpty() {
            return ((r0) this.instance).getIsEmpty();
        }

        @Override // com.yygg.note.app.api.dto.proto.s0
        public String getNoteId() {
            return ((r0) this.instance).getNoteId();
        }

        @Override // com.yygg.note.app.api.dto.proto.s0
        public com.google.protobuf.m getNoteIdBytes() {
            return ((r0) this.instance).getNoteIdBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.s0
        public String getPageId() {
            return ((r0) this.instance).getPageId();
        }

        @Override // com.yygg.note.app.api.dto.proto.s0
        public com.google.protobuf.m getPageIdBytes() {
            return ((r0) this.instance).getPageIdBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.s0
        public p0 getUsageType() {
            return ((r0) this.instance).getUsageType();
        }

        @Override // com.yygg.note.app.api.dto.proto.s0
        public int getUsageTypeValue() {
            return ((r0) this.instance).getUsageTypeValue();
        }

        @Override // com.yygg.note.app.api.dto.proto.s0
        public boolean hasImageData() {
            return ((r0) this.instance).hasImageData();
        }

        @Override // com.yygg.note.app.api.dto.proto.s0
        public boolean hasIsEmpty() {
            return ((r0) this.instance).hasIsEmpty();
        }

        public a mergeImageData(i2 i2Var) {
            copyOnWrite();
            ((r0) this.instance).mergeImageData(i2Var);
            return this;
        }

        public a setImageData(i2 i2Var) {
            copyOnWrite();
            ((r0) this.instance).setImageData(i2Var);
            return this;
        }

        public a setIsEmpty(boolean z5) {
            copyOnWrite();
            ((r0) this.instance).setIsEmpty(z5);
            return this;
        }

        public a setNoteId(String str) {
            copyOnWrite();
            ((r0) this.instance).setNoteId(str);
            return this;
        }

        public a setNoteIdBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((r0) this.instance).setNoteIdBytes(mVar);
            return this;
        }

        public a setPageId(String str) {
            copyOnWrite();
            ((r0) this.instance).setPageId(str);
            return this;
        }

        public a setPageIdBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((r0) this.instance).setPageIdBytes(mVar);
            return this;
        }

        public a setUsageType(p0 p0Var) {
            copyOnWrite();
            ((r0) this.instance).setUsageType(p0Var);
            return this;
        }

        public a setUsageTypeValue(int i11) {
            copyOnWrite();
            ((r0) this.instance).setUsageTypeValue(i11);
            return this;
        }

        private a() {
            super(r0.DEFAULT_INSTANCE);
        }

        public a setImageData(h2 h2Var) {
            copyOnWrite();
            ((r0) this.instance).setImageData((i2) h2Var.m19build());
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public enum b {
        IMAGE_DATA(4),
        IS_EMPTY(5),
        DATA_NOT_SET(0);

        private final int value;

        b(int i11) {
            this.value = i11;
        }

        public static b forNumber(int i11) {
            if (i11 == 0) {
                return DATA_NOT_SET;
            }
            if (i11 == 4) {
                return IMAGE_DATA;
            }
            if (i11 != 5) {
                return null;
            }
            return IS_EMPTY;
        }

        public int getNumber() {
            return this.value;
        }

        @Deprecated
        public static b valueOf(int i11) {
            return forNumber(i11);
        }
    }

    static {
        r0 r0Var = new r0();
        DEFAULT_INSTANCE = r0Var;
        com.google.protobuf.l0.registerDefaultInstance(r0.class, r0Var);
    }

    private r0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.dataCase_ = 0;
        this.data_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearImageData() {
        if (this.dataCase_ == 4) {
            this.dataCase_ = 0;
            this.data_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIsEmpty() {
        if (this.dataCase_ == 5) {
            this.dataCase_ = 0;
            this.data_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNoteId() {
        this.noteId_ = getDefaultInstance().getNoteId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPageId() {
        this.pageId_ = getDefaultInstance().getPageId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUsageType() {
        this.usageType_ = 0;
    }

    public static r0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeImageData(i2 i2Var) {
        i2Var.getClass();
        if (this.dataCase_ != 4 || this.data_ == i2.n()) {
            this.data_ = i2Var;
        } else {
            this.data_ = ((h2) i2.q((i2) this.data_).mergeFrom((com.google.protobuf.l0) i2Var)).buildPartial();
        }
        this.dataCase_ = 4;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static r0 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (r0) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static r0 parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (r0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static e2 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setImageData(i2 i2Var) {
        i2Var.getClass();
        this.data_ = i2Var;
        this.dataCase_ = 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIsEmpty(boolean z5) {
        this.dataCase_ = 5;
        this.data_ = Boolean.valueOf(z5);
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

    /* JADX INFO: Access modifiers changed from: private */
    public void setUsageType(p0 p0Var) {
        this.usageType_ = p0Var.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUsageTypeValue(int i11) {
        this.usageType_ = i11;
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0001\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\f\u0004<\u0000\u0005:\u0000", new Object[]{"data_", "dataCase_", "noteId_", "pageId_", "usageType_", i2.class});
            case 3:
                return new r0();
            case 4:
                return new a(0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (r0.class) {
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

    @Override // com.yygg.note.app.api.dto.proto.s0
    public b getDataCase() {
        return b.forNumber(this.dataCase_);
    }

    @Override // com.yygg.note.app.api.dto.proto.s0
    public i2 getImageData() {
        return this.dataCase_ == 4 ? (i2) this.data_ : i2.n();
    }

    @Override // com.yygg.note.app.api.dto.proto.s0
    public boolean getIsEmpty() {
        if (this.dataCase_ == 5) {
            return ((Boolean) this.data_).booleanValue();
        }
        return false;
    }

    @Override // com.yygg.note.app.api.dto.proto.s0
    public String getNoteId() {
        return this.noteId_;
    }

    @Override // com.yygg.note.app.api.dto.proto.s0
    public com.google.protobuf.m getNoteIdBytes() {
        return com.google.protobuf.m.g(this.noteId_);
    }

    @Override // com.yygg.note.app.api.dto.proto.s0
    public String getPageId() {
        return this.pageId_;
    }

    @Override // com.yygg.note.app.api.dto.proto.s0
    public com.google.protobuf.m getPageIdBytes() {
        return com.google.protobuf.m.g(this.pageId_);
    }

    @Override // com.yygg.note.app.api.dto.proto.s0
    public p0 getUsageType() {
        p0 p0VarForNumber = p0.forNumber(this.usageType_);
        if (p0VarForNumber == null) {
            p0VarForNumber = p0.UNRECOGNIZED;
        }
        return p0VarForNumber;
    }

    @Override // com.yygg.note.app.api.dto.proto.s0
    public int getUsageTypeValue() {
        return this.usageType_;
    }

    @Override // com.yygg.note.app.api.dto.proto.s0
    public boolean hasImageData() {
        return this.dataCase_ == 4;
    }

    @Override // com.yygg.note.app.api.dto.proto.s0
    public boolean hasIsEmpty() {
        return this.dataCase_ == 5;
    }

    public static a newBuilder(r0 r0Var) {
        return (a) DEFAULT_INSTANCE.createBuilder(r0Var);
    }

    public static r0 parseDelimitedFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (r0) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static r0 parseFrom(ByteBuffer byteBuffer, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (r0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer, zVar);
    }

    public static r0 parseFrom(com.google.protobuf.m mVar) throws InvalidProtocolBufferException {
        return (r0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar);
    }

    public static r0 parseFrom(com.google.protobuf.m mVar, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (r0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar, zVar);
    }

    public static r0 parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (r0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static r0 parseFrom(byte[] bArr, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (r0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr, zVar);
    }

    public static r0 parseFrom(InputStream inputStream) throws IOException {
        return (r0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static r0 parseFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (r0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static r0 parseFrom(com.google.protobuf.r rVar) throws IOException {
        return (r0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar);
    }

    public static r0 parseFrom(com.google.protobuf.r rVar, com.google.protobuf.z zVar) throws IOException {
        return (r0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar, zVar);
    }
}
