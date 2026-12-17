package com.yygg.note.app.queue.data;

import df.f;
import z.d;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class QueueException extends Exception {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f15442b;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public QueueException(int i11, String str, boolean z5) {
        String strM;
        String str2 = "INVALID_DATA";
        if (str == null) {
            int iE = d.e(i11);
            if (iE != 0) {
                if (iE != 1) {
                    throw new IncompatibleClassChangeError();
                }
                str2 = "ML_MODEL_UNAVAILABLE";
            }
            strM = "SyncQueueException: type=".concat(str2);
        } else {
            StringBuilder sb2 = new StringBuilder("SyncQueueException: type=");
            int iE2 = d.e(i11);
            if (iE2 != 0) {
                if (iE2 != 1) {
                    throw new IncompatibleClassChangeError();
                }
                str2 = "ML_MODEL_UNAVAILABLE";
            }
            strM = f.m(sb2, str2, ", message=", str);
        }
        super(strM);
        this.f15442b = z5;
    }

    public static QueueException a() {
        return new QueueException(1, null, false);
    }
}
