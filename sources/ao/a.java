package ao;

import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class a implements u {
    public static final String COLLECTION_NAME = "audioRecording";
    private Date creationTimestamp;
    private long durationMs;
    private boolean hasRenamedByUser;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @re.h
    private String f1331id;
    private boolean isUploaded;
    private Date lastUpdatedTimestamp;
    private String name;
    private String noteId;
    private double order;
    private String ownerId;
    private long sizeInBytes;
    private String suggestedName;
    private String transcription;
    private Integer transcriptionStatus;

    public Date getCreationTimestamp() {
        return this.creationTimestamp;
    }

    public long getDurationMs() {
        return this.durationMs;
    }

    public boolean getHasRenamedByUser() {
        return this.hasRenamedByUser;
    }

    public String getId() {
        return this.f1331id;
    }

    @Override // ao.u
    public boolean getIsUploaded() {
        return this.isUploaded;
    }

    public Date getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp;
    }

    public String getName() {
        return this.name;
    }

    @Override // ao.u
    public String getNoteId() {
        return this.noteId;
    }

    public double getOrder() {
        return this.order;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public long getSizeInBytes() {
        return this.sizeInBytes;
    }

    public String getSuggestedName() {
        return this.suggestedName;
    }

    public String getTranscription() {
        return this.transcription;
    }

    public Integer getTranscriptionStatus() {
        return this.transcriptionStatus;
    }

    public void setCreationTimestamp(Date date) {
        this.creationTimestamp = date;
    }

    public void setDurationMs(long j11) {
        this.durationMs = j11;
    }

    public void setHasRenamedByUser(boolean z5) {
        this.hasRenamedByUser = z5;
    }

    public void setId(String str) {
        this.f1331id = str;
    }

    public void setIsUploaded(boolean z5) {
        this.isUploaded = z5;
    }

    public void setLastUpdatedTimestamp(Date date) {
        this.lastUpdatedTimestamp = date;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNoteId(String str) {
        this.noteId = str;
    }

    public void setOrder(double d11) {
        this.order = d11;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setSizeInBytes(long j11) {
        this.sizeInBytes = j11;
    }

    public void setSuggestedName(String str) {
        this.suggestedName = str;
    }

    public void setTranscription(String str) {
        this.transcription = str;
    }

    public void setTranscriptionStatus(Integer num) {
        this.transcriptionStatus = num;
    }
}
