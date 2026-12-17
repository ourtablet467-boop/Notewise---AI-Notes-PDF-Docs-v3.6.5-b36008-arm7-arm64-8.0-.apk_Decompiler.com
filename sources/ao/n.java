package ao;

import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class n implements u {
    public static final String COLLECTION_NAME = "pdf";

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @re.h
    private String f1342id;
    private boolean isUploaded;
    private Date lastUpdatedTimestamp;
    private String noteId;
    private Integer ocrSource;
    private String originalFileName;
    private String originalPdfId;
    private String ownerId;
    private long sizeInBytes;

    public String getId() {
        return this.f1342id;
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

    public Integer getOcrSource() {
        return this.ocrSource;
    }

    public String getOriginalFileName() {
        return this.originalFileName;
    }

    public String getOriginalPdfId() {
        return this.originalPdfId;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public long getSizeInBytes() {
        return this.sizeInBytes;
    }

    public void setId(String str) {
        this.f1342id = str;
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

    public void setOcrSource(Integer num) {
        this.ocrSource = num;
    }

    public void setOriginalFileName(String str) {
        this.originalFileName = str;
    }

    public void setOriginalPdfId(String str) {
        this.originalPdfId = str;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setSizeInBytes(long j11) {
        this.sizeInBytes = j11;
    }
}
