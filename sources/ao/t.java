package ao;

import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class t implements u {
    public static final String COLLECTION_NAME = "video";
    private long durationMs;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @re.h
    private String f1348id;
    private boolean isUploaded;
    private Date lastUpdatedTimestamp;
    private String noteId;
    private String ownerId;
    private long sizeInBytes;

    public long getDurationMs() {
        return this.durationMs;
    }

    public String getId() {
        return this.f1348id;
    }

    @Override // ao.u
    public boolean getIsUploaded() {
        return this.isUploaded;
    }

    public Date getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp;
    }

    @Override // ao.u
    public String getNoteId() {
        return this.noteId;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public long getSizeInBytes() {
        return this.sizeInBytes;
    }

    public void setDurationMs(long j11) {
        this.durationMs = j11;
    }

    public void setId(String str) {
        this.f1348id = str;
    }

    public void setIsUploaded(boolean z5) {
        this.isUploaded = z5;
    }

    public void setLastUpdatedTimestamp(Date date) {
        this.lastUpdatedTimestamp = date;
    }

    public void setNoteId(String str) {
        this.noteId = str;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setSizeInBytes(long j11) {
        this.sizeInBytes = j11;
    }
}
