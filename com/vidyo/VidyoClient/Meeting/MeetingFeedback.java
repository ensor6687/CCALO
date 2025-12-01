package com.vidyo.VidyoClient.Meeting;

import com.vidyo.VidyoClient.MeetingAttendee;
import java.util.ArrayList;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public abstract class MeetingFeedback {
    private long objPtr = constructNative();

    private native long constructNative();

    private native void destructNative(long j);

    public abstract void getMeetingAttendeeResults(Meeting meeting, ArrayList<MeetingAttendee> arrayList, MeetingAttendeesSearchResult meetingAttendeesSearchResult, int i, int i2);

    public long GetObjectPtr() {
        return this.objPtr;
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
}
