package ao;

import java.util.Date;
import re.k0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class c {
    public static final String COLLECTION_NAME = "deletedNote";

    @k0
    private Date deletionTimestamp;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @re.h
    private String f1333id;
    private String noteName;
    private String ownerId;

    public Date getDeletionTimestamp() {
        return this.deletionTimestamp;
    }

    public String getId() {
        return this.f1333id;
    }

    public String getNoteName() {
        return this.noteName;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public void setDeletionTimestamp(Date date) {
        this.deletionTimestamp = date;
    }

    public void setId(String str) {
        this.f1333id = str;
    }

    public void setNoteName(String str) {
        this.noteName = str;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }
}
