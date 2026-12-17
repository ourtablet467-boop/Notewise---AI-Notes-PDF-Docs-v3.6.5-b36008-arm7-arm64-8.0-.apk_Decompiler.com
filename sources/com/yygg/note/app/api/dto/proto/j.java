package com.yygg.note.app.api.dto.proto;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.e2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends com.google.protobuf.l0 implements l {
    private static final j DEFAULT_INSTANCE;
    public static final int EVALUATION_FIELD_NUMBER = 3;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int OVERALL_FEEDBACK_FIELD_NUMBER = 2;
    private static volatile e2 PARSER;
    private String id_ = "";
    private String overallFeedback_ = "";
    private com.google.protobuf.e1 evaluation_ = com.google.protobuf.l0.emptyProtobufList();

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a extends com.google.protobuf.g0 implements l {
        public /* synthetic */ a(int i11) {
            this();
        }

        public a addAllEvaluation(Iterable<? extends b> iterable) {
            copyOnWrite();
            ((j) this.instance).addAllEvaluation(iterable);
            return this;
        }

        public a addEvaluation(b bVar) {
            copyOnWrite();
            ((j) this.instance).addEvaluation(bVar);
            return this;
        }

        public a clearEvaluation() {
            copyOnWrite();
            ((j) this.instance).clearEvaluation();
            return this;
        }

        public a clearId() {
            copyOnWrite();
            ((j) this.instance).clearId();
            return this;
        }

        public a clearOverallFeedback() {
            copyOnWrite();
            ((j) this.instance).clearOverallFeedback();
            return this;
        }

        @Override // com.yygg.note.app.api.dto.proto.l
        public b getEvaluation(int i11) {
            return ((j) this.instance).getEvaluation(i11);
        }

        @Override // com.yygg.note.app.api.dto.proto.l
        public int getEvaluationCount() {
            return ((j) this.instance).getEvaluationCount();
        }

        @Override // com.yygg.note.app.api.dto.proto.l
        public List<b> getEvaluationList() {
            return Collections.unmodifiableList(((j) this.instance).getEvaluationList());
        }

        @Override // com.yygg.note.app.api.dto.proto.l
        public String getId() {
            return ((j) this.instance).getId();
        }

        @Override // com.yygg.note.app.api.dto.proto.l
        public com.google.protobuf.m getIdBytes() {
            return ((j) this.instance).getIdBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.l
        public String getOverallFeedback() {
            return ((j) this.instance).getOverallFeedback();
        }

        @Override // com.yygg.note.app.api.dto.proto.l
        public com.google.protobuf.m getOverallFeedbackBytes() {
            return ((j) this.instance).getOverallFeedbackBytes();
        }

        public a removeEvaluation(int i11) {
            copyOnWrite();
            ((j) this.instance).removeEvaluation(i11);
            return this;
        }

        public a setEvaluation(int i11, b bVar) {
            copyOnWrite();
            ((j) this.instance).setEvaluation(i11, bVar);
            return this;
        }

        public a setId(String str) {
            copyOnWrite();
            ((j) this.instance).setId(str);
            return this;
        }

        public a setIdBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((j) this.instance).setIdBytes(mVar);
            return this;
        }

        public a setOverallFeedback(String str) {
            copyOnWrite();
            ((j) this.instance).setOverallFeedback(str);
            return this;
        }

        public a setOverallFeedbackBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((j) this.instance).setOverallFeedbackBytes(mVar);
            return this;
        }

        private a() {
            super(j.DEFAULT_INSTANCE);
        }

        public a addEvaluation(int i11, b bVar) {
            copyOnWrite();
            ((j) this.instance).addEvaluation(i11, bVar);
            return this;
        }

        public a setEvaluation(int i11, b.a aVar) {
            copyOnWrite();
            ((j) this.instance).setEvaluation(i11, (b) aVar.m19build());
            return this;
        }

        public a addEvaluation(b.a aVar) {
            copyOnWrite();
            ((j) this.instance).addEvaluation((b) aVar.m19build());
            return this;
        }

        public a addEvaluation(int i11, b.a aVar) {
            copyOnWrite();
            ((j) this.instance).addEvaluation(i11, (b) aVar.m19build());
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class b extends com.google.protobuf.l0 implements k {
        private static final b DEFAULT_INSTANCE;
        public static final int EXPLANATION_FIELD_NUMBER = 3;
        public static final int ID_FIELD_NUMBER = 1;
        public static final int IS_CORRECT_FIELD_NUMBER = 2;
        private static volatile e2 PARSER;
        private boolean isCorrect_;
        private String id_ = "";
        private String explanation_ = "";

        /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
        public static final class a extends com.google.protobuf.g0 implements k {
            public /* synthetic */ a(int i11) {
                this();
            }

            public a clearExplanation() {
                copyOnWrite();
                ((b) this.instance).clearExplanation();
                return this;
            }

            public a clearId() {
                copyOnWrite();
                ((b) this.instance).clearId();
                return this;
            }

            public a clearIsCorrect() {
                copyOnWrite();
                ((b) this.instance).clearIsCorrect();
                return this;
            }

            @Override // com.yygg.note.app.api.dto.proto.k
            public String getExplanation() {
                return ((b) this.instance).getExplanation();
            }

            @Override // com.yygg.note.app.api.dto.proto.k
            public com.google.protobuf.m getExplanationBytes() {
                return ((b) this.instance).getExplanationBytes();
            }

            @Override // com.yygg.note.app.api.dto.proto.k
            public String getId() {
                return ((b) this.instance).getId();
            }

            @Override // com.yygg.note.app.api.dto.proto.k
            public com.google.protobuf.m getIdBytes() {
                return ((b) this.instance).getIdBytes();
            }

            @Override // com.yygg.note.app.api.dto.proto.k
            public boolean getIsCorrect() {
                return ((b) this.instance).getIsCorrect();
            }

            public a setExplanation(String str) {
                copyOnWrite();
                ((b) this.instance).setExplanation(str);
                return this;
            }

            public a setExplanationBytes(com.google.protobuf.m mVar) {
                copyOnWrite();
                ((b) this.instance).setExplanationBytes(mVar);
                return this;
            }

            public a setId(String str) {
                copyOnWrite();
                ((b) this.instance).setId(str);
                return this;
            }

            public a setIdBytes(com.google.protobuf.m mVar) {
                copyOnWrite();
                ((b) this.instance).setIdBytes(mVar);
                return this;
            }

            public a setIsCorrect(boolean z5) {
                copyOnWrite();
                ((b) this.instance).setIsCorrect(z5);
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
        public void clearExplanation() {
            this.explanation_ = getDefaultInstance().getExplanation();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearId() {
            this.id_ = getDefaultInstance().getId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsCorrect() {
            this.isCorrect_ = false;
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
        public void setExplanation(String str) {
            str.getClass();
            this.explanation_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExplanationBytes(com.google.protobuf.m mVar) {
            com.google.protobuf.c.checkByteStringIsUtf8(mVar);
            this.explanation_ = mVar.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setId(String str) {
            str.getClass();
            this.id_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIdBytes(com.google.protobuf.m mVar) {
            com.google.protobuf.c.checkByteStringIsUtf8(mVar);
            this.id_ = mVar.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsCorrect(boolean z5) {
            this.isCorrect_ = z5;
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
                    return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0007\u0003Ȉ", new Object[]{"id_", "isCorrect_", "explanation_"});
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

        @Override // com.yygg.note.app.api.dto.proto.k
        public String getExplanation() {
            return this.explanation_;
        }

        @Override // com.yygg.note.app.api.dto.proto.k
        public com.google.protobuf.m getExplanationBytes() {
            return com.google.protobuf.m.g(this.explanation_);
        }

        @Override // com.yygg.note.app.api.dto.proto.k
        public String getId() {
            return this.id_;
        }

        @Override // com.yygg.note.app.api.dto.proto.k
        public com.google.protobuf.m getIdBytes() {
            return com.google.protobuf.m.g(this.id_);
        }

        @Override // com.yygg.note.app.api.dto.proto.k
        public boolean getIsCorrect() {
            return this.isCorrect_;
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

    static {
        j jVar = new j();
        DEFAULT_INSTANCE = jVar;
        com.google.protobuf.l0.registerDefaultInstance(j.class, jVar);
    }

    private j() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllEvaluation(Iterable<? extends b> iterable) {
        ensureEvaluationIsMutable();
        com.google.protobuf.c.addAll(iterable, this.evaluation_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEvaluation(b bVar) {
        bVar.getClass();
        ensureEvaluationIsMutable();
        this.evaluation_.add(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEvaluation() {
        this.evaluation_ = com.google.protobuf.l0.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearId() {
        this.id_ = getDefaultInstance().getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOverallFeedback() {
        this.overallFeedback_ = getDefaultInstance().getOverallFeedback();
    }

    private void ensureEvaluationIsMutable() {
        com.google.protobuf.e1 e1Var = this.evaluation_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            this.evaluation_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
    }

    public static j getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static j parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (j) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static j parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (j) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static e2 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeEvaluation(int i11) {
        ensureEvaluationIsMutable();
        this.evaluation_.remove(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEvaluation(int i11, b bVar) {
        bVar.getClass();
        ensureEvaluationIsMutable();
        this.evaluation_.set(i11, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setId(String str) {
        str.getClass();
        this.id_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIdBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        this.id_ = mVar.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOverallFeedback(String str) {
        str.getClass();
        this.overallFeedback_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOverallFeedbackBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        this.overallFeedback_ = mVar.x();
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003\u001b", new Object[]{"id_", "overallFeedback_", "evaluation_", b.class});
            case 3:
                return new j();
            case 4:
                return new a(0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (j.class) {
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

    @Override // com.yygg.note.app.api.dto.proto.l
    public b getEvaluation(int i11) {
        return (b) this.evaluation_.get(i11);
    }

    @Override // com.yygg.note.app.api.dto.proto.l
    public int getEvaluationCount() {
        return this.evaluation_.size();
    }

    @Override // com.yygg.note.app.api.dto.proto.l
    public List<b> getEvaluationList() {
        return this.evaluation_;
    }

    public k getEvaluationOrBuilder(int i11) {
        return (k) this.evaluation_.get(i11);
    }

    public List<? extends k> getEvaluationOrBuilderList() {
        return this.evaluation_;
    }

    @Override // com.yygg.note.app.api.dto.proto.l
    public String getId() {
        return this.id_;
    }

    @Override // com.yygg.note.app.api.dto.proto.l
    public com.google.protobuf.m getIdBytes() {
        return com.google.protobuf.m.g(this.id_);
    }

    @Override // com.yygg.note.app.api.dto.proto.l
    public String getOverallFeedback() {
        return this.overallFeedback_;
    }

    @Override // com.yygg.note.app.api.dto.proto.l
    public com.google.protobuf.m getOverallFeedbackBytes() {
        return com.google.protobuf.m.g(this.overallFeedback_);
    }

    public static a newBuilder(j jVar) {
        return (a) DEFAULT_INSTANCE.createBuilder(jVar);
    }

    public static j parseDelimitedFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (j) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static j parseFrom(ByteBuffer byteBuffer, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (j) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer, zVar);
    }

    public static j parseFrom(com.google.protobuf.m mVar) throws InvalidProtocolBufferException {
        return (j) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEvaluation(int i11, b bVar) {
        bVar.getClass();
        ensureEvaluationIsMutable();
        this.evaluation_.add(i11, bVar);
    }

    public static j parseFrom(com.google.protobuf.m mVar, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (j) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar, zVar);
    }

    public static j parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (j) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static j parseFrom(byte[] bArr, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (j) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr, zVar);
    }

    public static j parseFrom(InputStream inputStream) throws IOException {
        return (j) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static j parseFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (j) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static j parseFrom(com.google.protobuf.r rVar) throws IOException {
        return (j) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar);
    }

    public static j parseFrom(com.google.protobuf.r rVar, com.google.protobuf.z zVar) throws IOException {
        return (j) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar, zVar);
    }
}
