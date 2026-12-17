package com.yygg.note.app.api.dto.proto;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.e2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class x extends com.google.protobuf.l0 implements z {
    private static final x DEFAULT_INSTANCE;
    public static final int GENERATE_PODCAST_PARAMETERS_FIELD_NUMBER = 2;
    private static volatile e2 PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    private int bitField0_;
    private b generatePodcastParameters_;
    private int type_;

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a extends com.google.protobuf.g0 implements z {
        public /* synthetic */ a(int i11) {
            this();
        }

        public a clearGeneratePodcastParameters() {
            copyOnWrite();
            ((x) this.instance).clearGeneratePodcastParameters();
            return this;
        }

        public a clearType() {
            copyOnWrite();
            ((x) this.instance).clearType();
            return this;
        }

        @Override // com.yygg.note.app.api.dto.proto.z
        public b getGeneratePodcastParameters() {
            return ((x) this.instance).getGeneratePodcastParameters();
        }

        @Override // com.yygg.note.app.api.dto.proto.z
        public c getType() {
            return ((x) this.instance).getType();
        }

        @Override // com.yygg.note.app.api.dto.proto.z
        public int getTypeValue() {
            return ((x) this.instance).getTypeValue();
        }

        @Override // com.yygg.note.app.api.dto.proto.z
        public boolean hasGeneratePodcastParameters() {
            return ((x) this.instance).hasGeneratePodcastParameters();
        }

        public a mergeGeneratePodcastParameters(b bVar) {
            copyOnWrite();
            ((x) this.instance).mergeGeneratePodcastParameters(bVar);
            return this;
        }

        public a setGeneratePodcastParameters(b bVar) {
            copyOnWrite();
            ((x) this.instance).setGeneratePodcastParameters(bVar);
            return this;
        }

        public a setType(c cVar) {
            copyOnWrite();
            ((x) this.instance).setType(cVar);
            return this;
        }

        public a setTypeValue(int i11) {
            copyOnWrite();
            ((x) this.instance).setTypeValue(i11);
            return this;
        }

        private a() {
            super(x.DEFAULT_INSTANCE);
        }

        public a setGeneratePodcastParameters(b.a aVar) {
            copyOnWrite();
            ((x) this.instance).setGeneratePodcastParameters((b) aVar.m19build());
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class b extends com.google.protobuf.l0 implements y {
        private static final b DEFAULT_INSTANCE;
        public static final int LANGUAGE_FIELD_NUMBER = 1;
        private static volatile e2 PARSER = null;
        public static final int VOICE_FIELD_NUMBER = 2;
        private int bitField0_;
        private String language_ = "";
        private int voice_;

        /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
        public static final class a extends com.google.protobuf.g0 implements y {
            public /* synthetic */ a(int i11) {
                this();
            }

            public a clearLanguage() {
                copyOnWrite();
                ((b) this.instance).clearLanguage();
                return this;
            }

            public a clearVoice() {
                copyOnWrite();
                ((b) this.instance).clearVoice();
                return this;
            }

            @Override // com.yygg.note.app.api.dto.proto.y
            public String getLanguage() {
                return ((b) this.instance).getLanguage();
            }

            @Override // com.yygg.note.app.api.dto.proto.y
            public com.google.protobuf.m getLanguageBytes() {
                return ((b) this.instance).getLanguageBytes();
            }

            @Override // com.yygg.note.app.api.dto.proto.y
            public q getVoice() {
                return ((b) this.instance).getVoice();
            }

            @Override // com.yygg.note.app.api.dto.proto.y
            public int getVoiceValue() {
                return ((b) this.instance).getVoiceValue();
            }

            @Override // com.yygg.note.app.api.dto.proto.y
            public boolean hasLanguage() {
                return ((b) this.instance).hasLanguage();
            }

            @Override // com.yygg.note.app.api.dto.proto.y
            public boolean hasVoice() {
                return ((b) this.instance).hasVoice();
            }

            public a setLanguage(String str) {
                copyOnWrite();
                ((b) this.instance).setLanguage(str);
                return this;
            }

            public a setLanguageBytes(com.google.protobuf.m mVar) {
                copyOnWrite();
                ((b) this.instance).setLanguageBytes(mVar);
                return this;
            }

            public a setVoice(q qVar) {
                copyOnWrite();
                ((b) this.instance).setVoice(qVar);
                return this;
            }

            public a setVoiceValue(int i11) {
                copyOnWrite();
                ((b) this.instance).setVoiceValue(i11);
                return this;
            }

            private a() {
                super(b.DEFAULT_INSTANCE);
            }
        }

        static {
            b bVar = new b();
            DEFAULT_INSTANCE = bVar;
            com.google.protobuf.l0.registerDefaultInstance(b.class, bVar);
        }

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLanguage() {
            this.bitField0_ &= -2;
            this.language_ = getDefaultInstance().getLanguage();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVoice() {
            this.bitField0_ &= -3;
            this.voice_ = 0;
        }

        public static b getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static b parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (b) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static b parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (b) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static e2 parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLanguage(String str) {
            str.getClass();
            this.bitField0_ |= 1;
            this.language_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLanguageBytes(com.google.protobuf.m mVar) {
            com.google.protobuf.c.checkByteStringIsUtf8(mVar);
            this.language_ = mVar.x();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVoice(q qVar) {
            this.voice_ = qVar.getNumber();
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVoiceValue(int i11) {
            this.bitField0_ |= 2;
            this.voice_ = i11;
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
                    return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ለ\u0000\u0002ဌ\u0001", new Object[]{"bitField0_", "language_", "voice_"});
                case 3:
                    return new b();
                case 4:
                    return new a(0);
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

        @Override // com.yygg.note.app.api.dto.proto.y
        public String getLanguage() {
            return this.language_;
        }

        @Override // com.yygg.note.app.api.dto.proto.y
        public com.google.protobuf.m getLanguageBytes() {
            return com.google.protobuf.m.g(this.language_);
        }

        @Override // com.yygg.note.app.api.dto.proto.y
        public q getVoice() {
            q qVarForNumber = q.forNumber(this.voice_);
            if (qVarForNumber == null) {
                qVarForNumber = q.UNRECOGNIZED;
            }
            return qVarForNumber;
        }

        @Override // com.yygg.note.app.api.dto.proto.y
        public int getVoiceValue() {
            return this.voice_;
        }

        @Override // com.yygg.note.app.api.dto.proto.y
        public boolean hasLanguage() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.yygg.note.app.api.dto.proto.y
        public boolean hasVoice() {
            return (this.bitField0_ & 2) != 0;
        }

        public static a newBuilder(b bVar) {
            return (a) DEFAULT_INSTANCE.createBuilder(bVar);
        }

        public static b parseDelimitedFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
            return (b) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, zVar);
        }

        public static b parseFrom(ByteBuffer byteBuffer, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
            return (b) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer, zVar);
        }

        public static b parseFrom(com.google.protobuf.m mVar) throws InvalidProtocolBufferException {
            return (b) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar);
        }

        public static b parseFrom(com.google.protobuf.m mVar, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
            return (b) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar, zVar);
        }

        public static b parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (b) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static b parseFrom(byte[] bArr, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
            return (b) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr, zVar);
        }

        public static b parseFrom(InputStream inputStream) throws IOException {
            return (b) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static b parseFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
            return (b) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream, zVar);
        }

        public static b parseFrom(com.google.protobuf.r rVar) throws IOException {
            return (b) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar);
        }

        public static b parseFrom(com.google.protobuf.r rVar, com.google.protobuf.z zVar) throws IOException {
            return (b) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar, zVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public enum c implements com.google.protobuf.s0 {
        WIRE_AI_USER_INTENT_TYPE_UNKNOWN(0),
        WIRE_AI_USER_INTENT_TYPE_GENERATE_PODCAST(1),
        UNRECOGNIZED(-1);

        public static final int WIRE_AI_USER_INTENT_TYPE_GENERATE_PODCAST_VALUE = 1;
        public static final int WIRE_AI_USER_INTENT_TYPE_UNKNOWN_VALUE = 0;
        private static final com.google.protobuf.t0 internalValueMap = new a();
        private final int value;

        /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
        public class a implements com.google.protobuf.t0 {
            public c findValueByNumber(int i11) {
                return c.forNumber(i11);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
        public static final class b implements com.google.protobuf.u0 {
            static final com.google.protobuf.u0 INSTANCE = new b();

            private b() {
            }

            @Override // com.google.protobuf.u0
            public boolean isInRange(int i11) {
                return c.forNumber(i11) != null;
            }
        }

        c(int i11) {
            this.value = i11;
        }

        public static c forNumber(int i11) {
            if (i11 == 0) {
                return WIRE_AI_USER_INTENT_TYPE_UNKNOWN;
            }
            if (i11 != 1) {
                return null;
            }
            return WIRE_AI_USER_INTENT_TYPE_GENERATE_PODCAST;
        }

        public static com.google.protobuf.t0 internalGetValueMap() {
            return internalValueMap;
        }

        public static com.google.protobuf.u0 internalGetVerifier() {
            return b.INSTANCE;
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // com.google.protobuf.s0
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static c valueOf(int i11) {
            return forNumber(i11);
        }
    }

    static {
        x xVar = new x();
        DEFAULT_INSTANCE = xVar;
        com.google.protobuf.l0.registerDefaultInstance(x.class, xVar);
    }

    private x() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGeneratePodcastParameters() {
        this.generatePodcastParameters_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    public static x getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeGeneratePodcastParameters(b bVar) {
        bVar.getClass();
        b bVar2 = this.generatePodcastParameters_;
        if (bVar2 == null || bVar2 == b.getDefaultInstance()) {
            this.generatePodcastParameters_ = bVar;
        } else {
            this.generatePodcastParameters_ = (b) ((b.a) b.newBuilder(this.generatePodcastParameters_).mergeFrom((com.google.protobuf.l0) bVar)).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static x parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (x) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static x parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (x) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static e2 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGeneratePodcastParameters(b bVar) {
        bVar.getClass();
        this.generatePodcastParameters_ = bVar;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(c cVar) {
        this.type_ = cVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeValue(int i11) {
        this.type_ = i11;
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002ဉ\u0000", new Object[]{"bitField0_", "type_", "generatePodcastParameters_"});
            case 3:
                return new x();
            case 4:
                return new a(0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (x.class) {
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

    @Override // com.yygg.note.app.api.dto.proto.z
    public b getGeneratePodcastParameters() {
        b defaultInstance = this.generatePodcastParameters_;
        if (defaultInstance == null) {
            defaultInstance = b.getDefaultInstance();
        }
        return defaultInstance;
    }

    @Override // com.yygg.note.app.api.dto.proto.z
    public c getType() {
        c cVarForNumber = c.forNumber(this.type_);
        if (cVarForNumber == null) {
            cVarForNumber = c.UNRECOGNIZED;
        }
        return cVarForNumber;
    }

    @Override // com.yygg.note.app.api.dto.proto.z
    public int getTypeValue() {
        return this.type_;
    }

    @Override // com.yygg.note.app.api.dto.proto.z
    public boolean hasGeneratePodcastParameters() {
        return (this.bitField0_ & 1) != 0;
    }

    public static a newBuilder(x xVar) {
        return (a) DEFAULT_INSTANCE.createBuilder(xVar);
    }

    public static x parseDelimitedFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (x) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static x parseFrom(ByteBuffer byteBuffer, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (x) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer, zVar);
    }

    public static x parseFrom(com.google.protobuf.m mVar) throws InvalidProtocolBufferException {
        return (x) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar);
    }

    public static x parseFrom(com.google.protobuf.m mVar, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (x) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar, zVar);
    }

    public static x parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (x) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static x parseFrom(byte[] bArr, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (x) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr, zVar);
    }

    public static x parseFrom(InputStream inputStream) throws IOException {
        return (x) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static x parseFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (x) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static x parseFrom(com.google.protobuf.r rVar) throws IOException {
        return (x) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar);
    }

    public static x parseFrom(com.google.protobuf.r rVar, com.google.protobuf.z zVar) throws IOException {
        return (x) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar, zVar);
    }
}
