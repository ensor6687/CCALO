package com.vidyo.VidyoClient.Meeting;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Meeting {
    public boolean isVidyoMeeting;
    public int numberOfAttendees;
    private long objPtr;
    public String body = "";
    public String endDateTime = "";
    public String id = "";
    public String location = "";
    public String ownerEmail = "";
    public String ownerName = "";
    public String startDateTime = "";
    public String subject = "";
    public String vidyoMeetingRoomLink = "";

    private native long constructCopyNative(long j);

    private native void destructNative(long j);

    private native boolean getAttendeesNative(long j, int i, int i2);

    private native String getBodyNative(long j);

    private native String getEndDateTimeNative(long j);

    private native String getIdNative(long j);

    private native boolean getIsVidyoMeetingNative(long j);

    private native String getLocationNative(long j);

    private native int getNumberOfAttendeesNative(long j);

    private native String getOwnerEmailNative(long j);

    private native String getOwnerNameNative(long j);

    private native String getStartDateTimeNative(long j);

    private native String getSubjectNative(long j);

    private native String getVidyoMeetingRoomLinkNative(long j);

    private native String retrieveBodyNative(long j);

    public long GetObjectPtr() {
        return this.objPtr;
    }

    public Meeting(long j) {
        this.objPtr = constructCopyNative(j);
    }

    protected void dispose() {
        long j = this.objPtr;
        if (j != 0) {
            destructNative(j);
        }
        this.objPtr = 0L;
    }

    protected void finalize() throws Throwable {
        try {
            dispose();
        } finally {
            super.finalize();
        }
    }

    public boolean getAttendees(int i, int i2) {
        return getAttendeesNative(this.objPtr, i, i2);
    }

    public String getBody() {
        return getBodyNative(this.objPtr);
    }

    public String getEndDateTime() {
        return getEndDateTimeNative(this.objPtr);
    }

    public String getId() {
        return getIdNative(this.objPtr);
    }

    public boolean getIsVidyoMeeting() {
        return getIsVidyoMeetingNative(this.objPtr);
    }

    public String getLocation() {
        return getLocationNative(this.objPtr);
    }

    public int getNumberOfAttendees() {
        return getNumberOfAttendeesNative(this.objPtr);
    }

    public String getOwnerEmail() {
        return getOwnerEmailNative(this.objPtr);
    }

    public String getOwnerName() {
        return getOwnerNameNative(this.objPtr);
    }

    public String getStartDateTime() {
        return getStartDateTimeNative(this.objPtr);
    }

    public String getSubject() {
        return getSubjectNative(this.objPtr);
    }

    public String getVidyoMeetingRoomLink() {
        return getVidyoMeetingRoomLinkNative(this.objPtr);
    }

    public String retrieveBody() {
        return retrieveBodyNative(this.objPtr);
    }
}
