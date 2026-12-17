package com.yygg.note.app.api.dto.proto;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.e2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import s3.NmQI.dkBqHxjtKjAwuU;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends com.google.protobuf.l0 implements p {
    private static final n DEFAULT_INSTANCE;
    public static final int DURATION_MS_FIELD_NUMBER = 8;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int INTRO_FIELD_NUMBER = 3;
    public static final int INTRO_START_AT_MS_FIELD_NUMBER = 6;
    public static final int OUTRO_FIELD_NUMBER = 5;
    public static final int OUTRO_START_AT_MS_FIELD_NUMBER = 7;
    private static volatile e2 PARSER = null;
    public static final int SEGMENT_FIELD_NUMBER = 9;
    public static final int TITLE_FIELD_NUMBER = 2;
    private long durationMs_;
    private long introStartAtMs_;
    private long outroStartAtMs_;
    private String id_ = "";
    private String title_ = "";
    private String intro_ = "";
    private String outro_ = "";
    private com.google.protobuf.e1 segment_ = com.google.protobuf.l0.emptyProtobufList();

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a extends com.google.protobuf.g0 implements p {
        public /* synthetic */ a(int i11) {
            this();
        }

        public a addAllSegment(Iterable<? extends b> iterable) {
            copyOnWrite();
            ((n) this.instance).addAllSegment(iterable);
            return this;
        }

        public a addSegment(b bVar) {
            copyOnWrite();
            ((n) this.instance).addSegment(bVar);
            return this;
        }

        public a clearDurationMs() {
            copyOnWrite();
            ((n) this.instance).clearDurationMs();
            return this;
        }

        public a clearId() {
            copyOnWrite();
            ((n) this.instance).clearId();
            return this;
        }

        public a clearIntro() {
            copyOnWrite();
            ((n) this.instance).clearIntro();
            return this;
        }

        public a clearIntroStartAtMs() {
            copyOnWrite();
            ((n) this.instance).clearIntroStartAtMs();
            return this;
        }

        public a clearOutro() {
            copyOnWrite();
            ((n) this.instance).clearOutro();
            return this;
        }

        public a clearOutroStartAtMs() {
            copyOnWrite();
            ((n) this.instance).clearOutroStartAtMs();
            return this;
        }

        public a clearSegment() {
            copyOnWrite();
            ((n) this.instance).clearSegment();
            return this;
        }

        public a clearTitle() {
            copyOnWrite();
            ((n) this.instance).clearTitle();
            return this;
        }

        @Override // com.yygg.note.app.api.dto.proto.p
        public long getDurationMs() {
            return ((n) this.instance).getDurationMs();
        }

        @Override // com.yygg.note.app.api.dto.proto.p
        public String getId() {
            return ((n) this.instance).getId();
        }

        @Override // com.yygg.note.app.api.dto.proto.p
        public com.google.protobuf.m getIdBytes() {
            return ((n) this.instance).getIdBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.p
        public String getIntro() {
            return ((n) this.instance).getIntro();
        }

        @Override // com.yygg.note.app.api.dto.proto.p
        public com.google.protobuf.m getIntroBytes() {
            return ((n) this.instance).getIntroBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.p
        public long getIntroStartAtMs() {
            return ((n) this.instance).getIntroStartAtMs();
        }

        @Override // com.yygg.note.app.api.dto.proto.p
        public String getOutro() {
            return ((n) this.instance).getOutro();
        }

        @Override // com.yygg.note.app.api.dto.proto.p
        public com.google.protobuf.m getOutroBytes() {
            return ((n) this.instance).getOutroBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.p
        public long getOutroStartAtMs() {
            return ((n) this.instance).getOutroStartAtMs();
        }

        @Override // com.yygg.note.app.api.dto.proto.p
        public b getSegment(int i11) {
            return ((n) this.instance).getSegment(i11);
        }

        @Override // com.yygg.note.app.api.dto.proto.p
        public int getSegmentCount() {
            return ((n) this.instance).getSegmentCount();
        }

        @Override // com.yygg.note.app.api.dto.proto.p
        public List<b> getSegmentList() {
            return Collections.unmodifiableList(((n) this.instance).getSegmentList());
        }

        @Override // com.yygg.note.app.api.dto.proto.p
        public String getTitle() {
            return ((n) this.instance).getTitle();
        }

        @Override // com.yygg.note.app.api.dto.proto.p
        public com.google.protobuf.m getTitleBytes() {
            return ((n) this.instance).getTitleBytes();
        }

        public a removeSegment(int i11) {
            copyOnWrite();
            ((n) this.instance).removeSegment(i11);
            return this;
        }

        public a setDurationMs(long j11) {
            copyOnWrite();
            ((n) this.instance).setDurationMs(j11);
            return this;
        }

        public a setId(String str) {
            copyOnWrite();
            ((n) this.instance).setId(str);
            return this;
        }

        public a setIdBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((n) this.instance).setIdBytes(mVar);
            return this;
        }

        public a setIntro(String str) {
            copyOnWrite();
            ((n) this.instance).setIntro(str);
            return this;
        }

        public a setIntroBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((n) this.instance).setIntroBytes(mVar);
            return this;
        }

        public a setIntroStartAtMs(long j11) {
            copyOnWrite();
            ((n) this.instance).setIntroStartAtMs(j11);
            return this;
        }

        public a setOutro(String str) {
            copyOnWrite();
            ((n) this.instance).setOutro(str);
            return this;
        }

        public a setOutroBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((n) this.instance).setOutroBytes(mVar);
            return this;
        }

        public a setOutroStartAtMs(long j11) {
            copyOnWrite();
            ((n) this.instance).setOutroStartAtMs(j11);
            return this;
        }

        public a setSegment(int i11, b bVar) {
            copyOnWrite();
            ((n) this.instance).setSegment(i11, bVar);
            return this;
        }

        public a setTitle(String str) {
            copyOnWrite();
            ((n) this.instance).setTitle(str);
            return this;
        }

        public a setTitleBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((n) this.instance).setTitleBytes(mVar);
            return this;
        }

        private a() {
            super(n.DEFAULT_INSTANCE);
        }

        public a addSegment(int i11, b bVar) {
            copyOnWrite();
            ((n) this.instance).addSegment(i11, bVar);
            return this;
        }

        public a setSegment(int i11, b.a aVar) {
            copyOnWrite();
            ((n) this.instance).setSegment(i11, (b) aVar.m19build());
            return this;
        }

        public a addSegment(b.a aVar) {
            copyOnWrite();
            ((n) this.instance).addSegment((b) aVar.m19build());
            return this;
        }

        public a addSegment(int i11, b.a aVar) {
            copyOnWrite();
            ((n) this.instance).addSegment(i11, (b) aVar.m19build());
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class b extends com.google.protobuf.l0 implements o {
        private static final b DEFAULT_INSTANCE;
        public static final int NARRATION_FIELD_NUMBER = 2;
        public static final int PAGE_NUMBER_FIELD_NUMBER = 1;
        private static volatile e2 PARSER = null;
        public static final int START_AT_MS_FIELD_NUMBER = 3;
        private String narration_ = "";
        private int pageNumber_;
        private long startAtMs_;

        /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
        public static final class a extends com.google.protobuf.g0 implements o {
            public /* synthetic */ a(int i11) {
                this();
            }

            public a clearNarration() {
                copyOnWrite();
                ((b) this.instance).clearNarration();
                return this;
            }

            public a clearPageNumber() {
                copyOnWrite();
                ((b) this.instance).clearPageNumber();
                return this;
            }

            public a clearStartAtMs() {
                copyOnWrite();
                ((b) this.instance).clearStartAtMs();
                return this;
            }

            @Override // com.yygg.note.app.api.dto.proto.o
            public String getNarration() {
                return ((b) this.instance).getNarration();
            }

            @Override // com.yygg.note.app.api.dto.proto.o
            public com.google.protobuf.m getNarrationBytes() {
                return ((b) this.instance).getNarrationBytes();
            }

            @Override // com.yygg.note.app.api.dto.proto.o
            public int getPageNumber() {
                return ((b) this.instance).getPageNumber();
            }

            @Override // com.yygg.note.app.api.dto.proto.o
            public long getStartAtMs() {
                return ((b) this.instance).getStartAtMs();
            }

            public a setNarration(String str) {
                copyOnWrite();
                ((b) this.instance).setNarration(str);
                return this;
            }

            public a setNarrationBytes(com.google.protobuf.m mVar) {
                copyOnWrite();
                ((b) this.instance).setNarrationBytes(mVar);
                return this;
            }

            public a setPageNumber(int i11) {
                copyOnWrite();
                ((b) this.instance).setPageNumber(i11);
                return this;
            }

            public a setStartAtMs(long j11) {
                copyOnWrite();
                ((b) this.instance).setStartAtMs(j11);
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
        public void clearNarration() {
            this.narration_ = getDefaultInstance().getNarration();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPageNumber() {
            this.pageNumber_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStartAtMs() {
            this.startAtMs_ = 0L;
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
        public void setNarration(String str) {
            str.getClass();
            this.narration_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNarrationBytes(com.google.protobuf.m mVar) {
            com.google.protobuf.c.checkByteStringIsUtf8(mVar);
            this.narration_ = mVar.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPageNumber(int i11) {
            this.pageNumber_ = i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStartAtMs(long j11) {
            this.startAtMs_ = j11;
        }

        @Override // com.yygg.note.app.api.dto.proto.o
        public String getNarration() {
            return this.narration_;
        }

        @Override // com.yygg.note.app.api.dto.proto.o
        public com.google.protobuf.m getNarrationBytes() {
            return com.google.protobuf.m.g(this.narration_);
        }

        @Override // com.yygg.note.app.api.dto.proto.o
        public int getPageNumber() {
            return this.pageNumber_;
        }

        @Override // com.yygg.note.app.api.dto.proto.o
        public long getStartAtMs() {
            return this.startAtMs_;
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
                    return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002Ȉ\u0003\u0002", new Object[]{"pageNumber_", "narration_", dkBqHxjtKjAwuU.nHbFKrYVQGt});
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
        n nVar = new n();
        DEFAULT_INSTANCE = nVar;
        com.google.protobuf.l0.registerDefaultInstance(n.class, nVar);
    }

    private n() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllSegment(Iterable<? extends b> iterable) {
        ensureSegmentIsMutable();
        com.google.protobuf.c.addAll(iterable, this.segment_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSegment(b bVar) {
        bVar.getClass();
        ensureSegmentIsMutable();
        this.segment_.add(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDurationMs() {
        this.durationMs_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearId() {
        this.id_ = getDefaultInstance().getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIntro() {
        this.intro_ = getDefaultInstance().getIntro();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIntroStartAtMs() {
        this.introStartAtMs_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOutro() {
        this.outro_ = getDefaultInstance().getOutro();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOutroStartAtMs() {
        this.outroStartAtMs_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSegment() {
        this.segment_ = com.google.protobuf.l0.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTitle() {
        this.title_ = getDefaultInstance().getTitle();
    }

    private void ensureSegmentIsMutable() {
        com.google.protobuf.e1 e1Var = this.segment_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            this.segment_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
    }

    public static n getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static n parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (n) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static n parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (n) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static e2 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeSegment(int i11) {
        ensureSegmentIsMutable();
        this.segment_.remove(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDurationMs(long j11) {
        this.durationMs_ = j11;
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
    public void setIntro(String str) {
        str.getClass();
        this.intro_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIntroBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        this.intro_ = mVar.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIntroStartAtMs(long j11) {
        this.introStartAtMs_ = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOutro(String str) {
        str.getClass();
        this.outro_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOutroBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        this.outro_ = mVar.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOutroStartAtMs(long j11) {
        this.outroStartAtMs_ = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSegment(int i11, b bVar) {
        bVar.getClass();
        ensureSegmentIsMutable();
        this.segment_.set(i11, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTitle(String str) {
        str.getClass();
        this.title_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTitleBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        this.title_ = mVar.x();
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0000\u0001\t\b\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0005Ȉ\u0006\u0002\u0007\u0002\b\u0002\t\u001b", new Object[]{"id_", "title_", "intro_", "outro_", "introStartAtMs_", "outroStartAtMs_", "durationMs_", "segment_", b.class});
            case 3:
                return new n();
            case 4:
                return new a(0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (n.class) {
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

    @Override // com.yygg.note.app.api.dto.proto.p
    public long getDurationMs() {
        return this.durationMs_;
    }

    @Override // com.yygg.note.app.api.dto.proto.p
    public String getId() {
        return this.id_;
    }

    @Override // com.yygg.note.app.api.dto.proto.p
    public com.google.protobuf.m getIdBytes() {
        return com.google.protobuf.m.g(this.id_);
    }

    @Override // com.yygg.note.app.api.dto.proto.p
    public String getIntro() {
        return this.intro_;
    }

    @Override // com.yygg.note.app.api.dto.proto.p
    public com.google.protobuf.m getIntroBytes() {
        return com.google.protobuf.m.g(this.intro_);
    }

    @Override // com.yygg.note.app.api.dto.proto.p
    public long getIntroStartAtMs() {
        return this.introStartAtMs_;
    }

    @Override // com.yygg.note.app.api.dto.proto.p
    public String getOutro() {
        return this.outro_;
    }

    @Override // com.yygg.note.app.api.dto.proto.p
    public com.google.protobuf.m getOutroBytes() {
        return com.google.protobuf.m.g(this.outro_);
    }

    @Override // com.yygg.note.app.api.dto.proto.p
    public long getOutroStartAtMs() {
        return this.outroStartAtMs_;
    }

    @Override // com.yygg.note.app.api.dto.proto.p
    public b getSegment(int i11) {
        return (b) this.segment_.get(i11);
    }

    @Override // com.yygg.note.app.api.dto.proto.p
    public int getSegmentCount() {
        return this.segment_.size();
    }

    @Override // com.yygg.note.app.api.dto.proto.p
    public List<b> getSegmentList() {
        return this.segment_;
    }

    public o getSegmentOrBuilder(int i11) {
        return (o) this.segment_.get(i11);
    }

    public List<? extends o> getSegmentOrBuilderList() {
        return this.segment_;
    }

    @Override // com.yygg.note.app.api.dto.proto.p
    public String getTitle() {
        return this.title_;
    }

    @Override // com.yygg.note.app.api.dto.proto.p
    public com.google.protobuf.m getTitleBytes() {
        return com.google.protobuf.m.g(this.title_);
    }

    public static a newBuilder(n nVar) {
        return (a) DEFAULT_INSTANCE.createBuilder(nVar);
    }

    public static n parseDelimitedFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (n) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static n parseFrom(ByteBuffer byteBuffer, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (n) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer, zVar);
    }

    public static n parseFrom(com.google.protobuf.m mVar) throws InvalidProtocolBufferException {
        return (n) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSegment(int i11, b bVar) {
        bVar.getClass();
        ensureSegmentIsMutable();
        this.segment_.add(i11, bVar);
    }

    public static n parseFrom(com.google.protobuf.m mVar, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (n) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar, zVar);
    }

    public static n parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (n) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static n parseFrom(byte[] bArr, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (n) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr, zVar);
    }

    public static n parseFrom(InputStream inputStream) throws IOException {
        return (n) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static n parseFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (n) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static n parseFrom(com.google.protobuf.r rVar) throws IOException {
        return (n) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar);
    }

    public static n parseFrom(com.google.protobuf.r rVar, com.google.protobuf.z zVar) throws IOException {
        return (n) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar, zVar);
    }
}
