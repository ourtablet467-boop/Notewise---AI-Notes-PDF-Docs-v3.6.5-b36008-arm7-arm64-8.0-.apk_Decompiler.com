package cf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f4210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f4211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f4212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f4213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f4214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f4215g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f f4216h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f f4217i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final f f4218j;
    public static final /* synthetic */ f[] k;

    /* JADX INFO: Fake field, exist only in values array */
    f EF0;

    static {
        f fVar = new f("ALL", 0);
        f fVar2 = new f("LISTEN_STREAM_IDLE", 1);
        f4210b = fVar2;
        f fVar3 = new f("LISTEN_STREAM_CONNECTION_BACKOFF", 2);
        f4211c = fVar3;
        f fVar4 = new f("WRITE_STREAM_IDLE", 3);
        f4212d = fVar4;
        f fVar5 = new f("WRITE_STREAM_CONNECTION_BACKOFF", 4);
        f4213e = fVar5;
        f fVar6 = new f("HEALTH_CHECK_TIMEOUT", 5);
        f4214f = fVar6;
        f fVar7 = new f("ONLINE_STATE_TIMEOUT", 6);
        f4215g = fVar7;
        f fVar8 = new f("GARBAGE_COLLECTION", 7);
        f4216h = fVar8;
        f fVar9 = new f("RETRY_TRANSACTION", 8);
        f fVar10 = new f("CONNECTIVITY_ATTEMPT_TIMER", 9);
        f4217i = fVar10;
        f fVar11 = new f("INDEX_BACKFILL", 10);
        f4218j = fVar11;
        k = new f[]{fVar, fVar2, fVar3, fVar4, fVar5, fVar6, fVar7, fVar8, fVar9, fVar10, fVar11};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) k.clone();
    }
}
