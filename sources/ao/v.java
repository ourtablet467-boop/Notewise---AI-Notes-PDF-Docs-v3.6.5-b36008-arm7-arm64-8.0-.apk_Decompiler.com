package ao;

import java.util.Date;
import re.k0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class v {
    private Date firestoreTTL;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @re.h
    private String f1349id;
    private boolean isDeleted;

    @k0
    private Date lastServerWriteTimestamp;

    public Date getFirestoreTTL() {
        return this.firestoreTTL;
    }

    public String getId() {
        return this.f1349id;
    }

    public boolean getIsDeleted() {
        return this.isDeleted;
    }

    public Date getLastServerWriteTimestamp() {
        return this.lastServerWriteTimestamp;
    }

    public void setFirestoreTTL(Date date) {
        this.firestoreTTL = date;
    }

    public void setId(String str) {
        this.f1349id = str;
    }

    public void setIsDeleted(boolean z5) {
        this.isDeleted = z5;
    }

    public void setLastServerWriteTimestamp(Date date) {
        this.lastServerWriteTimestamp = date;
    }
}
